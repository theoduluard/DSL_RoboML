import {
    RoboMLVisitor,
    RoboMLProgram, EntryFunc, Func, Statement,
    If, Loop, CallStmt, Return,
    Forward, Backward, Left, Right, SpeedSetter, Clock, Unclock,
    VarDecl, VarAssign, VarCallExpr, Declaration, Parameter,
    Expression, BinaryExpr, ArithmeticExpr, LogicExpr, ComparisonExpr,
    PlusOp, MinusOp, MultOp, DivOp,
    AndOp, OrOp,
    EqualOp, DiffOp, SupOp, InfOp,
    NumberConst, BooleanConst, FuncCall,
    SensorExpr, ObstacleDistanceGetter, TimeGetter,
    Type, Datatype, BooleanType, NumberType, VoidType,
    DistanceUnit, Centimeters, Meters, Millimeters,
    ControlStruct, Primitive, Movement, Rotation
} from "./robo-ml-visitor.js";

import { Robot } from "../../interpreter/src/web/simulator/entities.js";
import { Scene } from "../../interpreter/src/web/simulator/scene.js";

export class RoboMLInterpreter implements RoboMLVisitor {
    private robot: Robot;

    private scopeStack: Map<string, any>[] = [];

    constructor(robot: Robot) {
        this.robot = robot;
        this.scopeStack.push(new Map<string, any>());
    }

    private setVariable(name: string, value: any) {
        for (let i = this.scopeStack.length - 1; i >= 0; i--) {
            if (this.scopeStack[i].has(name)) {
                this.scopeStack[i].set(name, value);
                return;
            }
        }
        this.scopeStack[this.scopeStack.length - 1].set(name, value);
    }

    private getVariable(name: string): any {
        for (let i = this.scopeStack.length - 1; i >= 0; i--) {
            if (this.scopeStack[i].has(name)) {
                return this.scopeStack[i].get(name);
            }
        }
        console.warn(`Variable ${name} not found, returning 0`);
        return 0;
    }

    // ==========================================
    // Point d'entrée
    // ==========================================

    visitRoboMLProgram(node: RoboMLProgram): Scene {
        node.entryFunction.accept(this);
        return this.robot.scene;
    }

    visitEntryFunc(node: EntryFunc): void {
        this.scopeStack.push(new Map());
        try {
            for (const stmt of node.statement) {
                stmt.accept(this);
            }
        } catch (e) {
            if (e instanceof ReturnException) {
            } else {
                throw e;
            }
        }
    
        this.scopeStack.pop();
    }

    visitFunc(node: Func): void { 
        this.scopeStack.push(new Map());
        try {
            for (const stmt of node.statement) {
                stmt.accept(this);
            }
        } catch (e) {
            if (e instanceof ReturnException) {
            } else {
                throw e;
            }
        }
    
        this.scopeStack.pop();
    }


    // ==========================================
    // Statements
    // ==========================================

    visitStatement(node: Statement): undefined { return undefined; }
    visitControlStruct(node: ControlStruct): undefined { return undefined; }

    visitLoop(node: Loop): void {
        let safeGuard = 0;
        while (node.expression.accept(this) === true) {
            for (const stmt of node.body) {
                stmt.accept(this);
            }
            safeGuard++;
        }
    }

    visitIf(node: If): void {
        if (node.expression.accept(this) === true) {
            for (const stmt of node.thenBody) {
                stmt.accept(this);
            }
        } else if (node.elseBody && node.elseBody.length > 0) {
            for (const stmt of node.elseBody) {
                stmt.accept(this);
            }
        }
    }

    visitCallStmt(node: CallStmt): any {
        return node.funcCall.accept(this);
    }

    visitFuncCall(node: FuncCall): ( void | number | boolean | undefined ) {
        const func = node.function.ref;
        if (!func) return undefined;

        const argsValues = node.params.map(arg => arg.accept(this));
        const functionScope = new Map<string, any>();

        func.parameter.forEach((param, index) => {
            functionScope.set(param.name, argsValues[index]);
        });

        this.scopeStack.push(functionScope);

        let returnValue: ( void | number | boolean | undefined ) = undefined;
        try {
            for (const stmt of func.statement) {
                stmt.accept(this);
            }
        } catch (e) {
            if (e instanceof ReturnException) {
                returnValue = e.value;
            } else {
                throw e;
            }
        }

        this.scopeStack.pop();
        return returnValue;
    }

    visitReturn(node: Return): void {
        const value = node.expression ? node.expression.accept(this) : undefined;
        throw new ReturnException(value);
    }

    // ==========================================
    // Variables
    // ==========================================

    visitDeclaration(node: Declaration): undefined { return undefined; }

    visitVarDecl(node: VarDecl): void {
        const value = node.expression ? node.expression.accept(this) : this.defaultValue(node.datatype);
        this.scopeStack[this.scopeStack.length - 1].set(node.name, value);
    }

    visitVarAssign(node: VarAssign): void {
        const value = node.expression.accept(this);
        const varName = node.varCallExpr.declaration.ref?.name;
        if (varName) {
            this.setVariable(varName, value);
        }
    }

