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
        // Remonte l'arbre manuellement pour trouver la fonction parente
        let container = varDecl.$container;
        while (container && container.$type !== 'Func' && container.$type !== 'EntryFunction') {
            container = container.$container;
        }

        if (!container || !varDecl.name) return;

        // Récupération des statements du bloc
        const statements = (container as Func | EntryFunction).statement || [];

        // Recherche d'une autre déclaration avec le même nom
        const duplicate = statements.find(s =>
            s.$type === 'VarDecl' &&
            s !== varDecl &&
            (s as VarDecl).name === varDecl.name
        );

        if (duplicate) {
            accept('error', `La variable '${varDecl.name}' est déjà définie dans cette portée.`, {
                node: varDecl,
                property: 'name'
            });
        }
    }

}