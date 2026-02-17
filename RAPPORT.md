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
                │    │              └── params: NumberConst (20)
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
    %% --- Root ---
    Root[RoboMLProgram]

    %% =========================================
    %% Branch 1: Function "emergency"
    %% =========================================
    FuncEmerg["Func: emergency (type: BooleanType)"]
    Root --> FuncEmerg

    %% Parameter
    ParamSpeed["Parameter: speed (type: number)"]
    FuncEmerg -- parameters --> ParamSpeed

    %% Statement 1: SpeedSetter
    F_Stmt1[SpeedSetter]
    FuncEmerg -- body --> F_Stmt1
    F_S1_Expr["VarCallExpr (ref: speed)"]
    F_S1_Unit[Unit: Meters]
    F_Stmt1 -- expression --> F_S1_Expr
    F_Stmt1 -- unit --> F_S1_Unit

    %% Statement 2: Backward
    F_Stmt2[Backward]
    FuncEmerg -- body --> F_Stmt2
    F_S2_Expr["NumberConst (50)"]
    F_S2_Unit[Unit: Centimeters]
    F_Stmt2 -- expression --> F_S2_Expr
    F_Stmt2 -- unit --> F_S2_Unit

    %% Statement 3: Clock
    F_Stmt3[Clock]
    FuncEmerg -- body --> F_Stmt3
    F_S3_Expr["NumberConst (180)"]
    F_Stmt3 -- expression --> F_S3_Expr

    %% Statement 4: Return
    F_Stmt4[Return]
    FuncEmerg -- body --> F_Stmt4
    F_S4_Expr["BooleanConst (true)"]
    F_Stmt4 -- expression --> F_S4_Expr


    %% =========================================
    %% Branch 2: EntryFunc (Main Program)
    %% =========================================
    Entry[EntryFunc]
    Root --> Entry

    %% Statement 1: VarDecl time
    E_Stmt1["VarDecl: time"]
    Entry -- body --> E_Stmt1
    E_S1_Expr[TimeGetter]
    E_Stmt1 -- expression --> E_S1_Expr

    %% Statement 2: VarDecl dist
    E_Stmt2["VarDecl: dist"]
    Entry -- body --> E_Stmt2
    E_S2_Expr[ObstacleDistanceGetter]
    E_Stmt2 -- expression --> E_S2_Expr

    %% Statement 3: SpeedSetter
    E_Stmt3[SpeedSetter]
    Entry -- body --> E_Stmt3
    E_S3_Expr["NumberConst (10)"]
    E_S3_Unit[Unit: Centimeters]
    E_Stmt3 -- expression --> E_S3_Expr
    E_Stmt3 -- unit --> E_S3_Unit

    %% Statement 4: Loop
    LoopStmt[Loop]
    Entry -- body --> LoopStmt

    %% --- Loop Condition ---
    L_Cond[AndOp]
    LoopStmt -- condition --> L_Cond
    
    %% Left part of AND (dist < 100)
    L_Cond_L["InfOp (<)"]
    L_Cond -- left --> L_Cond_L
    L_CL_L["VarCallExpr (dist)"]
    L_CL_R["NumberConst (100)"]
    L_Cond_L -- left --> L_CL_L
    L_Cond_L -- right --> L_CL_R
    
    %% Right part of AND (time > 0)
    L_Cond_R["SupOp (>)"]
    L_Cond -- right --> L_Cond_R
    L_CR_L["VarCallExpr (time)"]
    L_CR_R["NumberConst (0)"]
    L_Cond_R -- left --> L_CR_L
    L_Cond_R -- right --> L_CR_R

    %% --- Loop Body ---
    
    %% Body Statement 1: VarAssign dist
    L_Body1["VarAssign: dist"]
    LoopStmt -- body --> L_Body1
    LB1_Var["VarCallExpr (dist)"]
    LB1_Val[ObstacleDistanceGetter]
    L_Body1 -- var --> LB1_Var
    L_Body1 -- value --> LB1_Val

    %% Body Statement 2: If Structure
    IfStmt[If]
    LoopStmt -- body --> IfStmt

    %% If Condition (dist < 10)
    If_Cond["InfOp (<)"]
    IfStmt -- condition --> If_Cond
    If_C_L["VarCallExpr (dist)"]
    If_C_R["NumberConst (10)"]
    If_Cond -- left --> If_C_L
    If_Cond -- right --> If_C_R

    %% If Then Body (Call emergency)
    CallEmerg[CallStmt]
    IfStmt -- thenBody --> CallEmerg
    FuncCallEmerg["FuncCall (emergency)"]
    CallEmerg --> FuncCallEmerg
    FC_Param["NumberConst (20)"]
    FuncCallEmerg -- params --> FC_Param

    %% If Else Body (Forward with division)
    MoveFwd[Forward]
    IfStmt -- elseBody --> MoveFwd
    DivExpr["DivOp (/)"]
    MoveFwd -- expression --> DivExpr
    DE_L["VarCallExpr (dist)"]
    DE_R["NumberConst (2)"]
    DivExpr -- left --> DE_L
    DivExpr -- right --> DE_R

    %% Body Statement 3: VarAssign time
    L_Body3["VarAssign: time"]
    LoopStmt -- body --> L_Body3
    LB3_Var["VarCallExpr (time)"]
    LB3_Val[TimeGetter]
    L_Body3 -- var --> LB3_Var
    L_Body3 -- value --> LB3_Val
