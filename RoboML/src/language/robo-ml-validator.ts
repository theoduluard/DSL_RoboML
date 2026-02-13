import type { ValidationAcceptor, ValidationChecks } from 'langium';
import type { RoboMLAstType, Func } from './generated/ast.js';
import type { RoboMLServices } from './robo-ml-module.js';

/**
 * Register custom validation checks.
 */
export function registerValidationChecks(services: RoboMLServices) {
    const registry = services.validation.ValidationRegistry;
    const validator = services.validation.RoboMLValidator;
    const checks: ValidationChecks<RoboMLAstType> = {
        Func: validator.checkFunctionNameStartsWithLowerCase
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

}