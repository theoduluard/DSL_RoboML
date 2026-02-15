import {
    RoboMLVisitor,
    RoboMLProgram, EntryFunc, Func, Statement,
    // Structures de contrôle
    If, Loop, CallStmt, Return,
    // Mouvements et Actions
    Forward, Backward, Left, Right, SpeedSetter, Clock, Unclock,
    // Variables
    VarDecl, VarAssign, VarCallExpr, Declaration, Parameter,
    // Expressions & Opérations
    Expression, BinaryExpr, ArithmeticExpr, LogicExpr, ComparisonExpr,
    PlusOp, MinusOp, MultOp, DivOp,
    AndOp, OrOp,
    EqualOp, DiffOp, SupOp, InfOp,
    // Constantes et Primitives
    NumberConst, BooleanConst, FuncCall,
    // Capteurs
    SensorExpr, ObstacleDistanceGetter, TimeGetter,
    // Types et Unités
    Type, Datatype, BooleanType, NumberType, VoidType,
    DistanceUnit, Centimeters, Meters, Millimeters,
    // Abstract types
    ControlStruct, Primitive, Movement, Rotation
} from "./robo-ml-visitor.js"; 

// Assurez-vous que ces chemins sont corrects par rapport à votre dossier semantics
import { Robot } from "../../interpreter/src/web/simulator/entities.js";
import { Scene } from "../../interpreter/src/web/simulator/scene.js";

export class RoboMLInterpreter implements RoboMLVisitor {
    private robot: Robot;
    
    private scopeStack: Map<string, any>[] = [];

    constructor(robot: Robot) {
        this.robot = robot;
        this.scopeStack.push(new Map<string, any>());
    }

    // --- Helpers Gestion Variables ---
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
        // Valeur par défaut (0) au lieu de crash pour éviter de bloquer le simu sur une erreur runtime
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

    visitEntryFunc(node: EntryFunc): any {
        this.scopeStack.push(new Map());
        for (const stmt of node.statement) {
            stmt.accept(this);
        }
        this.scopeStack.pop();
    }

    // ==========================================
    // Statements
    // ==========================================

    visitStatement(node: Statement): any { return undefined; }
    visitControlStruct(node: ControlStruct): any { return undefined; }

    visitLoop(node: Loop): any {
        // Attention aux boucles infinies : on pourrait ajouter un garde-fou (max itérations)
        let safeGuard = 0;
        while (node.expression.accept(this) === true && safeGuard < 10000) {
            for (const stmt of node.body) {
                stmt.accept(this);
            }
            safeGuard++;
        }
    }

