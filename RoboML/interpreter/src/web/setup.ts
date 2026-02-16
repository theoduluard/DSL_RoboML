import { MonacoLanguageClient } from 'monaco-languageclient';
import { Scene } from './simulator/scene.js';
import { Wall } from './lib/wall.js';
import { Robot } from './lib/robot.js';
import p5 from "./lib/sketch.js";

export function setup(client: MonacoLanguageClient, uri: string) {
    const win = window as any;

    const errorModal = document.getElementById("errorModal") as HTMLElement;
    const validModal = document.getElementById("validModal") as HTMLElement;
    
    const errorModalBody = document.querySelector("#errorModal .modal-body") as HTMLElement;
    
    const closeError = document.querySelector("#errorModal .close") as HTMLElement;
    const closeValid = document.querySelector("#validModal .close") as HTMLElement;
    
    if (closeError) {
        closeError.onclick = function() { errorModal.style.display = "none"; }
    }
    if (closeValid) {
        closeValid.onclick = function() { validModal.style.display = "none"; }
    }
    
    window.onclick = function(event) {
        if (event.target == validModal) validModal.style.display = "none";
        if (event.target == errorModal) errorModal.style.display = "none";
    } 

    

    client.onNotification('custom/validationResult', (result: { status: 'ok' | 'error', message: string }) => {
        if (result.status === 'ok') {
            validModal.style.display = "block";
            errorModal.style.display = "none";
        } else {
            if (errorModalBody) errorModalBody.textContent = result.message;
            errorModal.style.display = "block";
            validModal.style.display = "none";
        }
    });

    const receiveExecutionResult = (result: { status: 'ok' | 'error', response: string | Scene }) => {
        if (result.status === 'ok') {
            console.log("Scene received from server:", result.response);
            setupSimulator(result.response as Scene);            
            errorModal.style.display = "none";
        } else {
            if (errorModalBody) errorModalBody.textContent = result.response as string;
            errorModal.style.display = "block";
            validModal.style.display = "none";
        }
    };

    function setupSimulator(scene: Scene) {
        win.entities = []; 

        const wideSide = Math.max(scene.size.x, scene.size.y);
        let factor = 1000 / wideSide;

        win.scene = scene;

        if (scene.entities) {
            scene.entities.forEach((entity) => {
                if (entity.type === "Wall" || entity.type === "Block") {
                    win.entities.push(new Wall(
                        (entity.pos.x) * factor,
                        (entity.pos.y) * factor,
                        (entity.size.x) * factor,
                        (entity.size.y) * factor,
                        p5
                    ));
                }
            });
        }

        if (scene.robot) {
            win.p5robot = new Robot(
                factor,
                scene.robot.pos.x,
                scene.robot.pos.y,
                scene.robot.size.x * factor,
                scene.robot.size.y * factor,
                scene.robot.rad,
                p5
            );
        }
    }

    client.onNotification('custom/executionResult', receiveExecutionResult);

    win.execute = () => client.sendNotification('custom/execute', uri);
    win.validate = () => client.sendNotification('custom/validate', uri);
}