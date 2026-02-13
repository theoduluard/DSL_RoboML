
interface RoboMLProgram {
	function: Func[]
	entryFunction: EntryFunc
}

interface Func {
	name: string
	parameter: Parameter[]
	statement: Statement[]
	^type: Type
}

interface Parameter extends Declaration {
}

interface Declaration extends Statement {
	name: string
	datatype: Datatype
}

interface Statement {
}

interface Datatype extends Type {
}

interface Type {
}

interface EntryFunc {
	statement: Statement[]
	voidtype: VoidType
}

interface VoidType extends Type {
}

interface Expression {
}

interface DistanceUnit {
}

interface NumberType extends Datatype {
}

interface BooleanType extends Datatype {
}

interface Return extends Statement {
	expression?: Expression
}

interface VarDecl extends Declaration {
	expression?: Expression
}

interface VarAssign extends Statement {
	expression: Expression
	varCallExpr: VarCallExpr
}

interface VarCallExpr extends Expression {
	declaration: @Declaration
}

interface If extends ControlStruct {
	thenBody: Statement[]
	elseBody: Statement[]
}

interface ControlStruct extends Statement {
	expression: Expression
}

interface Loop extends ControlStruct {
	body: Statement[]
}

interface SpeedSetter extends Primitive {
	distanceUnit: DistanceUnit
}

interface Primitive extends Statement {
	expression: Expression
}

interface Unclock extends Rotation {
}

interface Rotation extends Primitive {
}

interface Clock extends Rotation {
}

interface Right extends Movement {
}

interface Movement extends Primitive {
	distanceUnit: DistanceUnit
}

interface Left extends Movement {
}

interface Forward extends Movement {
}

interface Backward extends Movement {
}

interface CallStmt extends Statement {
	funcCall: FuncCall
}

interface FuncCall extends Expression {
	function: @Func
	params: Expression[]
}

interface OrOp extends LogicExpr {
}

interface LogicExpr extends BinaryExpr {
}

interface BinaryExpr extends Expression {
	leftExpr: Expression
	rightExpr: Expression
}

interface AndOp extends LogicExpr {
}

interface EqualOp extends ComparisonExpr {
}

interface ComparisonExpr extends BinaryExpr {
}

interface DiffOp extends ComparisonExpr {
}

interface SupOp extends ComparisonExpr {
}

interface InfOp extends ComparisonExpr {
}

interface PlusOp extends ArithmeticExpr {
}

interface ArithmeticExpr extends BinaryExpr {
}

interface MinusOp extends ArithmeticExpr {
}

interface MultOp extends ArithmeticExpr {
}

interface DivOp extends ArithmeticExpr {
}

interface ObstacleDistanceGetter extends SensorExpr {
	distanceUnit: DistanceUnit
}

interface SensorExpr extends Expression {
}

interface TimeGetter extends SensorExpr {
}

interface NumberConst extends Expression {
	value: number
}

interface BooleanConst extends Expression {
	value: boolean
}

interface Centimeters extends DistanceUnit {
}

interface Meters extends DistanceUnit {
}

interface Millimeters extends DistanceUnit {
}

