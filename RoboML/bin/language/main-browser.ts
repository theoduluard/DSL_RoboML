import { EmptyFileSystem, URI } from 'langium';
import { startLanguageServer } from 'langium/lsp';
import { BrowserMessageReader, BrowserMessageWriter, createConnection } from 'vscode-languageserver/browser.js';
import { createRoboMLServices } from './robo-ml-module.js';
import { RoboMLProgram } from './generated/ast.js';
import { Robot } from '../../interpreter/src/web/simulator/entities.js';
import { BaseScene } from '../../interpreter/src/web/simulator/scene.js';
import { Vector } from '../../interpreter/src/web/simulator/utils.js';
import { RoboMLInterpreter } from '../semantics/interpreter.js';
import { RoboMLProgram as VisitorRoboMLProgram } from '../semantics/robo-ml-visitor.js';

declare const self: DedicatedWorkerGlobalScope;

const messageReader = new BrowserMessageReader(self);
const messageWriter = new BrowserMessageWriter(self);

const connection = createConnection(messageReader, messageWriter);

const { shared } = createRoboMLServices({ connection, ...EmptyFileSystem });

startLanguageServer(shared);

function getModelFromUri(uri: string): RoboMLProgram | undefined {
    const document = shared.workspace.LangiumDocuments.getDocument(URI.parse(uri));
    if(document && (document.diagnostics === undefined || document.diagnostics.filter((i) => i.severity === 1).length === 0)) {
        return document.parseResult.value as RoboMLProgram;
    }
    return undefined;
}

connection.onNotification("custom/execute", async (uri: string) => {
    const model = getModelFromUri(uri);
    if (model) {
        const scene = new BaseScene(); 
        
        const robot = new Robot(
            new Vector(1000, 1000), 
            new Vector(200, 200), 
            0, 
            5,
            scene
        );
        scene.robot = robot;

        const interpreter = new RoboMLInterpreter(robot);
        
        const resultScene = interpreter.visitRoboMLProgram(model as VisitorRoboMLProgram);

        connection.sendNotification("custom/executionResult", resultScene);
    }
});