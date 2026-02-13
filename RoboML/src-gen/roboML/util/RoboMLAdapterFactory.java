/**
 */
package roboML.util;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

import roboML.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see roboML.RoboMLPackage
 * @generated
 */
public class RoboMLAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static RoboMLPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RoboMLAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = RoboMLPackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject) object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RoboMLSwitch<Adapter> modelSwitch = new RoboMLSwitch<Adapter>() {
		@Override
		public Adapter caseRoboMLProgram(RoboMLProgram object) {
			return createRoboMLProgramAdapter();
		}

		@Override
		public Adapter caseEntryFunc(EntryFunc object) {
			return createEntryFuncAdapter();
		}

		@Override
		public Adapter caseFunc(Func object) {
			return createFuncAdapter();
		}

		@Override
		public Adapter caseParameter(Parameter object) {
			return createParameterAdapter();
		}

		@Override
		public Adapter caseStatement(Statement object) {
			return createStatementAdapter();
		}

		@Override
		public Adapter casePrimitive(Primitive object) {
			return createPrimitiveAdapter();
		}

		@Override
		public Adapter caseReturn(Return object) {
			return createReturnAdapter();
		}

		@Override
		public Adapter caseControlStruct(ControlStruct object) {
			return createControlStructAdapter();
		}

		@Override
		public Adapter caseFuncCall(FuncCall object) {
			return createFuncCallAdapter();
		}

		@Override
		public Adapter caseVarDecl(VarDecl object) {
			return createVarDeclAdapter();
		}

		@Override
		public Adapter caseVarAssign(VarAssign object) {
			return createVarAssignAdapter();
		}

		@Override
		public Adapter caseIf(If object) {
			return createIfAdapter();
		}

		@Override
		public Adapter caseLoop(Loop object) {
			return createLoopAdapter();
		}

		@Override
		public Adapter caseType(Type object) {
			return createTypeAdapter();
		}

		@Override
		public Adapter caseDatatype(Datatype object) {
			return createDatatypeAdapter();
		}

		@Override
		public Adapter caseVoidType(VoidType object) {
			return createVoidTypeAdapter();
		}

		@Override
		public Adapter caseNumberType(NumberType object) {
			return createNumberTypeAdapter();
		}

		@Override
		public Adapter caseBooleanType(BooleanType object) {
			return createBooleanTypeAdapter();
		}

		@Override
		public Adapter caseRotation(Rotation object) {
			return createRotationAdapter();
		}

		@Override
		public Adapter caseSpeedSetter(SpeedSetter object) {
			return createSpeedSetterAdapter();
		}

		@Override
		public Adapter caseUnclock(Unclock object) {
			return createUnclockAdapter();
		}

		@Override
		public Adapter caseClock(Clock object) {
			return createClockAdapter();
		}

		@Override
		public Adapter caseMovement(Movement object) {
			return createMovementAdapter();
		}

		@Override
		public Adapter caseRight(Right object) {
			return createRightAdapter();
		}

		@Override
		public Adapter caseLeft(Left object) {
			return createLeftAdapter();
		}

		@Override
		public Adapter caseForward(Forward object) {
			return createForwardAdapter();
		}

		@Override
		public Adapter caseBackward(Backward object) {
			return createBackwardAdapter();
		}

		@Override
		public Adapter caseExpression(Expression object) {
			return createExpressionAdapter();
		}

		@Override
		public Adapter caseDistanceUnit(DistanceUnit object) {
			return createDistanceUnitAdapter();
		}

		@Override
		public Adapter caseCentimeters(Centimeters object) {
			return createCentimetersAdapter();
		}

		@Override
		public Adapter caseMeters(Meters object) {
			return createMetersAdapter();
		}

		@Override
		public Adapter caseMillimeters(Millimeters object) {
			return createMillimetersAdapter();
		}

		@Override
		public Adapter caseVarCallExpr(VarCallExpr object) {
			return createVarCallExprAdapter();
		}

		@Override
		public Adapter caseBooleanConst(BooleanConst object) {
			return createBooleanConstAdapter();
		}

		@Override
		public Adapter caseLogicExpr(LogicExpr object) {
			return createLogicExprAdapter();
		}

