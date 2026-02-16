import {
    RoboMLVisitor,
    RoboMLProgram, EntryFunc, Func, Statement, CallStmt,
    If, Loop,
    VarDecl, VarAssign, Declaration, Parameter,
    Expression, BinaryExpr, ArithmeticExpr, LogicExpr, ComparisonExpr,
    PlusOp, MinusOp, MultOp, DivOp,
    AndOp, OrOp,
    EqualOp, DiffOp, SupOp, InfOp,
    NumberConst, BooleanConst, FuncCall,
    SensorExpr, ObstacleDistanceGetter, TimeGetter, VarCallExpr,
    Type, Datatype, BooleanType, NumberType, VoidType,
    Primitive, Movement, Rotation, Backward, Forward, Left, Right, Clock, Unclock, SpeedSetter, Return,
    DistanceUnit, Centimeters, Meters, Millimeters,
    ControlStruct
} from './robo-ml-visitor.js'; 

type RuntimeType = 'number' | 'boolean' | 'void' | undefined;

export class RoboMLTypeChecker implements RoboMLVisitor {

    private expectedReturnType: RuntimeType = undefined;

    private getTypeFromAST(typeNode: Type | Datatype | undefined): RuntimeType {
        if (!typeNode) return undefined;
        if (typeNode.$type  === 'NumberType') return 'number';
        if (typeNode.$type === 'BooleanType') return 'boolean';
        if (typeNode.$type === 'VoidType') return 'void';
        return undefined;
    }

    visitRoboMLProgram(node: RoboMLProgram): any {
        for (const func of node.function) {
            func.accept(this);
        }
        if (node.entryFunction) {
            node.entryFunction.accept(this);
        }
    }

    visitFunc(node: Func): any {
        const previousExpectedType = this.expectedReturnType;
        this.expectedReturnType = this.getTypeFromAST(node.type);

        for (const stmt of node.statement) {
            stmt.accept(this);
        }

        this.expectedReturnType = previousExpectedType;
    }

    visitEntryFunc(node: EntryFunc): any {
        const previousExpectedType = this.expectedReturnType;
        this.expectedReturnType = 'void';

        for (const stmt of node.statement) {
            stmt.accept(this);
        }

        this.expectedReturnType = previousExpectedType;
    }

    // --- Expressions ---

    visitExpression(node: Expression): RuntimeType {
        throw new Error("Method not implemented directly (should be handled by specific visitors).");
    }

    visitNumberConst(node: NumberConst): RuntimeType {
        return 'number';
    }

    visitBooleanConst(node: BooleanConst): RuntimeType {
        return 'boolean';
    }

    private checkArithmeticBinary(node: BinaryExpr): RuntimeType {
        const leftType = node.leftExpr.accept(this);
        const rightType = node.rightExpr.accept(this);

        if (leftType !== 'number' || rightType !== 'number') {
            throw new Error(`Type Error: Arithmetic operation expects 'number' operands. Got '${leftType}' and '${rightType}'.`);
        }
        return 'number';
    }

    visitPlusOp(node: PlusOp): RuntimeType { return this.checkArithmeticBinary(node); }
    visitMinusOp(node: MinusOp): RuntimeType { return this.checkArithmeticBinary(node); }
    visitMultOp(node: MultOp): RuntimeType { return this.checkArithmeticBinary(node); }
    visitDivOp(node: DivOp): RuntimeType { return this.checkArithmeticBinary(node); }

    visitArithmeticExpr(node: ArithmeticExpr): RuntimeType {
        return undefined; 
    }

    private checkComparisonBinary(node: BinaryExpr): RuntimeType {
        const leftType = node.leftExpr.accept(this);
        const rightType = node.rightExpr.accept(this);

        if (leftType !== 'number' || rightType !== 'number') {
            throw new Error(`Type Error: Comparison operation expects 'number' operands. Got '${leftType}' and '${rightType}'.`);
        }
        return 'boolean';
    }

    visitSupOp(node: SupOp): RuntimeType { return this.checkComparisonBinary(node); }
    visitInfOp(node: InfOp): RuntimeType { return this.checkComparisonBinary(node); }
    visitEqualOp(node: EqualOp): RuntimeType { return this.checkComparisonBinary(node); }
    visitDiffOp(node: DiffOp): RuntimeType { return this.checkComparisonBinary(node); }
    
    visitComparisonExpr(node: ComparisonExpr): RuntimeType { return undefined; }

    private checkLogicBinary(node: BinaryExpr): RuntimeType {
        const leftType = node.leftExpr.accept(this);
        const rightType = node.rightExpr.accept(this);

        if (leftType !== 'boolean' || rightType !== 'boolean') {
            throw new Error(`Type Error: Logic operation expects 'boolean' operands. Got '${leftType}' and '${rightType}'.`);
        }
        return 'boolean';
    }

    visitAndOp(node: AndOp): RuntimeType { return this.checkLogicBinary(node); }
    visitOrOp(node: OrOp): RuntimeType { return this.checkLogicBinary(node); }
    
    visitLogicExpr(node: LogicExpr): RuntimeType { return undefined; }
    visitBinaryExpr(node: BinaryExpr): RuntimeType { return undefined; }