    visitParameter(node: Parameter): undefined { return undefined; }

    // ==========================================
    // Mouvements & Robot
    // ==========================================

    visitMovement(node: Movement): undefined { return undefined; }
    visitRotation(node: Rotation): undefined { return undefined; }
    visitPrimitive(node: Primitive): undefined { return undefined; }

    visitForward(node: Forward): void {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.move(dist * unitFactor);
    }

    visitBackward(node: Backward): void {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.move(-dist * unitFactor);
    }

    visitLeft(node: Left): void {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.side(dist * unitFactor);
    }

    visitRight(node: Right): void {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.side(-dist * unitFactor);
    }

    visitSpeedSetter(node: SpeedSetter): void {
        const speed = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.speed = speed * unitFactor;
    }

    visitClock(node: Clock): void {
        const angle = node.expression.accept(this);
        this.robot.turn(angle);
    }

    visitUnclock(node: Unclock): void {
        const angle = node.expression.accept(this);
        this.robot.turn(-angle);
    }

    // ==========================================
    // Opérations
    // ==========================================

    visitExpression(node: Expression): undefined { return undefined; }
    visitBinaryExpr(node: BinaryExpr): undefined { return undefined; }
    visitArithmeticExpr(node: ArithmeticExpr): undefined { return undefined; }
    visitLogicExpr(node: LogicExpr): undefined { return undefined; }
    visitComparisonExpr(node: ComparisonExpr): undefined { return undefined; }

    visitPlusOp(node: PlusOp): number { return node.leftExpr.accept(this) + node.rightExpr.accept(this); }
    visitMinusOp(node: MinusOp): number { return node.leftExpr.accept(this) - node.rightExpr.accept(this); }
    visitMultOp(node: MultOp): number { return node.leftExpr.accept(this) * node.rightExpr.accept(this); }
    visitDivOp(node: DivOp): number { return node.leftExpr.accept(this) / node.rightExpr.accept(this); }

    visitAndOp(node: AndOp): boolean { return node.leftExpr.accept(this) && node.rightExpr.accept(this); }
    visitOrOp(node: OrOp): boolean { return node.leftExpr.accept(this) || node.rightExpr.accept(this); }

    visitEqualOp(node: EqualOp): boolean { return node.leftExpr.accept(this) === node.rightExpr.accept(this); }
    visitDiffOp(node: DiffOp): boolean { return node.leftExpr.accept(this) !== node.rightExpr.accept(this); }
    visitInfOp(node: InfOp): boolean { return node.leftExpr.accept(this) < node.rightExpr.accept(this); }
    visitSupOp(node: SupOp): boolean { return node.leftExpr.accept(this) > node.rightExpr.accept(this); }

    // ==========================================
    // Primitives & Sensors
    // ==========================================

    visitNumberConst(node: NumberConst): number { return node.value; }
    visitBooleanConst(node: BooleanConst): boolean { return node.value; }

    visitVarCallExpr(node: VarCallExpr): number {
        const name = node.declaration.ref?.name;
        if (name) return this.getVariable(name);
        return 0;
    }

    visitSensorExpr(node: SensorExpr): undefined { return undefined; }

    visitObstacleDistanceGetter(node: ObstacleDistanceGetter): number {
        const ray = this.robot.getRay();
        let minDistance = Infinity;

        if (this.robot.scene && this.robot.scene.entities) {
            for (const entity of this.robot.scene.entities) {
                const intersections = entity.intersect(ray);
                for (const point of intersections) {
                    const dist = Math.sqrt(
                        Math.pow(point.x - this.robot.pos.x, 2) +
                        Math.pow(point.y - this.robot.pos.y, 2)
                    );
                    if (dist < minDistance) {
                        minDistance = dist;
                    }
                }
            }
        }

        if (minDistance === Infinity) minDistance = 1000;

        const unitFactor = node.distanceUnit.accept(this);

        return minDistance / unitFactor;
    }

    visitTimeGetter(node: TimeGetter): number {
        return Date.now();
    }

    // ==========================================
    // Unités
    // ==========================================

    visitDistanceUnit(node: DistanceUnit): any { return undefined; }

    // Facteurs de conversion vers l'unité de base du simulateur (supposons cm)
    visitCentimeters(node: Centimeters): number { return 10; }
    visitMeters(node: Meters): number { return 1000; }
    visitMillimeters(node: Millimeters): number { return 1; }

    visitType(node: Type): undefined { return undefined; }
    visitDatatype(node: Datatype): undefined { return undefined; }
    visitBooleanType(node: BooleanType): boolean { return false; }
    visitNumberType(node: NumberType): number { return 0; }
    visitVoidType(node: VoidType): undefined { return undefined; }

    private defaultValue(datatype: Datatype): (number | boolean | undefined) {
        if (datatype.$type === 'NumberType') return 0;
        if (datatype.$type === 'BooleanType') return false;
        return undefined;
    }
}

class ReturnException extends Error {
    value: any;
    constructor(value: any) {
        super("Return");
        this.value = value;
    }
}