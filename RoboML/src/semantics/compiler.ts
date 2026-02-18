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

export class RoboMLCompiler implements RoboMLVisitor {

    // ==========================================
    // Point d'entrée
    // ==========================================

    visitRoboMLProgram(node: RoboMLProgram): any {
        let code = `// --- Auto-generated Arduino Code for RoboML ---\n\n`;

        // --- CORRECTION 1 & 2 : Ordre des includes et définition Moteur ---
        code += `#include <PinChangeInt.h>\n`;
        code += `#include <PinChangeIntConfig.h>\n`;
        code += `#include <EEPROM.h>\n`;
        code += `#define _NAMIKI_MOTOR\n`; // Indispensable avant les libs Omni
        // code += `#include <TimerOne.h>\n`; // SUPPRIMÉ : Cause des conflits
        code += `#include <fuzzy_table.h>\n`;
        code += `#include <PID_Beta6.h>\n`;
        code += `#include <MotorWheel.h>\n`;
        code += `#include <Omni4WD.h>\n\n`;

        // Initialisation physique réelle du robot
        code += `// Configuration des moteurs (Pins standards pour Omni4WD)\n`;

        code += `irqISR(irq1, isr1);\nMotorWheel wheel1(3, 2, 4, 5, &irq1);\n`;
        code += `irqISR(irq2, isr2);\nMotorWheel wheel2(11, 12, 14, 15, &irq2);\n`;
        code += `irqISR(irq3, isr3);\nMotorWheel wheel3(9, 8, 16, 17, &irq3);\n`;
        code += `irqISR(irq4, isr4);\nMotorWheel wheel4(10, 7, 18, 19, &irq4);\n\n`;

        code += `Omni4WD Omni(&wheel1, &wheel2, &wheel3, &wheel4);\n\n`;

        // Fonction utilitaire pour le capteur
        code += `float getUltrasonicDistance() {\n`;
        code += `  // Simulation d'une valeur de capteur\n`;
        code += `  return 200.0;\n`;
        code += `}\n\n`;

        code += `float currentSpeed = 50.0; // Vitesse par défaut\n\n`;

        // --- CORRECTION 3 : Ajout de la fonction delayWithPID ---
        code += `// Fonction de délai qui maintient le PID actif\n`;
        code += `void delayWithPID(unsigned long durationMs) {\n`;
        code += `  unsigned long startTime = millis();\n`;
        code += `  while (millis() - startTime < durationMs) {\n`;
        code += `    Omni.PIDRegulate();\n`;
        code += `    delay(5);\n`;
        code += `  }\n`;
        code += `}\n\n`;

        // Génération de toutes les fonctions déclarées
        if (node.function) {
            for (const func of node.function) {
                code += func.accept(this) + "\n\n";
            }
        }

        code += `void setup() {\n`;
        code += `  Serial.begin(9600);\n`;
        code += `  TCCR1B=TCCR1B & 0xf8 | 0x01;\n`;
        code += `  TCCR2B=TCCR2B & 0xf8 | 0x01;\n\n`;

        code += `  // Activation de la régulation PID\n`;
        code += `  Omni.PIDEnable(0.31, 0.01, 0, 10);\n\n`;

        code += `  // --- Début du programme Entry --- \n`;
        code += node.entryFunction.accept(this);
        code += `}\n`;

        code += `void loop() {\n`;
        code += `  // Vide car tout est dans le setup\n`;
        code += `}\n`
        return code;
    }

    visitEntryFunc(node: EntryFunc): any {
        let code = "";
        for (const stmt of node.statement) {
            code += `  ${stmt.accept(this)}\n`;
        }
        return code;
    }

    visitFunc(node: Func): any {
        const returnType = node.type ? node.type.accept(this) : "void";
        const params = node.parameter ? node.parameter.map(p => p.accept(this)).join(", ") : "";
        let code = `${returnType} ${node.name}(${params}) {\n`;
        if (node.statement) {
            for (const stmt of node.statement) {
                code += `  ${stmt.accept(this)}\n`;
            }
        }
        code += `}`;
        return code;
    }

