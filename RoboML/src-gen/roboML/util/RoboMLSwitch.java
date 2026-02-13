/**
 */
package roboML.util;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

import roboML.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see roboML.RoboMLPackage
 * @generated
 */
public class RoboMLSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static RoboMLPackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RoboMLSwitch() {
		if (modelPackage == null) {
			modelPackage = RoboMLPackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
		case RoboMLPackage.ROBO_ML_PROGRAM: {
			RoboMLProgram roboMLProgram = (RoboMLProgram) theEObject;
			T result = caseRoboMLProgram(roboMLProgram);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.ENTRY_FUNC: {
			EntryFunc entryFunc = (EntryFunc) theEObject;
			T result = caseEntryFunc(entryFunc);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.FUNC: {
			Func func = (Func) theEObject;
			T result = caseFunc(func);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.PARAMETER: {
			Parameter parameter = (Parameter) theEObject;
			T result = caseParameter(parameter);
			if (result == null)
				result = caseDeclaration(parameter);
			if (result == null)
				result = caseStatement(parameter);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.STATEMENT: {
			Statement statement = (Statement) theEObject;
			T result = caseStatement(statement);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.PRIMITIVE: {
			Primitive primitive = (Primitive) theEObject;
			T result = casePrimitive(primitive);
			if (result == null)
				result = caseStatement(primitive);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.RETURN: {
			Return return_ = (Return) theEObject;
			T result = caseReturn(return_);
			if (result == null)
				result = caseStatement(return_);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.CONTROL_STRUCT: {
			ControlStruct controlStruct = (ControlStruct) theEObject;
			T result = caseControlStruct(controlStruct);
			if (result == null)
				result = caseStatement(controlStruct);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.FUNC_CALL: {
			FuncCall funcCall = (FuncCall) theEObject;
			T result = caseFuncCall(funcCall);
			if (result == null)
				result = caseExpression(funcCall);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.VAR_DECL: {
			VarDecl varDecl = (VarDecl) theEObject;
			T result = caseVarDecl(varDecl);
			if (result == null)
				result = caseDeclaration(varDecl);
			if (result == null)
				result = caseStatement(varDecl);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.VAR_ASSIGN: {
			VarAssign varAssign = (VarAssign) theEObject;
			T result = caseVarAssign(varAssign);
			if (result == null)
				result = caseStatement(varAssign);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.IF: {
			If if_ = (If) theEObject;
			T result = caseIf(if_);
			if (result == null)
				result = caseControlStruct(if_);
			if (result == null)
				result = caseStatement(if_);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.LOOP: {
			Loop loop = (Loop) theEObject;
			T result = caseLoop(loop);
			if (result == null)
				result = caseControlStruct(loop);
			if (result == null)
				result = caseStatement(loop);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.TYPE: {
			Type type = (Type) theEObject;
			T result = caseType(type);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.DATATYPE: {
			Datatype datatype = (Datatype) theEObject;
			T result = caseDatatype(datatype);
			if (result == null)
				result = caseType(datatype);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.VOID_TYPE: {
			VoidType voidType = (VoidType) theEObject;
			T result = caseVoidType(voidType);
			if (result == null)
				result = caseType(voidType);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.NUMBER_TYPE: {
			NumberType numberType = (NumberType) theEObject;
			T result = caseNumberType(numberType);
			if (result == null)
				result = caseDatatype(numberType);
			if (result == null)
				result = caseType(numberType);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.BOOLEAN_TYPE: {
			BooleanType booleanType = (BooleanType) theEObject;
			T result = caseBooleanType(booleanType);
			if (result == null)
				result = caseDatatype(booleanType);
			if (result == null)
				result = caseType(booleanType);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.ROTATION: {
			Rotation rotation = (Rotation) theEObject;
			T result = caseRotation(rotation);
			if (result == null)
				result = casePrimitive(rotation);
			if (result == null)
				result = caseStatement(rotation);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.SPEED_SETTER: {
			SpeedSetter speedSetter = (SpeedSetter) theEObject;
			T result = caseSpeedSetter(speedSetter);
			if (result == null)
				result = casePrimitive(speedSetter);
			if (result == null)
				result = caseStatement(speedSetter);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.UNCLOCK: {
			Unclock unclock = (Unclock) theEObject;
			T result = caseUnclock(unclock);
			if (result == null)
				result = caseRotation(unclock);
			if (result == null)
				result = casePrimitive(unclock);
			if (result == null)
				result = caseStatement(unclock);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.CLOCK: {
			Clock clock = (Clock) theEObject;
			T result = caseClock(clock);
			if (result == null)
				result = caseRotation(clock);
			if (result == null)
				result = casePrimitive(clock);
			if (result == null)
				result = caseStatement(clock);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.MOVEMENT: {
			Movement movement = (Movement) theEObject;
			T result = caseMovement(movement);
			if (result == null)
				result = casePrimitive(movement);
			if (result == null)
				result = caseStatement(movement);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.RIGHT: {
			Right right = (Right) theEObject;
			T result = caseRight(right);
			if (result == null)
				result = caseMovement(right);
			if (result == null)
				result = casePrimitive(right);
			if (result == null)
				result = caseStatement(right);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.LEFT: {
			Left left = (Left) theEObject;
			T result = caseLeft(left);
			if (result == null)
				result = caseMovement(left);
			if (result == null)
				result = casePrimitive(left);
			if (result == null)
				result = caseStatement(left);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.FORWARD: {
			Forward forward = (Forward) theEObject;
			T result = caseForward(forward);
			if (result == null)
				result = caseMovement(forward);
			if (result == null)
				result = casePrimitive(forward);
			if (result == null)
				result = caseStatement(forward);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.BACKWARD: {
			Backward backward = (Backward) theEObject;
			T result = caseBackward(backward);
			if (result == null)
				result = caseMovement(backward);
			if (result == null)
				result = casePrimitive(backward);
			if (result == null)
				result = caseStatement(backward);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.EXPRESSION: {
			Expression expression = (Expression) theEObject;
			T result = caseExpression(expression);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.DISTANCE_UNIT: {
			DistanceUnit distanceUnit = (DistanceUnit) theEObject;
			T result = caseDistanceUnit(distanceUnit);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.CENTIMETERS: {
			Centimeters centimeters = (Centimeters) theEObject;
			T result = caseCentimeters(centimeters);
			if (result == null)
				result = caseDistanceUnit(centimeters);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.METERS: {
			Meters meters = (Meters) theEObject;
			T result = caseMeters(meters);
			if (result == null)
				result = caseDistanceUnit(meters);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.MILLIMETERS: {
			Millimeters millimeters = (Millimeters) theEObject;
			T result = caseMillimeters(millimeters);
			if (result == null)
				result = caseDistanceUnit(millimeters);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.VAR_CALL_EXPR: {
			VarCallExpr varCallExpr = (VarCallExpr) theEObject;
			T result = caseVarCallExpr(varCallExpr);
			if (result == null)
				result = caseExpression(varCallExpr);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.BOOLEAN_CONST: {
			BooleanConst booleanConst = (BooleanConst) theEObject;
			T result = caseBooleanConst(booleanConst);
			if (result == null)
				result = caseExpression(booleanConst);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.LOGIC_EXPR: {
			LogicExpr logicExpr = (LogicExpr) theEObject;
			T result = caseLogicExpr(logicExpr);
			if (result == null)
				result = caseBinaryExpr(logicExpr);
			if (result == null)
				result = caseExpression(logicExpr);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.COMPARISON_EXPR: {
			ComparisonExpr comparisonExpr = (ComparisonExpr) theEObject;
			T result = caseComparisonExpr(comparisonExpr);
			if (result == null)
				result = caseBinaryExpr(comparisonExpr);
			if (result == null)
				result = caseExpression(comparisonExpr);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.OR_OP: {
			OrOp orOp = (OrOp) theEObject;
			T result = caseOrOp(orOp);
			if (result == null)
				result = caseLogicExpr(orOp);
			if (result == null)
				result = caseBinaryExpr(orOp);
			if (result == null)
				result = caseExpression(orOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.AND_OP: {
			AndOp andOp = (AndOp) theEObject;
			T result = caseAndOp(andOp);
			if (result == null)
				result = caseLogicExpr(andOp);
			if (result == null)
				result = caseBinaryExpr(andOp);
			if (result == null)
				result = caseExpression(andOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.EQUAL_OP: {
			EqualOp equalOp = (EqualOp) theEObject;
			T result = caseEqualOp(equalOp);
			if (result == null)
				result = caseComparisonExpr(equalOp);
			if (result == null)
				result = caseBinaryExpr(equalOp);
			if (result == null)
				result = caseExpression(equalOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.DIFF_OP: {
			DiffOp diffOp = (DiffOp) theEObject;
			T result = caseDiffOp(diffOp);
			if (result == null)
				result = caseComparisonExpr(diffOp);
			if (result == null)
				result = caseBinaryExpr(diffOp);
			if (result == null)
				result = caseExpression(diffOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.SUP_OP: {
			SupOp supOp = (SupOp) theEObject;
			T result = caseSupOp(supOp);
			if (result == null)
				result = caseComparisonExpr(supOp);
			if (result == null)
				result = caseBinaryExpr(supOp);
			if (result == null)
				result = caseExpression(supOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.INF_OP: {
			InfOp infOp = (InfOp) theEObject;
			T result = caseInfOp(infOp);
			if (result == null)
				result = caseComparisonExpr(infOp);
			if (result == null)
				result = caseBinaryExpr(infOp);
			if (result == null)
				result = caseExpression(infOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.NUMBER_CONST: {
			NumberConst numberConst = (NumberConst) theEObject;
			T result = caseNumberConst(numberConst);
			if (result == null)
				result = caseExpression(numberConst);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.SENSOR_EXPR: {
			SensorExpr sensorExpr = (SensorExpr) theEObject;
			T result = caseSensorExpr(sensorExpr);
			if (result == null)
				result = caseExpression(sensorExpr);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER: {
			ObstacleDistanceGetter obstacleDistanceGetter = (ObstacleDistanceGetter) theEObject;
			T result = caseObstacleDistanceGetter(obstacleDistanceGetter);
			if (result == null)
				result = caseSensorExpr(obstacleDistanceGetter);
			if (result == null)
				result = caseExpression(obstacleDistanceGetter);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.TIME_GETTER: {
			TimeGetter timeGetter = (TimeGetter) theEObject;
			T result = caseTimeGetter(timeGetter);
			if (result == null)
				result = caseSensorExpr(timeGetter);
			if (result == null)
				result = caseExpression(timeGetter);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.ARITHMETIC_EXPR: {
			ArithmeticExpr arithmeticExpr = (ArithmeticExpr) theEObject;
			T result = caseArithmeticExpr(arithmeticExpr);
			if (result == null)
				result = caseBinaryExpr(arithmeticExpr);
			if (result == null)
				result = caseExpression(arithmeticExpr);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.PLUS_OP: {
			PlusOp plusOp = (PlusOp) theEObject;
			T result = casePlusOp(plusOp);
			if (result == null)
				result = caseArithmeticExpr(plusOp);
			if (result == null)
				result = caseBinaryExpr(plusOp);
			if (result == null)
				result = caseExpression(plusOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.MINUS_OP: {
			MinusOp minusOp = (MinusOp) theEObject;
			T result = caseMinusOp(minusOp);
			if (result == null)
				result = caseArithmeticExpr(minusOp);
			if (result == null)
				result = caseBinaryExpr(minusOp);
			if (result == null)
				result = caseExpression(minusOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.DIV_OP: {
			DivOp divOp = (DivOp) theEObject;
			T result = caseDivOp(divOp);
			if (result == null)
				result = caseArithmeticExpr(divOp);
			if (result == null)
				result = caseBinaryExpr(divOp);
			if (result == null)
				result = caseExpression(divOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.MULT_OP: {
			MultOp multOp = (MultOp) theEObject;
			T result = caseMultOp(multOp);
			if (result == null)
				result = caseArithmeticExpr(multOp);
			if (result == null)
				result = caseBinaryExpr(multOp);
			if (result == null)
				result = caseExpression(multOp);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.BINARY_EXPR: {
			BinaryExpr binaryExpr = (BinaryExpr) theEObject;
			T result = caseBinaryExpr(binaryExpr);
			if (result == null)
				result = caseExpression(binaryExpr);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.CALL_STMT: {
			CallStmt callStmt = (CallStmt) theEObject;
			T result = caseCallStmt(callStmt);
			if (result == null)
				result = caseStatement(callStmt);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		case RoboMLPackage.DECLARATION: {
			Declaration declaration = (Declaration) theEObject;
			T result = caseDeclaration(declaration);
			if (result == null)
				result = caseStatement(declaration);
			if (result == null)
				result = defaultCase(theEObject);
			return result;
		}
		default:
			return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Program</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Program</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRoboMLProgram(RoboMLProgram object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Entry Func</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Entry Func</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEntryFunc(EntryFunc object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Func</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Func</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFunc(Func object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Parameter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Parameter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseParameter(Parameter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Statement</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Statement</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseStatement(Statement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Primitive</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Primitive</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePrimitive(Primitive object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Return</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Return</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseReturn(Return object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Control Struct</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Control Struct</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseControlStruct(ControlStruct object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Func Call</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Func Call</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFuncCall(FuncCall object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Var Decl</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Var Decl</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVarDecl(VarDecl object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Var Assign</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Var Assign</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVarAssign(VarAssign object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>If</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>If</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseIf(If object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Loop</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Loop</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLoop(Loop object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Type</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Type</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseType(Type object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Datatype</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Datatype</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDatatype(Datatype object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Void Type</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Void Type</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVoidType(VoidType object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Number Type</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Number Type</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNumberType(NumberType object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Boolean Type</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Boolean Type</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBooleanType(BooleanType object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Rotation</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Rotation</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRotation(Rotation object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Speed Setter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Speed Setter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSpeedSetter(SpeedSetter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Unclock</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Unclock</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseUnclock(Unclock object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Clock</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Clock</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseClock(Clock object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Movement</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Movement</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMovement(Movement object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Right</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Right</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRight(Right object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Left</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Left</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLeft(Left object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Forward</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Forward</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseForward(Forward object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Backward</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Backward</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBackward(Backward object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Expression</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Expression</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseExpression(Expression object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Distance Unit</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Distance Unit</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDistanceUnit(DistanceUnit object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Centimeters</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Centimeters</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCentimeters(Centimeters object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Meters</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Meters</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMeters(Meters object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Millimeters</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Millimeters</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMillimeters(Millimeters object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Var Call Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Var Call Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVarCallExpr(VarCallExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Boolean Const</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Boolean Const</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBooleanConst(BooleanConst object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Logic Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Logic Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseLogicExpr(LogicExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Comparison Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Comparison Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseComparisonExpr(ComparisonExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Or Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Or Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseOrOp(OrOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>And Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>And Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseAndOp(AndOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Equal Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Equal Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEqualOp(EqualOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Diff Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Diff Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDiffOp(DiffOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sup Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sup Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSupOp(SupOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Inf Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Inf Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseInfOp(InfOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Number Const</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Number Const</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNumberConst(NumberConst object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Sensor Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Sensor Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSensorExpr(SensorExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Obstacle Distance Getter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Obstacle Distance Getter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseObstacleDistanceGetter(ObstacleDistanceGetter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Time Getter</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Time Getter</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseTimeGetter(TimeGetter object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Arithmetic Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Arithmetic Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseArithmeticExpr(ArithmeticExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Plus Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Plus Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T casePlusOp(PlusOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Minus Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Minus Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMinusOp(MinusOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Div Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Div Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDivOp(DivOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mult Op</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mult Op</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMultOp(MultOp object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Binary Expr</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Binary Expr</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseBinaryExpr(BinaryExpr object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Call Stmt</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Call Stmt</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCallStmt(CallStmt object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Declaration</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Declaration</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseDeclaration(Declaration object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //RoboMLSwitch
