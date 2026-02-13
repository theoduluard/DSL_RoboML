/**
 */
package roboML.impl;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

import roboML.*;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class RoboMLFactoryImpl extends EFactoryImpl implements RoboMLFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static RoboMLFactory init() {
		try {
			RoboMLFactory theRoboMLFactory = (RoboMLFactory) EPackage.Registry.INSTANCE
					.getEFactory(RoboMLPackage.eNS_URI);
			if (theRoboMLFactory != null) {
				return theRoboMLFactory;
			}
		} catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new RoboMLFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RoboMLFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
		case RoboMLPackage.ROBO_ML:
			return createRoboML();
		case RoboMLPackage.ENTRY_FUNCTION:
			return createEntryFunction();
		case RoboMLPackage.FUNCTION:
			return createFunction();
		case RoboMLPackage.PARAMETER:
			return createParameter();
		case RoboMLPackage.RETURN:
			return createReturn();
		case RoboMLPackage.FUNC_CALL:
			return createFuncCall();
		case RoboMLPackage.VAR_DECL:
			return createVarDecl();
		case RoboMLPackage.VAR_ASSIGN:
			return createVarAssign();
		case RoboMLPackage.IF:
			return createIf();
		case RoboMLPackage.LOOP:
			return createLoop();
		case RoboMLPackage.VOID_TYPE:
			return createVoidType();
		case RoboMLPackage.NUMBER_TYPE:
			return createNumberType();
		case RoboMLPackage.BOOLEAN_TYPE:
			return createBooleanType();
		case RoboMLPackage.SPEED_SETTER:
			return createSpeedSetter();
		case RoboMLPackage.UNCLOCK:
			return createUnclock();
		case RoboMLPackage.CLOCK:
			return createClock();
		case RoboMLPackage.RIGHT:
			return createRight();
		case RoboMLPackage.LEFT:
			return createLeft();
		case RoboMLPackage.FORWARD:
			return createForward();
		case RoboMLPackage.BACKWARD:
			return createBackward();
		case RoboMLPackage.CENTIMETERS:
			return createCentimeters();
		case RoboMLPackage.METERS:
			return createMeters();
		case RoboMLPackage.MILLIMETERS:
			return createMillimeters();
		case RoboMLPackage.VAR_CALL_EXPR:
			return createVarCallExpr();
		case RoboMLPackage.BOOLEAN_CONST:
			return createBooleanConst();
		case RoboMLPackage.OR_OP:
			return createOrOp();
		case RoboMLPackage.AND_OP:
			return createAndOp();
		case RoboMLPackage.EQUAL_OP:
			return createEqualOp();
		case RoboMLPackage.DIFF_OP:
			return createDiffOp();
		case RoboMLPackage.SUP_OP:
			return createSupOp();
		case RoboMLPackage.INF_OP:
			return createInfOp();
		case RoboMLPackage.NUMBER_CONST:
			return createNumberConst();
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER:
			return createObstacleDistanceGetter();
		case RoboMLPackage.TIME_GETTER:
			return createTimeGetter();
		case RoboMLPackage.PLUS_OP:
			return createPlusOp();
		case RoboMLPackage.MINUS_OP:
			return createMinusOp();
		case RoboMLPackage.DIV_OP:
			return createDivOp();
		case RoboMLPackage.MULT_OP:
			return createMultOp();
		case RoboMLPackage.CALL_STMT:
			return createCallStmt();
		default:
			throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RoboML createRoboML() {
		RoboMLImpl roboML = new RoboMLImpl();
		return roboML;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EntryFunction createEntryFunction() {
		EntryFunctionImpl entryFunction = new EntryFunctionImpl();
		return entryFunction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Function createFunction() {
		FunctionImpl function = new FunctionImpl();
		return function;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Parameter createParameter() {
		ParameterImpl parameter = new ParameterImpl();
		return parameter;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Return createReturn() {
		ReturnImpl return_ = new ReturnImpl();
		return return_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FuncCall createFuncCall() {
		FuncCallImpl funcCall = new FuncCallImpl();
		return funcCall;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VarDecl createVarDecl() {
		VarDeclImpl varDecl = new VarDeclImpl();
		return varDecl;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VarAssign createVarAssign() {
		VarAssignImpl varAssign = new VarAssignImpl();
		return varAssign;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public If createIf() {
		IfImpl if_ = new IfImpl();
		return if_;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Loop createLoop() {
		LoopImpl loop = new LoopImpl();
		return loop;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VoidType createVoidType() {
		VoidTypeImpl voidType = new VoidTypeImpl();
		return voidType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NumberType createNumberType() {
		NumberTypeImpl numberType = new NumberTypeImpl();
		return numberType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BooleanType createBooleanType() {
		BooleanTypeImpl booleanType = new BooleanTypeImpl();
		return booleanType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SpeedSetter createSpeedSetter() {
		SpeedSetterImpl speedSetter = new SpeedSetterImpl();
		return speedSetter;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Unclock createUnclock() {
		UnclockImpl unclock = new UnclockImpl();
		return unclock;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Clock createClock() {
		ClockImpl clock = new ClockImpl();
		return clock;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Right createRight() {
		RightImpl right = new RightImpl();
		return right;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Left createLeft() {
		LeftImpl left = new LeftImpl();
		return left;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Forward createForward() {
		ForwardImpl forward = new ForwardImpl();
		return forward;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Backward createBackward() {
		BackwardImpl backward = new BackwardImpl();
		return backward;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Centimeters createCentimeters() {
		CentimetersImpl centimeters = new CentimetersImpl();
		return centimeters;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Meters createMeters() {
		MetersImpl meters = new MetersImpl();
		return meters;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Millimeters createMillimeters() {
		MillimetersImpl millimeters = new MillimetersImpl();
		return millimeters;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VarCallExpr createVarCallExpr() {
		VarCallExprImpl varCallExpr = new VarCallExprImpl();
		return varCallExpr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public BooleanConst createBooleanConst() {
		BooleanConstImpl booleanConst = new BooleanConstImpl();
		return booleanConst;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public OrOp createOrOp() {
		OrOpImpl orOp = new OrOpImpl();
		return orOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public AndOp createAndOp() {
		AndOpImpl andOp = new AndOpImpl();
		return andOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EqualOp createEqualOp() {
		EqualOpImpl equalOp = new EqualOpImpl();
		return equalOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DiffOp createDiffOp() {
		DiffOpImpl diffOp = new DiffOpImpl();
		return diffOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SupOp createSupOp() {
		SupOpImpl supOp = new SupOpImpl();
		return supOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public InfOp createInfOp() {
		InfOpImpl infOp = new InfOpImpl();
		return infOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NumberConst createNumberConst() {
		NumberConstImpl numberConst = new NumberConstImpl();
		return numberConst;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ObstacleDistanceGetter createObstacleDistanceGetter() {
		ObstacleDistanceGetterImpl obstacleDistanceGetter = new ObstacleDistanceGetterImpl();
		return obstacleDistanceGetter;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TimeGetter createTimeGetter() {
		TimeGetterImpl timeGetter = new TimeGetterImpl();
		return timeGetter;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PlusOp createPlusOp() {
		PlusOpImpl plusOp = new PlusOpImpl();
		return plusOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MinusOp createMinusOp() {
		MinusOpImpl minusOp = new MinusOpImpl();
		return minusOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DivOp createDivOp() {
		DivOpImpl divOp = new DivOpImpl();
		return divOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MultOp createMultOp() {
		MultOpImpl multOp = new MultOpImpl();
		return multOp;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public CallStmt createCallStmt() {
		CallStmtImpl callStmt = new CallStmtImpl();
		return callStmt;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RoboMLPackage getRoboMLPackage() {
		return (RoboMLPackage) getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static RoboMLPackage getPackage() {
		return RoboMLPackage.eINSTANCE;
	}

} //RoboMLFactoryImpl