    // ==========================================
    // Statements
    // ==========================================

    visitStatement(node: Statement): any { return ""; }
    visitControlStruct(node: ControlStruct): any { return ""; }

    visitLoop(node: Loop): any {
        let code = `while (${node.expression.accept(this)}) {\n`;
        for (const stmt of node.body) {
            code += `    ${stmt.accept(this)}\n`;
        }
        code += `  }`;
        return code;
    }

    visitIf(node: If): any {
        let code = `if (${node.expression.accept(this)}) {\n`;
        for (const stmt of node.thenBody) {
            code += `    ${stmt.accept(this)}\n`;
        }
        code += `  }`;
        if (node.elseBody && node.elseBody.length > 0) {
            code += ` else {\n`;
            for (const stmt of node.elseBody) {
                code += `    ${stmt.accept(this)}\n`;
            }
            code += `  }`;
        }
        return code;
    }

    visitCallStmt(node: CallStmt): any {
        return `${node.funcCall.accept(this)};`;
    }

    visitFuncCall(node: FuncCall): any {
        const funcName = node.function.ref?.name;
        const args = node.params ? node.params.map(arg => arg.accept(this)).join(", ") : "";
        return `${funcName}(${args})`;
    }

    visitReturn(node: Return): any {
        if (node.expression) {
            return `return ${node.expression.accept(this)};`;
        }
        return `return;`;
    }

    // ==========================================
    // Variables
    // ==========================================

    visitDeclaration(node: Declaration): any { return ""; }

    visitVarDecl(node: VarDecl): any {
        const type = node.datatype.accept(this);
        const name = node.name;
        const expr = node.expression ? node.expression.accept(this) : this.defaultValue(node.datatype);
        return `${type} ${name} = ${expr};`;
    }

    visitVarAssign(node: VarAssign): any {
        const varName = node.varCallExpr.declaration.ref?.name;
        const value = node.expression.accept(this);
        return `${varName} = ${value};`;
    }

    visitParameter(node: Parameter): any {
        return `${node.datatype.accept(this)} ${node.name}`;
    }

    // ==========================================
    // Mouvements & Robot (AVEC CORRECTION PID)
    // ==========================================

    visitMovement(node: Movement): any { return ""; }
    visitRotation(node: Rotation): any { return ""; }
    visitPrimitive(node: Primitive): any { return ""; }

    visitForward(node: Forward): any {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        // Utilisation de delayWithPID
        return `Omni.setCarAdvance(currentSpeed); delayWithPID((${dist} * ${unitFactor}) / currentSpeed * 1000); Omni.setCarStop();`;
    }

    visitBackward(node: Backward): any {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        // Utilisation de delayWithPID
        return `Omni.setCarBackoff(currentSpeed); delayWithPID((${dist} * ${unitFactor}) / currentSpeed * 1000); Omni.setCarStop();`;
    }

    visitLeft(node: Left): any {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        // Utilisation de delayWithPID
        return `Omni.setCarLeft(currentSpeed); delayWithPID((${dist} * ${unitFactor}) / currentSpeed * 1000); Omni.setCarStop();`;
    }

    visitRight(node: Right): any {
        const dist = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        // Utilisation de delayWithPID
        return `Omni.setCarRight(currentSpeed); delayWithPID((${dist} * ${unitFactor}) / currentSpeed * 1000); Omni.setCarStop();`;
    }

    visitSpeedSetter(node: SpeedSetter): any {
        const speed = node.expression.accept(this);
        const unitFactor = node.distanceUnit.accept(this);
        return `currentSpeed = ${speed} * ${unitFactor};`;
    }

    visitClock(node: Clock): any {
        const angle = node.expression.accept(this);
        // Utilisation de delayWithPID
        return `Omni.setCarRotateRight(currentSpeed); delayWithPID(${angle} * 9); Omni.setCarStop();`;
    }

