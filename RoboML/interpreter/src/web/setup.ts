import { MonacoLanguageClient } from 'monaco-languageclient';
import { Scene } from './simulator/scene.js';
import { Wall } from './lib/wall.js';
import { Robot } from './lib/robot.js';
import p5 from "./lib/sketch.js";

export function setup(client: MonacoLanguageClient, uri: string) {
    const win = window as any;

    // --- Modals for TypeChecking ---
    var errorModal = document.getElementById("errorModal")! as HTMLElement;
    var validModal = document.getElementById("validModal")! as HTMLElement;
    var closeError = document.querySelector("#errorModal .close")! as HTMLElement;
    var closeValid = document.querySelector("#validModal .close")! as HTMLElement;
    
    closeError.onclick = function() { errorModal.style.display = "none"; }
    closeValid.onclick = function() { validModal.style.display = "none"; }
    
    window.onclick = function(event) {
        if (event.target == validModal) validModal.style.display = "none";
        if (event.target == errorModal) errorModal.style.display = "none";
    } 

    // --- 1. Notification Handlers (Received from Server) ---

    const hello = (async (person: string) => {
        console.log(`Hello ${person}!`)
    });

    // Received when the server has finished interpreting the code
    const receiveExecutionResult = (async (scene: Scene) => {
        console.log("Scene received from server:", scene);
        setupSimulator(scene);
    });


    function setupSimulator(scene: Scene) {
        win.entities = []; 

        const wideSide = Math.max(scene.size.x, scene.size.y);
        let factor = 1000 / wideSide;

        win.scene = scene;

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


    client.onNotification('custom/hello', hello);
    client.onNotification('custom/executionResult', receiveExecutionResult);
    win.hello = () => client.sendNotification('custom/hello');
    win.execute = () => client.sendNotification('custom/execute', uri);
}