		@Override
		public Adapter caseComparisonExpr(ComparisonExpr object) {
			return createComparisonExprAdapter();
		}

		@Override
		public Adapter caseOrOp(OrOp object) {
			return createOrOpAdapter();
		}

		@Override
		public Adapter caseAndOp(AndOp object) {
			return createAndOpAdapter();
		}

		@Override
		public Adapter caseEqualOp(EqualOp object) {
			return createEqualOpAdapter();
		}

		@Override
		public Adapter caseDiffOp(DiffOp object) {
			return createDiffOpAdapter();
		}

		@Override
		public Adapter caseSupOp(SupOp object) {
			return createSupOpAdapter();
		}

		@Override
		public Adapter caseInfOp(InfOp object) {
			return createInfOpAdapter();
		}

		@Override
		public Adapter caseNumberConst(NumberConst object) {
			return createNumberConstAdapter();
		}

		@Override
		public Adapter caseSensorExpr(SensorExpr object) {
			return createSensorExprAdapter();
		}

		@Override
		public Adapter caseObstacleDistanceGetter(ObstacleDistanceGetter object) {
			return createObstacleDistanceGetterAdapter();
		}

		@Override
		public Adapter caseTimeGetter(TimeGetter object) {
			return createTimeGetterAdapter();
		}

		@Override
		public Adapter caseArithmeticExpr(ArithmeticExpr object) {
			return createArithmeticExprAdapter();
		}

		@Override
		public Adapter casePlusOp(PlusOp object) {
			return createPlusOpAdapter();
		}

		@Override
		public Adapter caseMinusOp(MinusOp object) {
			return createMinusOpAdapter();
		}

		@Override
		public Adapter caseDivOp(DivOp object) {
			return createDivOpAdapter();
		}

		@Override
		public Adapter caseMultOp(MultOp object) {
			return createMultOpAdapter();
		}

		@Override
		public Adapter caseBinaryExpr(BinaryExpr object) {
			return createBinaryExprAdapter();
		}

		@Override
		public Adapter caseCallStmt(CallStmt object) {
			return createCallStmtAdapter();
		}

		@Override
		public Adapter caseDeclaration(Declaration object) {
			return createDeclarationAdapter();
		}