    visitIf(node: If): any {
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

    visitFuncCall(node: FuncCall): any {
        const func = node.function.ref;
        if (!func) return undefined;

        const argsValues = node.params.map(arg => arg.accept(this));
        const functionScope = new Map<string, any>();

        func.parameter.forEach((param, index) => {
             functionScope.set(param.name, argsValues[index]);
        });

        this.scopeStack.push(functionScope);
        
        let returnValue: any = undefined;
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

    visitReturn(node: Return): any {
        const value = node.expression ? node.expression.accept(this) : undefined;
        throw new ReturnException(value);
    }

    // ==========================================
    // Variables
    // ==========================================

    visitDeclaration(node: Declaration): any { return undefined; }
    
    visitVarDecl(node: VarDecl): any {
        const value = node.expression ? node.expression.accept(this) : this.defaultValue(node.datatype);
        this.scopeStack[this.scopeStack.length - 1].set(node.name, value);
    }

    visitVarAssign(node: VarAssign): any {
        const value = node.expression.accept(this);
        const varName = node.varCallExpr.declaration.ref?.name;
        if (varName) {
            this.setVariable(varName, value);
        }
    }

    visitParameter(node: Parameter): any { return undefined; }

    // ==========================================
    // Mouvements & Robot
    // ==========================================

    visitMovement(node: Movement): any { return undefined; }
    visitRotation(node: Rotation): any { return undefined; }
    visitPrimitive(node: Primitive): any { return undefined; }

    visitForward(node: Forward): any {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.move(dist * unitFactor);
    }

    visitBackward(node: Backward): any {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        this.robot.move(-(dist * unitFactor));
    }

    visitLeft(node: Left): any {
        const angle = node.expression.accept(this);
        // On suppose que turn prend des degrés
        this.robot.turn(angle); 
    }

    visitRight(node: Right): any {
        const angle = node.expression.accept(this);
        this.robot.turn(-angle); 
    }

    visitSpeedSetter(node: SpeedSetter): any {
        const speed = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        // Ajustement : conversion grossière, 1 unité simu ≈ 1 cm
        this.robot.speed = speed * unitFactor;
    }

    visitClock(node: Clock): any { 
        this.robot.turn(90); 
    } 

    visitUnclock(node: Unclock): any { 
        this.robot.turn(-90);
    }

    // ==========================================
    // Opérations
    // ==========================================

    visitExpression(node: Expression): any { return undefined; }
    visitBinaryExpr(node: BinaryExpr): any { return undefined; }
    visitArithmeticExpr(node: ArithmeticExpr): any { return undefined; }
    visitLogicExpr(node: LogicExpr): any { return undefined; }
    visitComparisonExpr(node: ComparisonExpr): any { return undefined; }

    visitPlusOp(node: PlusOp): any { return node.leftExpr.accept(this) + node.rightExpr.accept(this); }
    visitMinusOp(node: MinusOp): any { return node.leftExpr.accept(this) - node.rightExpr.accept(this); }
    visitMultOp(node: MultOp): any { return node.leftExpr.accept(this) * node.rightExpr.accept(this); }
    visitDivOp(node: DivOp): any { return node.leftExpr.accept(this) / node.rightExpr.accept(this); }
    
    visitAndOp(node: AndOp): any { return node.leftExpr.accept(this) && node.rightExpr.accept(this); }
    visitOrOp(node: OrOp): any { return node.leftExpr.accept(this) || node.rightExpr.accept(this); }
    
    visitEqualOp(node: EqualOp): any { return node.leftExpr.accept(this) === node.rightExpr.accept(this); }
    visitDiffOp(node: DiffOp): any { return node.leftExpr.accept(this) !== node.rightExpr.accept(this); }
    visitInfOp(node: InfOp): any { return node.leftExpr.accept(this) < node.rightExpr.accept(this); }
    visitSupOp(node: SupOp): any { return node.leftExpr.accept(this) > node.rightExpr.accept(this); }

    // ==========================================
    // Primitives & Sensors
    // ==========================================
    
    visitNumberConst(node: NumberConst): any { return node.value; }
    visitBooleanConst(node: BooleanConst): any { return node.value; }

    visitVarCallExpr(node: VarCallExpr): any {
        const name = node.declaration.ref?.name;
        if (name) return this.getVariable(name);
        return 0;
    }

    visitSensorExpr(node: SensorExpr): any { return undefined; }

    visitObstacleDistanceGetter(node: ObstacleDistanceGetter): any {
        // 1. Obtenir le rayon du capteur
        const ray = this.robot.getRay();
        let minDistance = Infinity;

        // 2. Vérifier les collisions avec les entités de la scène
        if (this.robot.scene && this.robot.scene.entities) {
            for (const entity of this.robot.scene.entities) {
                // intersect retourne un tableau de Vector
                const intersections = entity.intersect(ray);
                for (const point of intersections) {
                    // Calcul de la distance euclidienne entre le robot et le point d'impact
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

        // Si rien n'est détecté, on renvoie une grande distance (ex: 10m en cm)
        if (minDistance === Infinity) minDistance = 1000;

        // 3. Convertir dans l'unité demandée
        // Si la distance interne est en cm (100) et qu'on veut des m (factor 100)
        // Résultat = 100 / 100 = 1m.
        const unitFactor = node.distanceUnit.accept(this);
        return minDistance / unitFactor; 
    }

    visitTimeGetter(node: TimeGetter): any {
        return Date.now();
    }

    // ==========================================
    // Unités
    // ==========================================

    visitDistanceUnit(node: DistanceUnit): any { return undefined; }

    // Facteurs de conversion vers l'unité de base du simulateur (supposons cm)
    visitCentimeters(node: Centimeters): any { return 10; }
    visitMeters(node: Meters): any { return 1000; }
    visitMillimeters(node: Millimeters): any { return 1; }

    visitType(node: Type): any { return undefined; }
    visitDatatype(node: Datatype): any { return undefined; }
    visitBooleanType(node: BooleanType): any { return false; }
    visitNumberType(node: NumberType): any { return 0; }
    visitVoidType(node: VoidType): any { return undefined; }
    visitFunc(node: Func): any { return undefined; }

    private defaultValue(datatype: Datatype): any {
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