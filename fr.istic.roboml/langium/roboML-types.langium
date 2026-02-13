
interface RoboML {
	function: Function[]
	entryFunction: EntryFunction
}

interface Function {
	name: string
	parameter: Parameter[]
	statement: Statement[]
	^type: Type
}

interface Parameter {
	name: string
	datatype: Datatype
}

interface Datatype extends Type {
}

interface Type {
}

interface Statement {
}

interface EntryFunction {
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
	expression: Expression
}

interface VarDecl extends Statement {
	name: string
	datatype: Datatype
	expression?: Expression
}

interface VarAssign extends Statement {
	expression: Expression
	varCallExpr: VarCallExpr
}

interface VarCallExpr extends Expression {
	varDecl: @VarDecl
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
	function: @Function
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

interface BooleanConst extends Expression {
	value: boolean
}

interface NumberConst extends Expression {
	value: number
}

interface Centimeters extends DistanceUnit {
}

interface Meters extends DistanceUnit {
}

interface Millimeters extends DistanceUnit {
}

