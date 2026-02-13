import { ValidationAcceptor, ValidationChecks, AstUtils } from 'langium';
import type { RoboMLAstType, Func, EntryFunction, VarDecl, Parameter, VarCallExpr, FuncCall, RoboML, If, Loop, Statement } from './generated/ast.js';
import type { RoboMLServices } from './robo-ml-module.js';
import { DiagnosticTag } from 'vscode-languageserver-types';

/**
 * Register custom validation checks.
 */
export function registerValidationChecks(services: RoboMLServices) {
    const registry = services.validation.ValidationRegistry;
    const validator = services.validation.RoboMLValidator;
    const checks: ValidationChecks<RoboMLAstType> = {
        RoboML: validator.checkUnusedFunctions,
        Func: [validator.checkFunctionNameStartsWithLowerCase, validator.checkUnusedVariables, validator.checkUnusedParameters, validator.checkDeadCode,
        validator.checkUniqueFunctionName],
        EntryFunction: [validator.checkUnusedVariables, validator.checkDeadCode],
        If: validator.checkDeadCode,
        Loop: validator.checkDeadCode,
        VarDecl: validator.checkUniqueVariableName,
        Parameter: validator.checkUniqueParameterName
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

            if (parent.$type === 'Func' || parent.$type === 'EntryFunction') {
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
                accept('error', `La variable '${varDecl.name}' est déjà définie dans cette portée.`, {
                    node: varDecl,
                    property: 'name'
                });
                return;
            }

            if (parent.$type === 'Func') {
                const duplicateParam = parent.parameter?.find((p: any) => p.name === varDecl.name);
                if (duplicateParam) {
                    accept('error', `La variable '${varDecl.name}' utilise le même nom qu'un paramètre de la fonction.`, {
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
            accept('error', `Le paramètre '${param.name}' est déjà défini dans cette fonction.`, {
                node: param,
                property: 'name'
            });
        }
    }

    /**
     * Vérifie si des variables sont déclarées mais jamais utilisées.
     * Grise la variable dans l'éditeur.
     */
    checkUnusedVariables(container: Func | EntryFunction, accept: ValidationAcceptor): void {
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
                const linkedVar = call.varDecl?.ref;
                if (linkedVar) {
                    usedVariableNames.add(linkedVar.name);
                }
            }
        }

        for (const [name, decl] of declaredVariables) {
            if (!usedVariableNames.has(name)) {
                accept('hint', `La variable '${name}' est déclarée mais jamais utilisée.`, {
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
                // On récupère le nom tapé dans le code (car la référence AST pointe vers VarDecl)
                const refName = call.varDecl?.$refText;
                if (refName) {
                    usedParameterNames.add(refName);
                }
            }
        }

        for (const [name, param] of declaredParameters) {
            if (!usedParameterNames.has(name)) {
                accept('hint', `Le paramètre '${name}' est déclaré mais jamais utilisé.`, {
                    node: param,
                    property: 'name',
                    tags: [DiagnosticTag.Unnecessary]
                });
            }
        }
    }

    checkUnusedFunctions(model: RoboML, accept: ValidationAcceptor): void {
        const declaredFunctions = model.function || [];
        if (declaredFunctions.length === 0) return;

        const usedFunctions = new Set<Func>();
        const allNodes = AstUtils.streamAllContents(model);

        for (const node of allNodes) {
            if (node.$type === 'FuncCall') {
                const call = node as FuncCall;
                // On récupère la référence directe vers la fonction en mémoire
                const linkedFunc = call.function?.ref;
                if (linkedFunc) {
                    usedFunctions.add(linkedFunc);
                }
            }
        }

        for (const func of declaredFunctions) {
            if (!usedFunctions.has(func)) {
                accept('hint', `La fonction '${func.name}' est déclarée mais jamais appelée.`, {
                    node: func,
                    property: 'name',
                    tags: [DiagnosticTag.Unnecessary]
                });
            }
        }
    }

    checkDeadCode(node: Func | EntryFunction | If | Loop, accept: ValidationAcceptor): void {
        const checkStatements = (statements: Statement[]) => {
            let isDead = false;
            for (const stmt of statements) {
                if (isDead) {
                    accept('warning', 'Code mort : cette instruction ne sera jamais exécutée.', {
                        node: stmt,
                        tags: [DiagnosticTag.Unnecessary]
                    });
                }
                if (stmt.$type === 'Return') {
                    isDead = true;
                }
            }
        };

        if (node.$type === 'Func' || node.$type === 'EntryFunction') {
            checkStatements(node.statement || []);
        } else if (node.$type === 'If') {
            checkStatements((node as If).thenBody || []);
            checkStatements((node as If).elseBody || []);
        } else if (node.$type === 'Loop') {
            checkStatements((node as Loop).body || []);
        }
    }

    checkUniqueFunctionName(func: Func, accept: ValidationAcceptor): void {
        const root = func.$container as RoboML;
        if (!root || !root.function || !func.name) return;

        const duplicate = root.function.find(f =>
            f !== func &&
            f.name === func.name
        );

        if (duplicate) {
            accept('error', `Une fonction nommée '${func.name}' existe déjà.`, {
                node: func,
                property: 'name'
            });
        }
    }

}