```

## Concrete Syntax

![](./images/RoboMLProgram.png)
![](./images/EntryFunc.png)
![](./images/Func.png)
![](./images/Parameter.png)

### Statement

![](./images/Statement.png)
![](./images/Return.png)
![](./images/VarDecl.png)
![](./images/VarAssign.png)
![](./images/SpeedSetter.png)
![](./images/If.png)
![](./images/Loop.png)
![](./images/SpeedSetter.png)
![](./images/Unclock.png)
![](./images/Clock.png)
![](./images/Left.png)
![](./images/Right.png)
![](./images/Forward.png)
![](./images/Backward.png)
![](./images/CallStmt.png)


### Expressions

#### Operations

To avoid **left recursion** and to apply **operation priority** such as (from best priority to worse):
1. Atomic expression (``5``, ``false``, ``square()``, ``x``, ``getDistance() in cm``, ``getTimestamp()``)
2. Multiplicative expression (``*``, ``/``)
3. Additive expression (``+``, ``-``)
4. Comparision expression (``>``, ``<``)
5. Equality expression (``==``, ``!=`` )
6. And expression
7. Or expression

![](./images/Expression.png)
![](./images/OrExpression.png)
![](./images/AndExpression.png)
![](./images/EqualityExpression.png)
![](./images/ComparisonExpression.png)
![](./images/AdditiveExpression.png)
![](./images/MultExpression.png)
![](./images/AtomicExpression.png)

![](./images/TimeGetter.png)
![](./images/ObstacleDistanceGetter.png)
![](./images/FuncCall.png)
![](./images/VarCallExpr.png)
![](./images/Declaration.png)

#### Constants

![](./images/NumberConst.png)
![](./images/BooleanConst.png)

### Type and units

![](./images/Type.png)
![](./images/VoidType.png)
![](./images/Datatype.png)
![](./images/NumberType.png)
![](./images/BooleanType.png)

![](./images/DistanceUnit.png)
![](./images/Meters.png)
![](./images/Centimeters.png)
![](./images/Millimeters.png)

![](./images/EInt.png)
![](./images/EBoolean.png)
![](./images/EString.png)

## Validator

The RoboML validator implements a robust set of checks to ensure program correctness and safety. These checks are categorized by their scope and purpose.

### Naming & Uniqueness Constraints
- **Unique Function Names :** Ensures that no two functions share the same name within the program to avoid conflicts.

- **Unique Variable Names :** Verifies that a variable name is unique within its scope (e.g., function, loop, or conditional block) and does not shadow function parameters.

- **Unique Parameter Names :** Checks that all parameter names within a single function definition are distinct.

- **Naming Convention :** Warns if a function name does not start with a lowercase letter, encouraging standard camelCase naming conventions.

### Dead Code & Unused Elements
- **Unused Functions:** Identifies functions that are defined but never called in the program.

- **Unused Variables:** Detects variables that are declared but never referenced.

- **Unused Parameters:** Flags function parameters that are never used within the function body.

- **Dead Code Detection:** Warns about unreachable statements following a return instruction in functions, loops, or conditional blocks.

- **Unused Return Values:** Alerts when a function that returns a value (number or boolean) is called as a standalone statement without assigning or using its result.

### Type Safety & Logic

- **Variable Assignment Types:** Ensures that the value assigned to a variable matches its declared type (e.g., assigning a boolean to a number variable is flagged as an error).

- **Return Type Consistency:** Verifies that a return statement matches the function's declared return type (void, number, or boolean).

- **Binary Operation Compatibility:** Checks that operations (like +, -, >, ==, &&) are performed on compatible types (e.g., preventing number + boolean).

- **Arithmetic Constraints:** Restricts arithmetic operations (+, -, *, /) to numerical operands only.

- **Rotation Angle Type:** Ensures that Clock and Unclock commands receive a numerical expression for the rotation angle.

### Control Flow & Initialization

- **Function Return Requirement:** Errors if a non-void function (typed as number or boolean) lacks a return statement or returns no value.

- **Uninitialized Variables:** Warns if a variable is used before it has been assigned a value.

- **Self-Reference Check:** Prevents a variable from being used in its own initialization expression (e.g., ``var x = x + 1`` at declaration).

- **Argument Mismatch:** Validates that function calls provide the correct number and types of arguments matching the function definition.

## Visitors

The Visitor design pattern is used to traverse the Abstract Syntax Tree (AST) of RoboML. This allows us to separate the algorithms (semantic analysis, execution) from the object structure (the AST nodes).

### Type-checking visitor

The [RoboMLTypeChecker](./RoboML/src/semantics/type-checker.ts) is responsible for semantic validation. Unlike syntactic validation (handled by the grammar), this visitor ensures type consistency:

- Arithmetic operations must use numbers.

- Conditions (if, loop) must use booleans.

- Variables must be assigned values matching their declaration type.

- Function calls must respect the signature (number and types of arguments).

### Interpreter

The [interpreter](./RoboML/src/semantics/interpreter.ts) executes RoboML code in real-time within the web simulation context. It maintains the program state (variables) and interacts with the Robot entity.

Key implementation details:
- Scope Stack: A stack of Map objects is used to manage variable scopes (local vs global).

- Robot Interaction: Movement nodes (Forward, Left, etc.) directly call methods on the Robot object.

- Sensors: ObstacleDistanceGetter uses "Raycasting" on the 2D scene to simulate a distance sensor.

- Return Exceptions: A ReturnException is thrown to interrupt the flow of execution when a return statement is encountered.

### Compiler

The [RoboMLCompiler](./RoboML/src/semantics/compiler.ts) visits the AST and constructs a string representing the equivalent C++ code. It handles:

- Code generation: Translating RoboML constructs (if, loop, move) into C++ syntax.

- Unit Conversion: Converting all distances into a standard unit (e.g., millimeters) for the hardware libraries.

- Boilerplate: Adding necessary headers (#include) and structure (setup, loop).