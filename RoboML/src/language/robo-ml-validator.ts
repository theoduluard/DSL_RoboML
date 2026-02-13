import type { ValidationAcceptor, ValidationChecks } from 'langium';
import type { RoboMLAstType, Func, EntryFunction, VarDecl } from './generated/ast.js';
import type { RoboMLServices } from './robo-ml-module.js';

/**
 * Register custom validation checks.
 */
export function registerValidationChecks(services: RoboMLServices) {
    const registry = services.validation.ValidationRegistry;
    const validator = services.validation.RoboMLValidator;
    const checks: ValidationChecks<RoboMLAstType> = {
        Func: validator.checkFunctionNameStartsWithLowerCase,
        VarDecl: validator.checkUniqueVariableName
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
        let container = varDecl.$container;
        while (container && container.$type !== 'Func' && container.$type !== 'EntryFunction') {
            container = container.$container;
        }

        if (!container || !varDecl.name) return;

        if (container.$type === 'Func') {
            const func = container as Func;
            const parameters = func.parameter || [];

            const duplicateParam = parameters.find(p => p.name === varDecl.name);

            if (duplicateParam) {
                accept('error', `La variable '${varDecl.name}' utilise le même nom qu'un paramètre de la fonction.`, {
                    node: varDecl,
                    property: 'name'
                });
                return;
            }
        }

        const statements = (container as Func | EntryFunction).statement || [];
        const duplicateVar = statements.find(s =>
            s.$type === 'VarDecl' &&
            s !== varDecl &&
            (s as VarDecl).name === varDecl.name
        );

        if (duplicateVar) {
            accept('error', `La variable '${varDecl.name}' est déjà définie dans cette portée.`, {
                node: varDecl,
                property: 'name'
            });
        }
    }

}