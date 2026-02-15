import { type Module, inject } from 'langium';
import { createDefaultModule, createDefaultSharedModule, type DefaultSharedModuleContext, type LangiumServices, type LangiumSharedServices, type PartialLangiumServices } from 'langium/lsp';
import { RoboMLGeneratedModule, RoboMLGeneratedSharedModule } from './generated/module.js';
import { RoboMLValidator, registerValidationChecks } from './robo-ml-validator.js';
import { RoboMLAcceptWeaver } from '../semantics/robo-ml-accept-weaver.js';

/**
 * Declaration of custom services - add your own service classes here.
 */
export type RoboMLAddedServices = {
    validation: {
        RoboMLValidator: RoboMLValidator
    }
}

/**
 * Union of Langium default services and your custom services - use this as constructor parameter
 * of custom service classes.
 */
export type RoboMLServices = LangiumServices & RoboMLAddedServices

/**
 * Dependency injection module that overrides Langium default services and contributes the
 * declared custom services. The Langium defaults can be partially specified to override only
 * selected services, while the custom services must be fully specified.
 */
export const RoboMLModule: Module<RoboMLServices, PartialLangiumServices & RoboMLAddedServices> = {
    validation: {
        RoboMLValidator: () => new RoboMLValidator()
    }
};

/**
 * Create the full set of services required by Langium.
 */
export function createRoboMLServices(context: DefaultSharedModuleContext): {
    shared: LangiumSharedServices,
    RoboML: RoboMLServices
} {
    const shared = inject(
        createDefaultSharedModule(context),
        RoboMLGeneratedSharedModule
    );
    const RoboML = inject(
        createDefaultModule({ shared }),
        RoboMLGeneratedModule,
        RoboMLModule
    );
    shared.ServiceRegistry.register(RoboML);
    registerValidationChecks(RoboML);
    
    new RoboMLAcceptWeaver(RoboML);

    if (!context.connection) {
        shared.workspace.ConfigurationProvider.initialized({});
    }

    return { shared, RoboML };
}