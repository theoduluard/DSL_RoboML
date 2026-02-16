import type { RoboMLProgram } from '../language/generated/ast.js';
import chalk from 'chalk';
import { Command } from 'commander';
import { createRoboMLServices } from '../language/robo-ml-module.js';
import { RoboMLCompiler } from '../semantics/compiler.js';
import { extractAstNode } from './cli-util.js';
import { generateJavaScript } from './generator.js';
import { NodeFileSystem } from 'langium/node';
import { AstNode, AstUtils } from 'langium';
import * as url from 'node:url';
import * as fs from 'node:fs/promises';
import * as fss from 'fs';
import * as path from 'node:path';
const __dirname = url.fileURLToPath(new URL('.', import.meta.url));

const packagePath = path.resolve(__dirname, '..', '..', 'package.json');
const packageContent = await fs.readFile(packagePath, 'utf-8');

export const generateAction = async (fileName: string, opts: GenerateOptions): Promise<void> => {
    const services = createRoboMLServices(NodeFileSystem).RoboML;
    const model = await extractAstNode<RoboMLProgram>(fileName, services);
    const generatedFilePath = generateJavaScript(model, fileName, opts.destination);
    console.log(chalk.green(`JavaScript code generated successfully: ${generatedFilePath}`));
};

export type GenerateOptions = {
    destination?: string;
}

export default function runCli(): void {
    const program = new Command();

    program.version(JSON.parse(packageContent).version);

    program
        .command('compile')
        .argument('<file>', 'source file (i.e. .robo)')
        .option('-d, --destination <dir>', 'destination directory of generating')
        .description('Compile a RoboML program into an Arduino .ino file')
        .action(compileAction);
    program.parse(process.argv);
}

export function weaveAcceptMethods(node: AstNode) {
    AstUtils.streamAllContents(node).forEach((child: any) => {
        child.accept = function (visitor: any) {
            const methodName = `visit${child.$type}`;
            if (typeof visitor[methodName] === 'function') {
                return visitor[methodName](this);
            }
        };
    });

    (node as any).accept = function (visitor: any) {
        return visitor[`visit${node.$type}`](this);
    };
}

export const compileAction = async (fileName: string, opts: any): Promise<void> => {
    const services = createRoboMLServices(NodeFileSystem).RoboML;
    const model = await extractAstNode<RoboMLProgram>(fileName, services);

    weaveAcceptMethods(model);

    const compiler = new RoboMLCompiler();
    const generatedCode = compiler.visitRoboMLProgram(model as any);

    const outDir = opts.destination || '.';
    if (!fss.existsSync(outDir)) {
        fss.mkdirSync(outDir, { recursive: true });
    }

    const outputName = path.parse(fileName).name + '.ino';
    const outputPath = path.join(outDir, outputName);

    fss.writeFileSync(outputPath, generatedCode);
    console.log(`Code Arduino généré avec succès dans : ${outputPath}`);
};

runCli();