		@Override
		public Adapter defaultCase(EObject object) {
			return createEObjectAdapter();
		}
	};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject) target);
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.RoboMLProgram <em>Program</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.RoboMLProgram
	 * @generated
	 */
	public Adapter createRoboMLProgramAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.EntryFunc <em>Entry Func</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.EntryFunc
	 * @generated
	 */
	public Adapter createEntryFuncAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Func <em>Func</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Func
	 * @generated
	 */
	public Adapter createFuncAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Parameter <em>Parameter</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Parameter
	 * @generated
	 */
	public Adapter createParameterAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Statement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Statement
	 * @generated
	 */
	public Adapter createStatementAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Primitive <em>Primitive</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Primitive
	 * @generated
	 */
	public Adapter createPrimitiveAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Return <em>Return</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Return
	 * @generated
	 */
	public Adapter createReturnAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.ControlStruct <em>Control Struct</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.ControlStruct
	 * @generated
	 */
	public Adapter createControlStructAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.FuncCall <em>Func Call</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.FuncCall
	 * @generated
	 */
	public Adapter createFuncCallAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.VarDecl <em>Var Decl</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.VarDecl
	 * @generated
	 */
	public Adapter createVarDeclAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.VarAssign <em>Var Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.VarAssign
	 * @generated
	 */
	public Adapter createVarAssignAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.If <em>If</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.If
	 * @generated
	 */
	public Adapter createIfAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Loop <em>Loop</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Loop
	 * @generated
	 */
	public Adapter createLoopAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Type <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Type
	 * @generated
	 */
	public Adapter createTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Datatype <em>Datatype</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Datatype
	 * @generated
	 */
	public Adapter createDatatypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.VoidType <em>Void Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.VoidType
	 * @generated
	 */
	public Adapter createVoidTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.NumberType <em>Number Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.NumberType
	 * @generated
	 */
	public Adapter createNumberTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.BooleanType <em>Boolean Type</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.BooleanType
	 * @generated
	 */
	public Adapter createBooleanTypeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Rotation <em>Rotation</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Rotation
	 * @generated
	 */
	public Adapter createRotationAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.SpeedSetter <em>Speed Setter</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.SpeedSetter
	 * @generated
	 */
	public Adapter createSpeedSetterAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Unclock <em>Unclock</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Unclock
	 * @generated
	 */
	public Adapter createUnclockAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Clock <em>Clock</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Clock
	 * @generated
	 */
	public Adapter createClockAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Movement <em>Movement</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Movement
	 * @generated
	 */
	public Adapter createMovementAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Right <em>Right</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Right
	 * @generated
	 */
	public Adapter createRightAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Left <em>Left</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Left
	 * @generated
	 */
	public Adapter createLeftAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Forward <em>Forward</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Forward
	 * @generated
	 */
	public Adapter createForwardAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Backward <em>Backward</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Backward
	 * @generated
	 */
	public Adapter createBackwardAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Expression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Expression
	 * @generated
	 */
	public Adapter createExpressionAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.DistanceUnit <em>Distance Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.DistanceUnit
	 * @generated
	 */
	public Adapter createDistanceUnitAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Centimeters <em>Centimeters</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Centimeters
	 * @generated
	 */
	public Adapter createCentimetersAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Meters <em>Meters</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Meters
	 * @generated
	 */
	public Adapter createMetersAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Millimeters <em>Millimeters</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Millimeters
	 * @generated
	 */
	public Adapter createMillimetersAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.VarCallExpr <em>Var Call Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.VarCallExpr
	 * @generated
	 */
	public Adapter createVarCallExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.BooleanConst <em>Boolean Const</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.BooleanConst
	 * @generated
	 */
	public Adapter createBooleanConstAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.LogicExpr <em>Logic Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.LogicExpr
	 * @generated
	 */
	public Adapter createLogicExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.ComparisonExpr <em>Comparison Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.ComparisonExpr
	 * @generated
	 */
	public Adapter createComparisonExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.OrOp <em>Or Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.OrOp
	 * @generated
	 */
	public Adapter createOrOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.AndOp <em>And Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.AndOp
	 * @generated
	 */
	public Adapter createAndOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.EqualOp <em>Equal Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.EqualOp
	 * @generated
	 */
	public Adapter createEqualOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.DiffOp <em>Diff Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.DiffOp
	 * @generated
	 */
	public Adapter createDiffOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.SupOp <em>Sup Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.SupOp
	 * @generated
	 */
	public Adapter createSupOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.InfOp <em>Inf Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.InfOp
	 * @generated
	 */
	public Adapter createInfOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.NumberConst <em>Number Const</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.NumberConst
	 * @generated
	 */
	public Adapter createNumberConstAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.SensorExpr <em>Sensor Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.SensorExpr
	 * @generated
	 */
	public Adapter createSensorExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.ObstacleDistanceGetter <em>Obstacle Distance Getter</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.ObstacleDistanceGetter
	 * @generated
	 */
	public Adapter createObstacleDistanceGetterAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.TimeGetter <em>Time Getter</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.TimeGetter
	 * @generated
	 */
	public Adapter createTimeGetterAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.ArithmeticExpr <em>Arithmetic Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.ArithmeticExpr
	 * @generated
	 */
	public Adapter createArithmeticExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.PlusOp <em>Plus Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.PlusOp
	 * @generated
	 */
	public Adapter createPlusOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.MinusOp <em>Minus Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.MinusOp
	 * @generated
	 */
	public Adapter createMinusOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.DivOp <em>Div Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.DivOp
	 * @generated
	 */
	public Adapter createDivOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.MultOp <em>Mult Op</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.MultOp
	 * @generated
	 */
	public Adapter createMultOpAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.BinaryExpr <em>Binary Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.BinaryExpr
	 * @generated
	 */
	public Adapter createBinaryExprAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.CallStmt <em>Call Stmt</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.CallStmt
	 * @generated
	 */
	public Adapter createCallStmtAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link roboML.Declaration <em>Declaration</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see roboML.Declaration
	 * @generated
	 */
	public Adapter createDeclarationAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //RoboMLAdapterFactory
