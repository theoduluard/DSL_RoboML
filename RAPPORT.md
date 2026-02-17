# RoboML Project

[TOC]

## Ecore model organization

![Ecode model for RoboML language project](./images/archi_roboml.png)

- ``RoboMLProgram`` : This is the root of the program. It contains (composition) exactly one EntryFunction (``EntryFunc``), which is the main function, and an optional list of Functions (``Func``, auxiliar functions).
- ``Func`` : Represents a user-defined function. It has a name as string, contains a list of Parameters and a list of statements (instructions), and it defines a return type.
- ``EntryFunc`` : Represents the entry point of the program. It is always called *entry*, contains a list of statements, and it is mandatory for it to be of type *void*.
- ``Parameter`` : Represents a function argument. It has a name and a data type.
- ``Statement`` : This abstract class generalizes all executable instructions. It is contained within functions. Its subclasses are:
    - Variable management :
        - ``VarDecl`` : Variable declaration. Defines a new variable with a name, a data type, and an initialization expression.
        - ``VarAssign`` :  Assignes an expression to an already declared variable. It modifies the value of a variable by identifying the variable and assigning a new value expression.
        - ``Loop`` : A loop (likely a "While" loop). It contains an expression which is the condition and a body (list of statements).
    - Control Flow (``ControlStruct``) :
        - ``If`` : A conditional structure. It contains an expression which is the condition, a thenBody (statements if true), and an elseBody (statements if false).
        - ``Return`` : Returns a value from a function. It contains an optional expression (for instance, void function doesn't return any value).
        - ``CallStmt`` : Allows calling a function that does not return anything (or whose return is ignored) as a standalone statement.
    - Robot Actions (``Primitive``) :
        - ``SpeedSetter``: Sets the robot's speed via an expression and a distance unit.
        - ``Rotation`` (Abstract): Rotation actions. ``Clock`` (Clockwise) and ``Unclock`` (Counter-clockwise). They take an axpression, the value of the angle.
        - ``Movement`` (Abstract): Linear movement actions. It is associated with a distance unit.``Forward``, ``Backward``, ``Left``, ``Right``. They all take an expression, which is the disatnce to travel.
- ``Expression`` : This abstract class represents anything that can be evaluated to yield a value.
    - Constants :
        - ``NumberConst`` : A raw integer value (EInt).
        - ``BooleanConst`` : A raw boolean value (true/false).
    - Data Access:
        - ``VarCallExpr`` : Variable call. It references a variable declaration.
    - Function calls:
        - ``FuncCall``: Function call inside an expression. It references a function definition and contains a list of parameter expression value.
    - Sensors (``SensorExpr``) : 
        - ``TimeGetter`` : Returns the current timestamp.
        - ``ObstacleDistanceGetter`` : Returns the distance to an obstacle in a specific distance unit.
    - Binary Operations (``BinaryExpr``): They combine two expressions.
        - ``ArithmeticExpr``: Arithmetic operations (``PlusOp``, ``MinusOp``, ``MultOp``, ``DivOp``). They take two number typed expression and return an number typed expression.
        - ``LogicExpr:`` Boolean logic (``AndOp``, ``OrOp``). They take two boolean typed expression and return a boolean typed expression.
        - ``ComparisonExpr:`` Comparisons (``EqualOp``, ``DiffOp``, ``SupOp`` (>), ``InfOp`` (<)). They take number types expression and return boolean typed expression.

- Types and Units
    - **Type** : Base class for types.
        - **VoidType** : Used for functions returning nothing (especially EntryFunc).
        - **Datatype** : Types carrying data (NumberType, BooleanType). 
    - **DistanceUnit** : Units of measurement (**Meters**, **Centimeters**, **Millimeters**).

NB : Type checking is not executed at this step. See [validator](#validator) and [type-checking visitor](#type-checking-visitor) sections.

## AST example

For the following code (The following syntax is not contratual): 

```c
// Auxiliar fonction with parameters and return type
function emergency(number speed) boolean {
    setSpeed(speed m)
    Backward(50 cm)
    Clock(180)
    return true
}

// Main Function starts here
var time = getTime()
var dist = getDistance()

setSpeed(10 cm)

loop (dist < 100 and time > 0) {
    dist = getDistance()
    
    if (dist < 10) {
        emergency(20)
    } else {
        Forward(dist / 2)
    }
    
    time = getTime()
}
```

Here is the AST :

```
RoboMLProgram
 ├── Func (name: "emergency", type: BooleanType)
 │    ├── Parameter (name: "speed", type: number)
 │    ├── Statement: SpeedSetter
 │    │    ├── expression: VarCallExpr (ref: "speed")
 │    │    └── unit: Meters
 │    ├── Statement: Backward
 │    │    ├── expression: NumberConst (50)
 │    │    └── unit: Centimeters
 │    ├── Statement: Clock
 │    │    └── expression: NumberConst (180)
 │    └── Statement: Return
 │         └── expression: BooleanConst (true)
 │
 └── EntryFunc
      ├── Statement: VarDecl (name: "time")
      │    └── expression: TimeGetter
      ├── Statement: VarDecl (name: "dist")
      │    └── expression: ObstacleDistanceGetter
      ├── Statement: SpeedSetter
      │    ├── expression: NumberConst (10)
      │    └── unit: Centimeters
      │
      └── Statement: Loop
           ├── condition: AndOp
           │    ├── left: InfOp (<)
           │    │    ├── left: VarCallExpr ("dist")
           │    │    └── right: NumberConst (100)
           │    └── right: SupOp (>)
           │         ├── left: VarCallExpr ("time")
           │         └── right: NumberConst (0)
           └── body
                ├── Statement: VarAssign
                │    ├── var: VarCallExpr ("dist")
                │    └── value: ObstacleDistanceGetter
                ├── Statement: If
                │    ├── condition: InfOp (<)
                │    │    ├── left: VarCallExpr ("dist")
                │    │    └── right: NumberConst (10)
                │    ├── thenBody
                │    │    └── CallStmt
                │    │         └── FuncCall ("emergency")
                │    │              └── params:         NumberConst (20)
                │    └── elseBody
                │         └── Forward
                │              └── expression: DivOp (/)
                │                   ├── left: VarCallExpr ("dist")
                │                   └── right: NumberConst (2)
                └── Statement: VarAssign
                     ├── var: VarCallExpr ("time")
                     └── value: TimeGetter
```

```mermaid
graph TD
    Root[RoboMLProgram]
    
    %% --- Function Definition ---
    Func[Func: emergency]
    Param[Parameter: speed]
    
    FuncStmt1[SpeedSetter]
    FuncStmt2[Backward]
    FuncStmt3[Clock]
    FuncStmt4[Return]
    
    Root --> Func
    Func --> Param
    Func --> FuncStmt1 & FuncStmt2 & FuncStmt3 & FuncStmt4
    
    %% --- Entry Function ---
    Entry[EntryFunc]
    Root --> Entry
    
    %% Declarations
    VarTime[VarDecl: time]
    VarDist[VarDecl: dist]
    Entry --> VarTime & VarDist
    
    %% Speed Set
    SetSpeed[SpeedSetter]
    Entry --> SetSpeed
    
    %% Loop
    LoopStmt[Loop]
    Entry --> LoopStmt
    
    %% Loop Condition (AND)
    CondAnd[AndOp]
    CondInf[InfOp <]
    CondSup[SupOp >]
    LoopStmt -->|condition| CondAnd
    CondAnd --> CondInf & CondSup
    
    %% Loop Body
    AssignDist[VarAssign: dist]
    IfStmt[If]
    AssignTime[VarAssign: time]
    LoopStmt -->|body| AssignDist & IfStmt & AssignTime
    
    %% If Structure
    IfCond[InfOp <]
    CallEmerg[CallStmt: emergency]
    MoveFwd[Forward]
    DivExpr[DivOp /]
    
    IfStmt -->|condition| IfCond
    IfStmt -->|then| CallEmerg
    IfStmt -->|else| MoveFwd
    MoveFwd -->|dist| DivExpr
```

## Concrete Syntax




## Validator

## Visitors

### Type-checking visitor

### Interpreter

### Compiler