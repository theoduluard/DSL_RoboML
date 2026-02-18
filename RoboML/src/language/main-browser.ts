import { EmptyFileSystem, URI } from 'langium';
import { startLanguageServer } from 'langium/lsp';
import { BrowserMessageReader, BrowserMessageWriter, createConnection } from 'vscode-languageserver/browser.js';
import { createRoboMLServices } from './robo-ml-module.js';
import { RoboMLProgram } from './generated/ast.js';
import { BaseScene } from '../../interpreter/src/web/simulator/scene.js';
import { RoboMLInterpreter } from '../semantics/interpreter.js';
import { RoboMLTypeChecker } from '../semantics/type-checker.js';


declare const self: DedicatedWorkerGlobalScope;

const messageReader = new BrowserMessageReader(self);
const messageWriter = new BrowserMessageWriter(self);

const connection = createConnection(messageReader, messageWriter);

const { shared } = createRoboMLServices({ connection, ...EmptyFileSystem });

startLanguageServer(shared);

function getDocument(uri: string) {
    return shared.workspace.LangiumDocuments.getDocument(URI.parse(uri));
}

connection.onNotification("custom/execute", async (uri: string) => {
    const document = getDocument(uri);
    
    if (!document || (document.diagnostics && document.diagnostics.filter(d => d.severity === 1).length > 0)) {
        console.error("Impossible d'exécuter : Le document contient des erreurs de syntaxe.");
        return;
    }

    const model = document.parseResult.value as RoboMLProgram;
    const scene = new BaseScene(); 
    const interpreter = new RoboMLInterpreter(scene.robot);
    
    try{
        interpreter.visitRoboMLProgram(model as any); 
        connection.sendNotification("custom/executionResult", {
            status: 'ok',
            response: scene
        });
    }
    catch (e){
        connection.sendNotification("custom/executionResult", {
            status: 'error',
            response: 'Stack overflow. Check loops and recursions before launching again.'
        });
    }
    
});

connection.onNotification('custom/validate', async (uri: string) => {
    const document = getDocument(uri);
    
    if (!document) {
        connection.sendNotification('custom/validationResult', { status: 'error', message: "File not found." });
        return;
    }

    if (document.diagnostics && document.diagnostics.filter(d => d.severity === 1).length > 0) {
        connection.sendNotification('custom/validationResult', { 
            status: 'error', 
            message: "Invalid syntax. Please correct type and grammar errors before verifying again." 
        });
        return;
    }

    const model = document.parseResult.value as RoboMLProgram;
    const typeChecker = new RoboMLTypeChecker();

    try {
        typeChecker.visitRoboMLProgram(model as any);
        connection.sendNotification('custom/validationResult', { status: 'ok', message: "Valid types and code." });
    } catch (e) {
        const errorMessage = e instanceof Error ? e.message : "Erreur inconnue";
        connection.sendNotification('custom/validationResult', { status: 'error', message: errorMessage });
    }
});