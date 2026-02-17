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

    isColliding(): boolean {
        const entities = this.scene.entities;

        const halfX = this.size.x / 2;
        const halfY = this.size.y / 2;

        const rLeft = this.pos.x - halfX;
        const rRight = this.pos.x + halfX;
        const rTop = this.pos.y - halfY;
        const rBottom = this.pos.y + halfY;

        for (const entity of entities) {
            if (entity === this) continue;

            if (entity.type === "Wall") {
                const p1 = entity.pos;
                const p2 = entity.size;

                if (this.lineIntersectsRect(p1, p2, rLeft, rTop, rRight, rBottom)) {
                    return true;
                }
            } 
            else {
                const eLeft = entity.pos.x;
                const eRight = entity.pos.x + entity.size.x;
                const eTop = entity.pos.y;
                const eBottom = entity.pos.y + entity.size.y;

                const xOverlap = rLeft < eRight && rRight > eLeft;
                const yOverlap = rTop < eBottom && rBottom > eTop;

                if (xOverlap && yOverlap) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Helper pour vérifier si une ligne (p1-p2) touche le rectangle du robot
     */
    private lineIntersectsRect(p1: Vector, p2: Vector, left: number, top: number, right: number, bottom: number): boolean {
        if ((p1.x > left && p1.x < right && p1.y > top && p1.y < bottom) ||
            (p2.x > left && p2.x < right && p2.y > top && p2.y < bottom)) {
            return true;
        }

        if (this.lineIntersectsLine(p1, p2, {x: left, y: top}, {x: right, y: top})) return true;
        if (this.lineIntersectsLine(p1, p2, {x: left, y: bottom}, {x: right, y: bottom})) return true;
        if (this.lineIntersectsLine(p1, p2, {x: left, y: top}, {x: left, y: bottom})) return true;
        if (this.lineIntersectsLine(p1, p2, {x: right, y: top}, {x: right, y: bottom})) return true;

        return false;
    }

    /**
     * Helper mathématique : Intersection segment-segment standard
     */
    private lineIntersectsLine(a1: {x:number, y:number}, a2: {x:number, y:number}, b1: {x:number, y:number}, b2: {x:number, y:number}): boolean {
        const det = (a2.x - a1.x) * (b2.y - b1.y) - (b2.x - b1.x) * (a2.y - a1.y);
        if (det === 0) return false;

        const lambda = ((b2.y - b1.y) * (b2.x - a1.x) + (b1.x - b2.x) * (b2.y - a1.y)) / det;
        const gamma = ((a1.y - a2.y) * (b2.x - a1.x) + (a2.x - a1.x) * (b2.y - a1.y)) / det;

        return (0 < lambda && lambda < 1) && (0 < gamma && gamma < 1);
    }

    /**
     * Helper pour enregistrer l'état actuel
     */
    private tick() {
        this.scene.time += 1;
        this.scene.timestamps.push(new Timestamp(this.scene.time, this));
    }

    /**
     * Gère le mouvement et le rebond pour toute les directions.
     */
    private applyMovement(moveAngle: number, distance: number): void {        
        let travelled = 0;
        const direction = distance >= 0 ? 1 : -1;
        const totalDist = Math.abs(distance);
        
        while (travelled < totalDist) {            
            const stepSize = Math.min(this.speed, totalDist - travelled);            
            const moveVec = Vector.fromAngle(moveAngle, stepSize * direction);            
            this.pos = this.pos.plus(moveVec);
            
            if (this.isColliding()) {
                this.tick();
                const recoilStep = 2;
                const backtrackVec = Vector.fromAngle(moveAngle, recoilStep * -direction);
                
                let safety = 0;
                
                while (this.isColliding() && safety < 100) {
                    this.pos = this.pos.plus(backtrackVec);
                    safety++;
                    this.tick();
                }

                const marginVec = Vector.fromAngle(moveAngle, 1 * -direction);
                this.pos = this.pos.plus(marginVec);
                this.tick();
                return; 
            }
            
            travelled += stepSize;
            this.tick();
        }
    }
    
    move(dist: number): void {
        this.applyMovement(this.rad, dist);
    }

    side(dist: number): void {
        this.applyMovement(this.rad - (Math.PI / 2), dist);
    }

    turn(angle: number): void {
        const direction = angle > 0 ? 1 : -1;
        let remainingAngle = Math.abs(angle);
        const rotationSpeed = this.speed * 0.1;

        while (remainingAngle > 0) {
            const step = Math.min(rotationSpeed, remainingAngle);
            this.rad += step * direction * (Math.PI / 180);
            
            remainingAngle -= step;
            
            this.tick();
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