import { ValidationAcceptor, ValidationChecks, AstUtils } from 'langium';
import type { RoboMLAstType, Func, EntryFunc, VarDecl, Parameter, VarCallExpr, Declaration, FuncCall, RoboMLProgram, If, Loop, Statement, Expression, VarAssign, Return, CallStmt, Clock, Unclock } from './generated/ast.js';
import type { RoboMLServices } from './robo-ml-module.js';
import { DiagnosticTag } from 'vscode-languageserver-types';

/**
 * Register custom validation checks.
 */
export function registerValidationChecks(services: RoboMLServices) {
    const registry = services.validation.ValidationRegistry;
    const validator = services.validation.RoboMLValidator;
    const checks: ValidationChecks<RoboMLAstType> = {
        RoboMLProgram: validator.checkUnusedFunctions,
        Func: [
            validator.checkFunctionNameStartsWithLowerCase,
            validator.checkUnusedVariables,
            validator.checkUnusedParameters,
            validator.checkDeadCode,
            validator.checkUniqueFunctionName,
            validator.checkUninitializedVariables,
            validator.checkFunctionHasReturn
        ],
        EntryFunc: [validator.checkUnusedVariables, validator.checkDeadCode,
        validator.checkUninitializedVariables],
        If: validator.checkDeadCode,
        Loop: validator.checkDeadCode,
        VarDecl: [validator.checkUniqueVariableName, validator.checkVariableAssignmentType, validator.checkSelfReferenceInDeclaration],
        Parameter: validator.checkUniqueParameterName,
        Return: validator.checkReturnType,
        FuncCall: validator.checkFunctionCallArguments,
        CallStmt: validator.checkUnusedReturnValue,
        Clock: validator.checkClockRotationType,
        Unclock: validator.checkClockRotationType,
        OrOp: validator.checkBinaryOperationTypes,
        AndOp: validator.checkBinaryOperationTypes,
        EqualOp: validator.checkBinaryOperationTypes,
        DiffOp: validator.checkBinaryOperationTypes,
        SupOp: validator.checkBinaryOperationTypes,
        InfOp: validator.checkBinaryOperationTypes,
        PlusOp: validator.checkBinaryOperationTypes,
        MinusOp: validator.checkBinaryOperationTypes,
        MultOp: validator.checkBinaryOperationTypes,
        DivOp: validator.checkBinaryOperationTypes,
    };
    registry.register(checks, validator);
}

/**
 * Implementation of custom validations.
 */
export class RoboMLValidator {

    checkFunctionNameStartsWithLowerCase(func: Func, accept: ValidationAcceptor): void {
        if (func.name) {
            const firstChar = func.name.substring(0, 1);
            if (firstChar.toLowerCase() !== firstChar) {
                accept('warning', 'Function name should start with a lower case.', { node: func, property: 'name' });
            }
        }
    }

    checkUniqueVariableName(varDecl: VarDecl, accept: ValidationAcceptor): void {
        let current: any = varDecl;

        while (current) {
            const parent = current.$container;
            if (!parent) break;

            let siblingStatements: Statement[] = [];

            if (parent.$type === 'Func' || parent.$type === 'EntryFunc') {
                siblingStatements = parent.statement || [];
            } else if (parent.$type === 'If') {
                if (parent.thenBody && parent.thenBody.includes(current)) {
                    siblingStatements = parent.thenBody;
                } else if (parent.elseBody && parent.elseBody.includes(current)) {
                    siblingStatements = parent.elseBody;
                }
            } else if (parent.$type === 'Loop') {
                siblingStatements = parent.body || [];
            }

            const duplicate = siblingStatements.find((s: any) =>
                s.$type === 'VarDecl' &&
                s !== varDecl &&
                s.name === varDecl.name
            );

            if (duplicate) {
                accept('error', `Variable '${varDecl.name}' is already defined in this scope.`, {
                    node: varDecl,
                    property: 'name'
                });
                return;
            }

            if (parent.$type === 'Func') {
                const duplicateParam = parent.parameter?.find((p: any) => p.name === varDecl.name);
                if (duplicateParam) {
                    accept('error', `Variable '${varDecl.name}' uses the same name as a function parameter.`, {
                        node: varDecl,
                        property: 'name'
                    });
                    return;
                }
            }

            current = parent;
        }
    }

    checkUniqueParameterName(param: Parameter, accept: ValidationAcceptor): void {
        const func = param.$container as Func;
        if (!func || !func.parameter || !param.name) return;

        const duplicate = func.parameter.find(p =>
            p !== param &&
            p.name === param.name
        );

        if (duplicate) {
            accept('error', `Parameter '${param.name}' is already defined in this function.`, {
                node: param,
                property: 'name'
            });
        }
    }