    visitObstacleDistanceGetter(node: ObstacleDistanceGetter): RuntimeType {
        return 'number';
    }

    visitTimeGetter(node: TimeGetter): RuntimeType {
        return 'number';
    }

    visitSensorExpr(node: SensorExpr): RuntimeType { return undefined; }

    visitVarCallExpr(node: VarCallExpr): RuntimeType {
        const ref = node.declaration.ref;
        if (!ref) throw new Error(`Linker Error: Variable not defined.`);
        
        return this.getTypeFromAST(ref.datatype);
    }

    visitFuncCall(node: FuncCall): RuntimeType {
        const funcRef = node.function.ref;
        if (!funcRef) throw new Error(`Linker Error: Function not defined.`);

        const params = funcRef.parameter || [];
        const args = node.params || [];

        if (params.length !== args.length) {
            throw new Error(`Type Error: Function '${funcRef.name}' expects ${params.length} arguments, got ${args.length}.`);
        }

        for (let i = 0; i < params.length; i++) {
            const argType = args[i].accept(this);
            const paramType = this.getTypeFromAST(params[i].datatype);

            if (argType !== paramType) {
                throw new Error(`Type Error: Argument ${i + 1} of '${funcRef.name}' expects '${paramType}', got '${argType}'.`);
            }
        }

        return this.getTypeFromAST(funcRef.type);
    }

    visitVarDecl(node: VarDecl): any {
        const declaredType = this.getTypeFromAST(node.datatype);
        
        if (node.expression) {
            const exprType = node.expression.accept(this);
            if (declaredType !== exprType) {
                throw new Error(`Type Error: Variable '${node.name}' declared as '${declaredType}' but assigned '${exprType}'.`);
            }
        }
    }

    visitVarAssign(node: VarAssign): any {
        const varRef = node.varCallExpr.declaration.ref;
        if (!varRef) throw new Error("Linker Error: Variable not found in assignment.");

        const varType = this.getTypeFromAST(varRef.datatype);
        const exprType = node.expression.accept(this);

        if (varType !== exprType) {
            throw new Error(`Type Error: Cannot assign '${exprType}' to variable of type '${varType}'.`);
        }
    }

    visitIf(node: If): any {
        const conditionType = node.expression.accept(this);
        if (conditionType !== 'boolean') {
            throw new Error(`Type Error: 'If' condition must be 'boolean', got '${conditionType}'.`);
        }

        for (const s of node.thenBody) s.accept(this);
        for (const s of node.elseBody) s.accept(this);
    }

    visitLoop(node: Loop): any {
        const conditionType = node.expression.accept(this);
        if (conditionType !== 'boolean') {
            throw new Error(`Type Error: 'Loop' condition must be 'boolean', got '${conditionType}'.`);
        }

        for (const s of node.body) s.accept(this);
    }

    private checkNumberExpression(node: { expression: Expression }, stmtName: string) {
        const type = node.expression.accept(this);
        if (type !== 'number') {
            throw new Error(`Type Error: '${stmtName}' expects a 'number', got '${type}'.`);
        }
    }

    visitForward(node: Forward): any { this.checkNumberExpression(node, 'Forward'); }
    visitBackward(node: Backward): any { this.checkNumberExpression(node, 'Backward'); }
    visitLeft(node: Left): any { this.checkNumberExpression(node, 'Left'); }
    visitRight(node: Right): any { this.checkNumberExpression(node, 'Right'); }
    visitClock(node: Clock): any { this.checkNumberExpression(node, 'Clock'); }
    visitUnclock(node: Unclock): any { this.checkNumberExpression(node, 'Unclock'); }
    visitSpeedSetter(node: SpeedSetter): any { this.checkNumberExpression(node, 'setSpeed'); }

    visitReturn(node: Return): any {
        if (node.expression) {
            const exprType = node.expression.accept(this);
            if (this.expectedReturnType === 'void') {
                throw new Error(`Type Error: Cannot return a value ('${exprType}') from a 'void' function.`);
            }
            if (exprType !== this.expectedReturnType) {
                throw new Error(`Type Error: Expected return type '${this.expectedReturnType}', got '${exprType}'.`);
            }
        } else {
            if (this.expectedReturnType !== 'void') {
                throw new Error(`Type Error: Non-void function must return a '${this.expectedReturnType}'.`);
            }
        }
    }

    visitCallStmt(node: CallStmt): any {
        node.funcCall.accept(this);
    }

    visitBooleanType(node: BooleanType): RuntimeType {
        return 'boolean';
    }
    visitNumberType(node: NumberType): RuntimeType {
        return 'number'
    }
    visitVoidType(node: VoidType): RuntimeType {
        return 'void'
    }

    visitStatement(node: Statement): any { }
    visitDeclaration(node: Declaration): any { }
    visitParameter(node: Parameter): any { }
    visitPrimitive(node: Primitive): any { }
    visitMovement(node: Movement): any { }
    visitRotation(node: Rotation): any { }
    visitType(node: Type): any { }
    visitDatatype(node: Datatype): any { }
    visitDistanceUnit(node: DistanceUnit): any { }
    visitCentimeters(node: Centimeters): any { }
    visitMeters(node: Meters): any { }
    visitMillimeters(node: Millimeters): any { }
    visitControlStruct(node: ControlStruct): any {}
}