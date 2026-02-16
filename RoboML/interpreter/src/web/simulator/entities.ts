import { Vector, Ray } from './utils.js';
import { Scene } from "./scene.js"

export interface Entities {
    type:string;
    pos:Vector;
    size:Vector;

    intersect(ray: Ray) : Vector[];
}

export class Robot implements Entities{
    type:string = "Robot";
    scene:Scene;
    pos:Vector;
    size:Vector;
    rad:number;
    speed:number
  
    constructor(pos:Vector, size:Vector, angle:number, speed:number, scene:Scene) {
        this.pos = pos;
        this.size = size;
        this.rad = angle * Math.PI / 180;
        this.speed = speed;
        this.scene = scene;
    }
  
    intersect(ray :Ray) : Vector[] {
        return [] as Vector[];
    }

    /**
     * Tourne le robot sur place.
     * Génère une animation fluide en interpolant degré par degré.
     */
    turn(angle:number) : void {
        const step = angle > 0 ? 1 : -1;
        const absAngle = Math.abs(angle);

        for (let i = 0; i < absAngle; i++) {
            this.rad += step * (Math.PI / 180);
            
            this.scene.time += 1;
            this.scene.timestamps.push(new Timestamp(this.scene.time, this));
        }
    }

    /**
     * Avance (dist > 0) ou recule (dist < 0) dans la direction actuelle.
     * Utilise 'speed' pour déterminer la distance parcourue par 'tick' de simulation.
     */
    move(dist:number) : void {
        let travelled = 0;
        const direction = dist >= 0 ? 1 : -1;
        const totalDist = Math.abs(dist);
        
        while (travelled < totalDist) {
            const stepSize = Math.min(this.speed, totalDist - travelled);
            
            const vec = Vector.fromAngle(this.rad, stepSize * direction);
            this.pos = this.pos.plus(vec);
            
            travelled += stepSize;
            
            this.scene.time += 1;
            this.scene.timestamps.push(new Timestamp(this.scene.time, this));
        }
    }

    /**
     * Déplacement latéral (Strafe).
     * Mouvement perpendiculaire à l'orientation actuelle sans changer l'angle du regard.
     */
    side(dist:number) : void {
        let travelled = 0;
        const direction = dist >= 0 ? 1 : -1;
        const totalDist = Math.abs(dist);
        const sideAngle = this.rad + (Math.PI / 2);

        while (travelled < totalDist) {
            const stepSize = Math.min(this.speed, totalDist - travelled);
            
            const vec = Vector.fromAngle(sideAngle, stepSize * direction);
            this.pos = this.pos.plus(vec);
            
            travelled += stepSize;

            this.scene.time += 1;
            this.scene.timestamps.push(new Timestamp(this.scene.time, this));
        }
    }

    getRay(){
        return new Ray(this.pos, Vector.fromAngle(this.rad, 10000).scale(-1));
    }
}

export class Timestamp extends Robot{
    time:number;

    constructor(time:number, robot:Robot){
        super(robot.pos.scale(1), robot.size.scale(1), robot.rad, robot.speed, robot.scene);
        this.rad = robot.rad; 
        this.time = time;
    }
}

export class Block implements Entities{
    type:string = "Block";
    pos:Vector;
    size:Vector;
  
    constructor(pos:Vector, size:Vector) {
        this.pos = pos;
        this.size = size;
    }  
  
    intersect(ray :Ray) : Vector[] {
        let getPOI = ray.getPoiFinder()  
        let pois:(Vector|undefined)[] = new Array(4);
        pois[0] = getPOI(this.pos,                            this.pos.plus(this.size.projX()));
        pois[1] = getPOI(this.pos,                            this.pos.plus(this.size.projY()));
        pois[2] = getPOI(this.pos.plus(this.size.projX()),    this.pos.plus(this.size));
        pois[3] = getPOI(this.pos.plus(this.size.projY()),    this.pos.plus(this.size));

        return pois.filter(x => x !== undefined) as Vector[];
    }
}

export class Wall implements Entities{
    type:string = "Wall";
    pos:Vector;
    size:Vector;

    constructor(p1:Vector, p2:Vector) {
        this.pos = p1;
        this.size = p2;
    }
      
    intersect(ray:Ray) : Vector[] {
        const poi = ray.getPoiFinder()(this.pos, this.size);
        return poi ? ([poi] as Vector[]) : ([] as Vector[]);
    }
}