    /**
     * Checks if variables are declared but never used.
     * Grays out the variable in the editor.
     */
    checkUnusedVariables(container: Func | EntryFunc, accept: ValidationAcceptor): void {
        const declaredVariables = new Map<string, VarDecl>();
        const usedVariableNames = new Set<string>();

        const allNodes = AstUtils.streamAllContents(container);

        for (const node of allNodes) {
            if (node.$type === 'VarDecl') {
                const v = node as VarDecl;
                if (v.name) {
                    declaredVariables.set(v.name, v);
                }
            }
            else if (node.$type === 'VarCallExpr') {
                const call = node as VarCallExpr;
                const linkedVar = call.declaration?.ref;
                if (linkedVar) {
                    usedVariableNames.add(linkedVar.name);
                }
            }
        }

        for (const [name, decl] of declaredVariables) {
            if (!usedVariableNames.has(name)) {
                accept('hint', `Variable '${name}' is declared but never used.`, {
                    node: decl,
                    property: 'name',
                    tags: [DiagnosticTag.Unnecessary]
                });
            }
        }
    }

    checkUnusedParameters(func: Func, accept: ValidationAcceptor): void {
        if (!func.parameter || func.parameter.length === 0) return;

        const declaredParameters = new Map<string, Parameter>();
        for (const p of func.parameter) {
            if (p.name) {
                declaredParameters.set(p.name, p);
            }
        }

        const usedParameterNames = new Set<string>();
        const allNodes = AstUtils.streamAllContents(func);

        for (const node of allNodes) {
            if (node.$type === 'VarCallExpr') {
                const call = node as VarCallExpr;
                const refName = call.declaration?.$refText;
                if (refName) {
                    usedParameterNames.add(refName);
                }
            }
        }

        for (const [name, param] of declaredParameters) {
            if (!usedParameterNames.has(name)) {
                accept('hint', `Parameter '${name}' is declared but never used.`, {
                    node: param,
                    property: 'name',
                    tags: [DiagnosticTag.Unnecessary]
                });
            }
        }
    }

    checkUnusedFunctions(model: RoboMLProgram, accept: ValidationAcceptor): void {
        const declaredFunctions = model.function || [];
        if (declaredFunctions.length === 0) return;

        const usedFunctions = new Set<Func>();
        const allNodes = AstUtils.streamAllContents(model);

        for (const node of allNodes) {
            if (node.$type === 'FuncCall') {
                const call = node as FuncCall;
                const linkedFunc = call.function?.ref;
                if (linkedFunc) {
                    usedFunctions.add(linkedFunc);
                }
            }
        }

        for (const func of declaredFunctions) {
            if (!usedFunctions.has(func)) {
                accept('hint', `Function '${func.name}' is declared but never called.`, {
                    node: func,
                    property: 'name',
                    tags: [DiagnosticTag.Unnecessary]
                });
            }
        }
    }

    checkDeadCode(node: Func | EntryFunc | If | Loop, accept: ValidationAcceptor): void {
        const checkStatements = (statements: Statement[]) => {
            let isDead = false;
            for (const stmt of statements) {
                if (isDead) {
                    accept('warning', 'Dead code: this statement will never be executed.', {
                        node: stmt,
                        tags: [DiagnosticTag.Unnecessary]
                    });
                }
                if (stmt.$type === 'Return') {
                    isDead = true;
                }
            }
        };

        if (node.$type === 'Func' || node.$type === 'EntryFunc') {
            checkStatements(node.statement || []);
        } else if (node.$type === 'If') {
            checkStatements((node as If).thenBody || []);
            checkStatements((node as If).elseBody || []);
        } else if (node.$type === 'Loop') {
            checkStatements((node as Loop).body || []);
        }
    }

    checkUniqueFunctionName(func: Func, accept: ValidationAcceptor): void {
        const root = func.$container as RoboMLProgram;
        if (!root || !root.function || !func.name) return;

        const duplicate = root.function.find(f =>
            f !== func &&
            f.name === func.name
        );

        if (duplicate) {
            accept('error', `A function named '${func.name}' already exists.`, {
                node: func,
                property: 'name'
            });
        }
    }