    visitUnclock(node: Unclock): any {
        const angle = node.expression.accept(this);
        // Utilisation de delayWithPID
        return `Omni.setCarRotateLeft(currentSpeed); delayWithPID(${angle} * 9); Omni.setCarStop();`;
    }

    // ==========================================
    // Opérations
    // ==========================================

    visitExpression(node: Expression): any { return ""; }
    visitBinaryExpr(node: BinaryExpr): any { return ""; }
    visitArithmeticExpr(node: ArithmeticExpr): any { return ""; }
    visitLogicExpr(node: LogicExpr): any { return ""; }
    visitComparisonExpr(node: ComparisonExpr): any { return ""; }

    visitPlusOp(node: PlusOp): any { return `(${node.leftExpr.accept(this)} + ${node.rightExpr.accept(this)})`; }
    visitMinusOp(node: MinusOp): any { return `(${node.leftExpr.accept(this)} - ${node.rightExpr.accept(this)})`; }
    visitMultOp(node: MultOp): any { return `(${node.leftExpr.accept(this)} * ${node.rightExpr.accept(this)})`; }
    visitDivOp(node: DivOp): any { return `(${node.leftExpr.accept(this)} / ${node.rightExpr.accept(this)})`; }

    visitAndOp(node: AndOp): any { return `(${node.leftExpr.accept(this)} && ${node.rightExpr.accept(this)})`; }
    visitOrOp(node: OrOp): any { return `(${node.leftExpr.accept(this)} || ${node.rightExpr.accept(this)})`; }

    visitEqualOp(node: EqualOp): any { return `(${node.leftExpr.accept(this)} == ${node.rightExpr.accept(this)})`; }
    visitDiffOp(node: DiffOp): any { return `(${node.leftExpr.accept(this)} != ${node.rightExpr.accept(this)})`; }
    visitInfOp(node: InfOp): any { return `(${node.leftExpr.accept(this)} < ${node.rightExpr.accept(this)})`; }
    visitSupOp(node: SupOp): any { return `(${node.leftExpr.accept(this)} > ${node.rightExpr.accept(this)})`; }

    // ==========================================
    // Primitives & Sensors
    // ==========================================

    visitNumberConst(node: NumberConst): any { return node.value; }
    visitBooleanConst(node: BooleanConst): any {
        const textValue = node.$cstNode?.text?.trim();
        return textValue === "false" ? "false" : "true";
    }

    visitVarCallExpr(node: VarCallExpr): any {
        return node.declaration.ref?.name || "0";
    }

    visitSensorExpr(node: SensorExpr): any { return ""; }

    visitObstacleDistanceGetter(node: ObstacleDistanceGetter): any {
        const unitFactor = node.distanceUnit.accept(this);
        return `(getUltrasonicDistance() / ${unitFactor})`;
    }

    visitTimeGetter(node: TimeGetter): any {
        return `millis()`;
    }

    // ==========================================
    // Unités et Types
    // ==========================================

    visitDistanceUnit(node: DistanceUnit): any { return ""; }

    visitCentimeters(node: Centimeters): any { return 10.0; }
    visitMeters(node: Meters): any { return 1000.0; }
    visitMillimeters(node: Millimeters): any { return 1.0; }

    visitType(node: Type): any { return "void"; }
    visitDatatype(node: Datatype): any {
        if (node.$type === 'NumberType') return "float";
        if (node.$type === 'BooleanType') return "bool";
        return "void";
    }

    visitBooleanType(node: BooleanType): any { return "bool"; }
    visitNumberType(node: NumberType): any { return "float"; }
    visitVoidType(node: VoidType): any { return "void"; }

    private defaultValue(datatype: Datatype): any {
        if (datatype.$type === 'NumberType') return "0.0";
        if (datatype.$type === 'BooleanType') return "false";
        return "0";
    }
}