grammar RoboML
import 'Terminals'
import 'roboML-types'

entry RoboML returns RoboML:
    (function+=Function  (function+=Function )* )? entryFunction=EntryFunction  (function+=Function  (function+=Function )* )?  
;

Statement returns Statement:
    Return | VarDecl | VarAssign | If | Loop | SpeedSetter | Unclock | Clock | Right | Left | Forward | Backward | CallStmt 
;

Type returns Type:
    VoidType | NumberType | BooleanType 
;

Datatype returns Datatype:
    NumberType | BooleanType 
;

Expression returns Expression:
    OrExpression 
;

DistanceUnit returns DistanceUnit:
    Centimeters | Meters | Millimeters 
;

Function returns Function:
    'let' ^type=Type  name=EString  '(' (parameter+=Parameter  ("," parameter+=Parameter  )* )? ')' '{' (statement+=Statement  (statement+=Statement )* )? '}'  
;

EntryFunction returns EntryFunction:
    'let' voidtype=VoidType  'entry' '(' ')' '{' (statement+=Statement  (statement+=Statement )* )? '}'  
;

EString returns string:
    STRING | ID 
;

Parameter returns Parameter:
    datatype=Datatype  name=EString   
;

NumberType returns NumberType:
    {NumberType} 'number'  
;

BooleanType returns BooleanType:
    {BooleanType} 'boolean'  
;

Return returns Return:
    'Return' expression=Expression   
;

VarDecl returns VarDecl:
    'var' datatype=Datatype  name=EString  ('=' expression=Expression  )?  
;

VarAssign returns VarAssign:
    varCallExpr=VarCallExpr  '=' expression=Expression   
;

If returns If:
    'If' expression=Expression  '{' thenBody+=Statement  (thenBody+=Statement )* '}' ('Else' '{' elseBody+=Statement  (elseBody+=Statement )* '}' )?  
;

Loop returns Loop:
    'Loop' expression=Expression  '{' (body+=Statement  (body+=Statement )* )? '}'  
;

SpeedSetter returns SpeedSetter:
    'setSpeed' '(' expression=Expression  'in' distanceUnit=DistanceUnit  ')'  
;

Unclock returns Unclock:
    'Unclock' expression=Expression   
;

Clock returns Clock:
    'Clock' expression=Expression   
;

Right returns Right:
    'Right' expression=Expression  'in' distanceUnit=DistanceUnit   
;

Left returns Left:
    'Left' expression=Expression  'in' distanceUnit=DistanceUnit   
;

Forward returns Forward:
    'Forward' expression=Expression  'in' distanceUnit=DistanceUnit   
;

Backward returns Backward:
    'Backward' expression=Expression  'in' distanceUnit=DistanceUnit   
;

CallStmt returns CallStmt:
    funcCall=FuncCall  
;

FuncCall returns FuncCall:
    function=[Function:EString ] '(' (params+=Expression  ("," params+=Expression  )* )? ')'  
;

VarCallExpr returns VarCallExpr:
    varDecl=[VarDecl:EString ] 
;

OrExpression returns Expression:
    AndExpression ({OrOp.leftExpr=current} 'or' rightExpr=AndExpression  )*  
;

AndExpression returns Expression:
    EqualityExpression ({AndOp.leftExpr=current} 'and' rightExpr=EqualityExpression  )*  
;

EqualityExpression returns Expression:
    ComparisonExpression (({EqualOp.leftExpr=current} '==' rightExpr=ComparisonExpression  ) | ({DiffOp.leftExpr=current} '!=' rightExpr=ComparisonExpression  ) )* 
;

ComparisonExpression returns Expression:
    AdditiveExpression (({SupOp.leftExpr=current} '>' rightExpr=AdditiveExpression  ) | ({InfOp.leftExpr=current} '<' rightExpr=AdditiveExpression  ) )* 
;

AdditiveExpression returns Expression:
    MultiplicativeExpression (({PlusOp.leftExpr=current} '+' rightExpr=MultiplicativeExpression  ) | ({MinusOp.leftExpr=current} '-' rightExpr=MultiplicativeExpression  ) )* 
;

MultiplicativeExpression returns Expression:
    AtomicExpression (({MultOp.leftExpr=current} '*' rightExpr=AtomicExpression  ) | ({DivOp.leftExpr=current} '/' rightExpr=AtomicExpression  ) )* 
;

AtomicExpression returns Expression:
    '(' Expression ')'  | NumberConst | BooleanConst | FuncCall | VarCallExpr | ObstacleDistanceGetter | TimeGetter 
;

ObstacleDistanceGetter returns ObstacleDistanceGetter:
    'getDistance' '(' ')' 'in' distanceUnit=DistanceUnit   
;

TimeGetter returns TimeGetter:
    {TimeGetter} 'getTimestamp' '(' ')'  
;

BooleanConst returns BooleanConst:
    value?=EBoolean  
;

NumberConst returns NumberConst:
    value=EInt  
;

EBoolean returns boolean:
    'true' | 'false' 
;

EInt returns number:
    '-'? INT  
;

Centimeters returns Centimeters:
    {Centimeters} 'cm'  
;

Meters returns Meters:
    {Meters} 'm'  
;

Millimeters returns Millimeters:
    {Millimeters} 'mm'  
;

VoidType returns VoidType:
    {VoidType} 'void'  
;