    /**
     * Helper to infer the type of any given expression.
     */
    inferType(expr: Expression | undefined): 'number' | 'boolean' | 'void' | 'unknown' {
        if (!expr) return 'void';

        if (expr.$type === 'NumberConst' || expr.$type === 'ObstacleDistanceGetter' || expr.$type === 'TimeGetter') {
            return 'number';
        }
        if (expr.$type === 'BooleanConst') {
            return 'boolean';
        }

        if (expr.$type === 'VarCallExpr') {
            const varDecl = (expr as VarCallExpr).declaration?.ref;
            if (varDecl && varDecl.datatype) {
                return varDecl.datatype.$type === 'NumberType' ? 'number' : 'boolean';
            }
        }

        if (expr.$type === 'FuncCall') {
            const func = (expr as FuncCall).function?.ref;
            if (func && func.type) {
                if (func.type.$type === 'NumberType') return 'number';
                if (func.type.$type === 'BooleanType') return 'boolean';
            }
        }

        if (expr.$type === 'PlusOp' || expr.$type === 'MinusOp' || expr.$type === 'MultOp' || expr.$type === 'DivOp') {
            return 'number';
        }

        if (expr.$type === 'EqualOp' || expr.$type === 'DiffOp' || expr.$type === 'SupOp' || expr.$type === 'InfOp' || expr.$type === 'AndOp' || expr.$type === 'OrOp') {
            return 'boolean';
        }

        return 'unknown';
    }

    checkVariableAssignmentType(varDecl: VarDecl, accept: ValidationAcceptor): void {
        if (!varDecl.datatype || !varDecl.expression) return;

        const expectedType = varDecl.datatype.$type === 'NumberType' ? 'number' : 'boolean';
        const actualType = this.inferType(varDecl.expression);

        if (actualType !== 'unknown' && actualType !== expectedType) {
            accept('error', `Type mismatch: Cannot assign '${actualType}' to a variable of type '${expectedType}'.`, {
                node: varDecl,
                property: 'expression'
            });
        }
    }

    checkUninitializedVariables(container: Func | EntryFunc, accept: ValidationAcceptor): void {
        const initialized = new Set<Declaration>();

        if (container.$type === 'Func') {
            const func = container as Func;
            func.parameter?.forEach(p => initialized.add(p));
        }

        const allNodes = AstUtils.streamAllContents(container);

        for (const node of allNodes) {
            if (node.$type === 'VarDecl') {
                const decl = node as VarDecl;
                if (decl.expression) {
                    initialized.add(decl);
                }
            } else if (node.$type === 'VarCallExpr') {
                const call = node as VarCallExpr;
                const decl = call.declaration?.ref;
                if (!decl) continue;

                const parent = call.$container;
                const isLeftOfAssignment = parent?.$type === 'VarAssign' && (parent as VarAssign).varCallExpr === call;

                if (isLeftOfAssignment) {
                    initialized.add(decl);
                } else {
                    if (!initialized.has(decl)) {
                        accept('warning', `Variable '${decl.name}' is used before being assigned a value.`, {
                            node: call,
                            property: 'declaration'
                        });
                    }
                }
            }
        }
    }

    checkReturnType(returnStmt: Return, accept: ValidationAcceptor): void {
        let container = returnStmt.$container;

        while (container && container.$type !== 'Func' && container.$type !== 'EntryFunc') {
            container = container.$container;
        }

        if (!container) return;

        let expectedType = 'void';
        if (container.$type === 'Func') {
            const funcType = (container as Func).type?.$type;
            if (funcType === 'NumberType') expectedType = 'number';
            else if (funcType === 'BooleanType') expectedType = 'boolean';
        }

        const actualType = this.inferType(returnStmt.expression);

        if (actualType !== 'unknown') {
            if (actualType !== expectedType) {
                accept('error', `Type mismatch: Expected return type '${expectedType}', but found '${actualType}'.`, {
                    node: returnStmt,
                    property: 'expression'
                });
            }
        }
    }

    checkFunctionCallArguments(funcCall: FuncCall, accept: ValidationAcceptor): void {
        const func = funcCall.function?.ref;
        if (!func) return;

        const expectedParams = func.parameter || [];
        const providedArgs = funcCall.params || [];

        if (expectedParams.length !== providedArgs.length) {
            accept('error', `Expected ${expectedParams.length} arguments, but got ${providedArgs.length}.`, {
                node: funcCall,
                property: 'function'
            });
        }

        const minLen = Math.min(expectedParams.length, providedArgs.length);

        for (let i = 0; i < minLen; i++) {
            const expectedParam = expectedParams[i];
            const providedArg = providedArgs[i];

            let expectedType = 'unknown';
            if (expectedParam.datatype) {
                expectedType = expectedParam.datatype.$type === 'NumberType' ? 'number' : 'boolean';
            }

            const actualType = this.inferType(providedArg);

            if (actualType !== 'unknown' && expectedType !== 'unknown' && actualType !== expectedType) {
                accept('error', `Argument type mismatch for parameter '${expectedParam.name}': Expected '${expectedType}', but found '${actualType}'.`, {
                    node: funcCall,
                    property: 'params',
                    index: i
                });
            }
        }
    }

    checkUnusedReturnValue(callStmt: CallStmt, accept: ValidationAcceptor): void {
        const funcCall = callStmt.funcCall;
        if (!funcCall) return;

        const func = funcCall.function?.ref;
        if (!func || !func.type) return;

        if (func.type.$type === 'NumberType' || func.type.$type === 'BooleanType') {
            const returnedType = func.type.$type === 'NumberType' ? 'number' : 'boolean';
            accept('warning', `The return value of this function is '${returnedType}' but it is never used.`, {
                node: callStmt,
                property: 'funcCall'
            });
        }
    }

    checkSelfReferenceInDeclaration(varDecl: VarDecl, accept: ValidationAcceptor): void {
        if (!varDecl.expression) return;

        const nodesToCheck = [varDecl.expression, ...AstUtils.streamAllContents(varDecl.expression)];

        for (const node of nodesToCheck) {
            if (node.$type === 'VarCallExpr') {
                const call = node as VarCallExpr;
                if (call.declaration?.ref === varDecl) {
                    accept('error', `Cannot use variable '${varDecl.name}' in its own initialization.`, {
                        node: call,
                        property: 'declaration'
                    });
                }
            }
        }
    }

    /**
     * Garantit qu'une fonction typée (number ou boolean) contient bien un return.
     */
    checkFunctionHasReturn(func: Func, accept: ValidationAcceptor): void {
        const type = func.type?.$type;

        // Si le type est VoidType ou non défini, aucune vérification nécessaire ici
        if (!type || type === 'VoidType') {
            return;
        }

        const expectedTypeName = type === 'NumberType' ? 'number' : 'boolean';

        // On récupère tous les statements de type Return dans le corps de la fonction
        const allReturns = AstUtils.streamAllContents(func).filter(n => n.$type === 'Return').toArray() as Return[];

        if (allReturns.length === 0) {
            accept('error', `A function of type '${expectedTypeName}' must return a value.`, {
                node: func,
                property: 'type'
            });
        }

        // Optionnel : Vous pouvez aussi vérifier que chaque 'Return' trouvé possède bien une expression.
        for (const ret of allReturns) {
            if (!ret.expression) {
                accept('error', `Return statement must return a value of type '${expectedTypeName}'.`, {
                    node: ret
                });
            }
        }
    }

    /**
     * Vérifie que les commandes de rotation reçoivent une expression numérique.
     */
    checkClockRotationType(node: Clock | Unclock, accept: ValidationAcceptor): void {
        const actualType = this.inferType(node.expression);
        if (actualType !== 'number' && actualType !== 'unknown') {
            accept('error', `Rotation angle must be a 'number', but found '${actualType}'.`, {
                node: node,
                property: 'expression'
            });
        }
    }

    /**
     * Vérifie que les deux côtés d'une opération binaire ont le même type.
     * Exemple: count > 1 (number vs number) OK, count > true (number vs boolean) ERROR.
     */
    checkBinaryOperationTypes(node: any, accept: ValidationAcceptor): void {
        // On récupère les expressions gauche et droite (communes à tous vos types d'Op)
        const leftExpr = node.leftExpr as Expression;
        const rightExpr = node.rightExpr as Expression;

        if (!leftExpr || !rightExpr) return;

        const leftType = this.inferType(leftExpr);
        const rightType = this.inferType(rightExpr);

        if (leftType !== 'unknown' && rightType !== 'unknown' && leftType !== rightType) {
            accept('error', `Type mismatch: Cannot compare or operate between '${leftType}' and '${rightType}'.`, {
                node: node
            });
        }

        // Optionnel : Forcer les opérateurs arithmétiques (+, -, *, /) à n'accepter que des numbers
        const arithmeticOps = ['PlusOp', 'MinusOp', 'MultOp', 'DivOp'];
        if (arithmeticOps.includes(node.$type)) {
            if (leftType === 'boolean' || rightType === 'boolean') {
                accept('error', `Arithmetic operations are only allowed on 'number'.`, {
                    node: node
                });
            }
        }
    }

}