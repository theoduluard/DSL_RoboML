/**
 */
package roboML;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see roboML.RoboMLFactory
 * @model kind="package"
 * @generated
 */
public interface RoboMLPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "roboML";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://www.example.org/roboML";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "roboML";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	RoboMLPackage eINSTANCE = roboML.impl.RoboMLPackageImpl.init();

	/**
	 * The meta object id for the '{@link roboML.impl.RoboMLProgramImpl <em>Program</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.RoboMLProgramImpl
	 * @see roboML.impl.RoboMLPackageImpl#getRoboMLProgram()
	 * @generated
	 */
	int ROBO_ML_PROGRAM = 0;

	/**
	 * The feature id for the '<em><b>Function</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROBO_ML_PROGRAM__FUNCTION = 0;

	/**
	 * The feature id for the '<em><b>Entry Function</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROBO_ML_PROGRAM__ENTRY_FUNCTION = 1;

	/**
	 * The number of structural features of the '<em>Program</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROBO_ML_PROGRAM_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Program</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROBO_ML_PROGRAM_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.EntryFuncImpl <em>Entry Func</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.EntryFuncImpl
	 * @see roboML.impl.RoboMLPackageImpl#getEntryFunc()
	 * @generated
	 */
	int ENTRY_FUNC = 1;

	/**
	 * The feature id for the '<em><b>Statement</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_FUNC__STATEMENT = 0;

	/**
	 * The feature id for the '<em><b>Voidtype</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_FUNC__VOIDTYPE = 1;

	/**
	 * The number of structural features of the '<em>Entry Func</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_FUNC_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Entry Func</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ENTRY_FUNC_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.FuncImpl <em>Func</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.FuncImpl
	 * @see roboML.impl.RoboMLPackageImpl#getFunc()
	 * @generated
	 */
	int FUNC = 2;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC__NAME = 0;

	/**
	 * The feature id for the '<em><b>Parameter</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC__PARAMETER = 1;

	/**
	 * The feature id for the '<em><b>Statement</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC__STATEMENT = 2;

	/**
	 * The feature id for the '<em><b>Type</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC__TYPE = 3;

	/**
	 * The number of structural features of the '<em>Func</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Func</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.StatementImpl <em>Statement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.StatementImpl
	 * @see roboML.impl.RoboMLPackageImpl#getStatement()
	 * @generated
	 */
	int STATEMENT = 4;

	/**
	 * The number of structural features of the '<em>Statement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Statement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATEMENT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.DeclarationImpl <em>Declaration</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.DeclarationImpl
	 * @see roboML.impl.RoboMLPackageImpl#getDeclaration()
	 * @generated
	 */
	int DECLARATION = 53;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DECLARATION__NAME = STATEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Datatype</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DECLARATION__DATATYPE = STATEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Declaration</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DECLARATION_FEATURE_COUNT = STATEMENT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Declaration</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DECLARATION_OPERATION_COUNT = STATEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ParameterImpl <em>Parameter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ParameterImpl
	 * @see roboML.impl.RoboMLPackageImpl#getParameter()
	 * @generated
	 */
	int PARAMETER = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER__NAME = DECLARATION__NAME;

	/**
	 * The feature id for the '<em><b>Datatype</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER__DATATYPE = DECLARATION__DATATYPE;

	/**
	 * The number of structural features of the '<em>Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER_FEATURE_COUNT = DECLARATION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Parameter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PARAMETER_OPERATION_COUNT = DECLARATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.PrimitiveImpl <em>Primitive</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.PrimitiveImpl
	 * @see roboML.impl.RoboMLPackageImpl#getPrimitive()
	 * @generated
	 */
	int PRIMITIVE = 5;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRIMITIVE__EXPRESSION = STATEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Primitive</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRIMITIVE_FEATURE_COUNT = STATEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Primitive</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PRIMITIVE_OPERATION_COUNT = STATEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ReturnImpl <em>Return</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ReturnImpl
	 * @see roboML.impl.RoboMLPackageImpl#getReturn()
	 * @generated
	 */
	int RETURN = 6;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN__EXPRESSION = STATEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Return</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN_FEATURE_COUNT = STATEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Return</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RETURN_OPERATION_COUNT = STATEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ControlStructImpl <em>Control Struct</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ControlStructImpl
	 * @see roboML.impl.RoboMLPackageImpl#getControlStruct()
	 * @generated
	 */
	int CONTROL_STRUCT = 7;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTROL_STRUCT__EXPRESSION = STATEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Control Struct</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTROL_STRUCT_FEATURE_COUNT = STATEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Control Struct</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CONTROL_STRUCT_OPERATION_COUNT = STATEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ExpressionImpl <em>Expression</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ExpressionImpl
	 * @see roboML.impl.RoboMLPackageImpl#getExpression()
	 * @generated
	 */
	int EXPRESSION = 27;

	/**
	 * The number of structural features of the '<em>Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Expression</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EXPRESSION_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.FuncCallImpl <em>Func Call</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.FuncCallImpl
	 * @see roboML.impl.RoboMLPackageImpl#getFuncCall()
	 * @generated
	 */
	int FUNC_CALL = 8;

	/**
	 * The feature id for the '<em><b>Function</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC_CALL__FUNCTION = EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Params</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC_CALL__PARAMS = EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Func Call</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC_CALL_FEATURE_COUNT = EXPRESSION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Func Call</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FUNC_CALL_OPERATION_COUNT = EXPRESSION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.VarDeclImpl <em>Var Decl</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.VarDeclImpl
	 * @see roboML.impl.RoboMLPackageImpl#getVarDecl()
	 * @generated
	 */
	int VAR_DECL = 9;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_DECL__NAME = DECLARATION__NAME;

	/**
	 * The feature id for the '<em><b>Datatype</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_DECL__DATATYPE = DECLARATION__DATATYPE;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_DECL__EXPRESSION = DECLARATION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Var Decl</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_DECL_FEATURE_COUNT = DECLARATION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Var Decl</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_DECL_OPERATION_COUNT = DECLARATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.VarAssignImpl <em>Var Assign</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.VarAssignImpl
	 * @see roboML.impl.RoboMLPackageImpl#getVarAssign()
	 * @generated
	 */
	int VAR_ASSIGN = 10;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_ASSIGN__EXPRESSION = STATEMENT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Var Call Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_ASSIGN__VAR_CALL_EXPR = STATEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Var Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_ASSIGN_FEATURE_COUNT = STATEMENT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Var Assign</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_ASSIGN_OPERATION_COUNT = STATEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.IfImpl <em>If</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.IfImpl
	 * @see roboML.impl.RoboMLPackageImpl#getIf()
	 * @generated
	 */
	int IF = 11;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__EXPRESSION = CONTROL_STRUCT__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Then Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__THEN_BODY = CONTROL_STRUCT_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Else Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF__ELSE_BODY = CONTROL_STRUCT_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>If</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_FEATURE_COUNT = CONTROL_STRUCT_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>If</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int IF_OPERATION_COUNT = CONTROL_STRUCT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.LoopImpl <em>Loop</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.LoopImpl
	 * @see roboML.impl.RoboMLPackageImpl#getLoop()
	 * @generated
	 */
	int LOOP = 12;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOOP__EXPRESSION = CONTROL_STRUCT__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Body</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOOP__BODY = CONTROL_STRUCT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Loop</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOOP_FEATURE_COUNT = CONTROL_STRUCT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Loop</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOOP_OPERATION_COUNT = CONTROL_STRUCT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.TypeImpl <em>Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.TypeImpl
	 * @see roboML.impl.RoboMLPackageImpl#getType()
	 * @generated
	 */
	int TYPE = 13;

	/**
	 * The number of structural features of the '<em>Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TYPE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.DatatypeImpl <em>Datatype</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.DatatypeImpl
	 * @see roboML.impl.RoboMLPackageImpl#getDatatype()
	 * @generated
	 */
	int DATATYPE = 14;

	/**
	 * The number of structural features of the '<em>Datatype</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATATYPE_FEATURE_COUNT = TYPE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Datatype</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DATATYPE_OPERATION_COUNT = TYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.VoidTypeImpl <em>Void Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.VoidTypeImpl
	 * @see roboML.impl.RoboMLPackageImpl#getVoidType()
	 * @generated
	 */
	int VOID_TYPE = 15;

	/**
	 * The number of structural features of the '<em>Void Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOID_TYPE_FEATURE_COUNT = TYPE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Void Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VOID_TYPE_OPERATION_COUNT = TYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.NumberTypeImpl <em>Number Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.NumberTypeImpl
	 * @see roboML.impl.RoboMLPackageImpl#getNumberType()
	 * @generated
	 */
	int NUMBER_TYPE = 16;

	/**
	 * The number of structural features of the '<em>Number Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NUMBER_TYPE_FEATURE_COUNT = DATATYPE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Number Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NUMBER_TYPE_OPERATION_COUNT = DATATYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.BooleanTypeImpl <em>Boolean Type</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.BooleanTypeImpl
	 * @see roboML.impl.RoboMLPackageImpl#getBooleanType()
	 * @generated
	 */
	int BOOLEAN_TYPE = 17;

	/**
	 * The number of structural features of the '<em>Boolean Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_TYPE_FEATURE_COUNT = DATATYPE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Boolean Type</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_TYPE_OPERATION_COUNT = DATATYPE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.RotationImpl <em>Rotation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.RotationImpl
	 * @see roboML.impl.RoboMLPackageImpl#getRotation()
	 * @generated
	 */
	int ROTATION = 18;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROTATION__EXPRESSION = PRIMITIVE__EXPRESSION;

	/**
	 * The number of structural features of the '<em>Rotation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROTATION_FEATURE_COUNT = PRIMITIVE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Rotation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ROTATION_OPERATION_COUNT = PRIMITIVE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.SpeedSetterImpl <em>Speed Setter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.SpeedSetterImpl
	 * @see roboML.impl.RoboMLPackageImpl#getSpeedSetter()
	 * @generated
	 */
	int SPEED_SETTER = 19;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEED_SETTER__EXPRESSION = PRIMITIVE__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEED_SETTER__DISTANCE_UNIT = PRIMITIVE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Speed Setter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEED_SETTER_FEATURE_COUNT = PRIMITIVE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Speed Setter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SPEED_SETTER_OPERATION_COUNT = PRIMITIVE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.UnclockImpl <em>Unclock</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.UnclockImpl
	 * @see roboML.impl.RoboMLPackageImpl#getUnclock()
	 * @generated
	 */
	int UNCLOCK = 20;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNCLOCK__EXPRESSION = ROTATION__EXPRESSION;

	/**
	 * The number of structural features of the '<em>Unclock</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNCLOCK_FEATURE_COUNT = ROTATION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Unclock</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int UNCLOCK_OPERATION_COUNT = ROTATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ClockImpl <em>Clock</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ClockImpl
	 * @see roboML.impl.RoboMLPackageImpl#getClock()
	 * @generated
	 */
	int CLOCK = 21;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLOCK__EXPRESSION = ROTATION__EXPRESSION;

	/**
	 * The number of structural features of the '<em>Clock</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLOCK_FEATURE_COUNT = ROTATION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Clock</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CLOCK_OPERATION_COUNT = ROTATION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.MovementImpl <em>Movement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.MovementImpl
	 * @see roboML.impl.RoboMLPackageImpl#getMovement()
	 * @generated
	 */
	int MOVEMENT = 22;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVEMENT__EXPRESSION = PRIMITIVE__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVEMENT__DISTANCE_UNIT = PRIMITIVE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Movement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVEMENT_FEATURE_COUNT = PRIMITIVE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Movement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MOVEMENT_OPERATION_COUNT = PRIMITIVE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.RightImpl <em>Right</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.RightImpl
	 * @see roboML.impl.RoboMLPackageImpl#getRight()
	 * @generated
	 */
	int RIGHT = 23;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RIGHT__EXPRESSION = MOVEMENT__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RIGHT__DISTANCE_UNIT = MOVEMENT__DISTANCE_UNIT;

	/**
	 * The number of structural features of the '<em>Right</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RIGHT_FEATURE_COUNT = MOVEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Right</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RIGHT_OPERATION_COUNT = MOVEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.LeftImpl <em>Left</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.LeftImpl
	 * @see roboML.impl.RoboMLPackageImpl#getLeft()
	 * @generated
	 */
	int LEFT = 24;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEFT__EXPRESSION = MOVEMENT__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEFT__DISTANCE_UNIT = MOVEMENT__DISTANCE_UNIT;

	/**
	 * The number of structural features of the '<em>Left</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEFT_FEATURE_COUNT = MOVEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Left</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEFT_OPERATION_COUNT = MOVEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ForwardImpl <em>Forward</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ForwardImpl
	 * @see roboML.impl.RoboMLPackageImpl#getForward()
	 * @generated
	 */
	int FORWARD = 25;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORWARD__EXPRESSION = MOVEMENT__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORWARD__DISTANCE_UNIT = MOVEMENT__DISTANCE_UNIT;

	/**
	 * The number of structural features of the '<em>Forward</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORWARD_FEATURE_COUNT = MOVEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Forward</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORWARD_OPERATION_COUNT = MOVEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.BackwardImpl <em>Backward</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.BackwardImpl
	 * @see roboML.impl.RoboMLPackageImpl#getBackward()
	 * @generated
	 */
	int BACKWARD = 26;

	/**
	 * The feature id for the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BACKWARD__EXPRESSION = MOVEMENT__EXPRESSION;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BACKWARD__DISTANCE_UNIT = MOVEMENT__DISTANCE_UNIT;

	/**
	 * The number of structural features of the '<em>Backward</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BACKWARD_FEATURE_COUNT = MOVEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Backward</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BACKWARD_OPERATION_COUNT = MOVEMENT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.DistanceUnitImpl <em>Distance Unit</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.DistanceUnitImpl
	 * @see roboML.impl.RoboMLPackageImpl#getDistanceUnit()
	 * @generated
	 */
	int DISTANCE_UNIT = 28;

	/**
	 * The number of structural features of the '<em>Distance Unit</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISTANCE_UNIT_FEATURE_COUNT = 0;

	/**
	 * The number of operations of the '<em>Distance Unit</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DISTANCE_UNIT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link roboML.impl.CentimetersImpl <em>Centimeters</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.CentimetersImpl
	 * @see roboML.impl.RoboMLPackageImpl#getCentimeters()
	 * @generated
	 */
	int CENTIMETERS = 29;

	/**
	 * The number of structural features of the '<em>Centimeters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CENTIMETERS_FEATURE_COUNT = DISTANCE_UNIT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Centimeters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CENTIMETERS_OPERATION_COUNT = DISTANCE_UNIT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.MetersImpl <em>Meters</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.MetersImpl
	 * @see roboML.impl.RoboMLPackageImpl#getMeters()
	 * @generated
	 */
	int METERS = 30;

	/**
	 * The number of structural features of the '<em>Meters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METERS_FEATURE_COUNT = DISTANCE_UNIT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Meters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int METERS_OPERATION_COUNT = DISTANCE_UNIT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.MillimetersImpl <em>Millimeters</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.MillimetersImpl
	 * @see roboML.impl.RoboMLPackageImpl#getMillimeters()
	 * @generated
	 */
	int MILLIMETERS = 31;

	/**
	 * The number of structural features of the '<em>Millimeters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MILLIMETERS_FEATURE_COUNT = DISTANCE_UNIT_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Millimeters</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MILLIMETERS_OPERATION_COUNT = DISTANCE_UNIT_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.VarCallExprImpl <em>Var Call Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.VarCallExprImpl
	 * @see roboML.impl.RoboMLPackageImpl#getVarCallExpr()
	 * @generated
	 */
	int VAR_CALL_EXPR = 32;

	/**
	 * The feature id for the '<em><b>Declaration</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_CALL_EXPR__DECLARATION = EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Var Call Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_CALL_EXPR_FEATURE_COUNT = EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Var Call Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VAR_CALL_EXPR_OPERATION_COUNT = EXPRESSION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.BooleanConstImpl <em>Boolean Const</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.BooleanConstImpl
	 * @see roboML.impl.RoboMLPackageImpl#getBooleanConst()
	 * @generated
	 */
	int BOOLEAN_CONST = 33;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_CONST__VALUE = EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Boolean Const</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_CONST_FEATURE_COUNT = EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Boolean Const</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BOOLEAN_CONST_OPERATION_COUNT = EXPRESSION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.BinaryExprImpl <em>Binary Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.BinaryExprImpl
	 * @see roboML.impl.RoboMLPackageImpl#getBinaryExpr()
	 * @generated
	 */
	int BINARY_EXPR = 51;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BINARY_EXPR__LEFT_EXPR = EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BINARY_EXPR__RIGHT_EXPR = EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Binary Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BINARY_EXPR_FEATURE_COUNT = EXPRESSION_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Binary Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int BINARY_EXPR_OPERATION_COUNT = EXPRESSION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.LogicExprImpl <em>Logic Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.LogicExprImpl
	 * @see roboML.impl.RoboMLPackageImpl#getLogicExpr()
	 * @generated
	 */
	int LOGIC_EXPR = 34;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOGIC_EXPR__LEFT_EXPR = BINARY_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOGIC_EXPR__RIGHT_EXPR = BINARY_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Logic Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOGIC_EXPR_FEATURE_COUNT = BINARY_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Logic Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LOGIC_EXPR_OPERATION_COUNT = BINARY_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ComparisonExprImpl <em>Comparison Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ComparisonExprImpl
	 * @see roboML.impl.RoboMLPackageImpl#getComparisonExpr()
	 * @generated
	 */
	int COMPARISON_EXPR = 35;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_EXPR__LEFT_EXPR = BINARY_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_EXPR__RIGHT_EXPR = BINARY_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Comparison Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_EXPR_FEATURE_COUNT = BINARY_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Comparison Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COMPARISON_EXPR_OPERATION_COUNT = BINARY_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.OrOpImpl <em>Or Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.OrOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getOrOp()
	 * @generated
	 */
	int OR_OP = 36;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR_OP__LEFT_EXPR = LOGIC_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR_OP__RIGHT_EXPR = LOGIC_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Or Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR_OP_FEATURE_COUNT = LOGIC_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Or Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OR_OP_OPERATION_COUNT = LOGIC_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.AndOpImpl <em>And Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.AndOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getAndOp()
	 * @generated
	 */
	int AND_OP = 37;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_OP__LEFT_EXPR = LOGIC_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_OP__RIGHT_EXPR = LOGIC_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>And Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_OP_FEATURE_COUNT = LOGIC_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>And Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int AND_OP_OPERATION_COUNT = LOGIC_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.EqualOpImpl <em>Equal Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.EqualOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getEqualOp()
	 * @generated
	 */
	int EQUAL_OP = 38;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUAL_OP__LEFT_EXPR = COMPARISON_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUAL_OP__RIGHT_EXPR = COMPARISON_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Equal Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUAL_OP_FEATURE_COUNT = COMPARISON_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Equal Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EQUAL_OP_OPERATION_COUNT = COMPARISON_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.DiffOpImpl <em>Diff Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.DiffOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getDiffOp()
	 * @generated
	 */
	int DIFF_OP = 39;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIFF_OP__LEFT_EXPR = COMPARISON_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIFF_OP__RIGHT_EXPR = COMPARISON_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Diff Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIFF_OP_FEATURE_COUNT = COMPARISON_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Diff Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIFF_OP_OPERATION_COUNT = COMPARISON_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.SupOpImpl <em>Sup Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.SupOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getSupOp()
	 * @generated
	 */
	int SUP_OP = 40;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUP_OP__LEFT_EXPR = COMPARISON_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUP_OP__RIGHT_EXPR = COMPARISON_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Sup Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUP_OP_FEATURE_COUNT = COMPARISON_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Sup Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SUP_OP_OPERATION_COUNT = COMPARISON_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.InfOpImpl <em>Inf Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.InfOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getInfOp()
	 * @generated
	 */
	int INF_OP = 41;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INF_OP__LEFT_EXPR = COMPARISON_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INF_OP__RIGHT_EXPR = COMPARISON_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Inf Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INF_OP_FEATURE_COUNT = COMPARISON_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Inf Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INF_OP_OPERATION_COUNT = COMPARISON_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.NumberConstImpl <em>Number Const</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.NumberConstImpl
	 * @see roboML.impl.RoboMLPackageImpl#getNumberConst()
	 * @generated
	 */
	int NUMBER_CONST = 42;

	/**
	 * The feature id for the '<em><b>Value</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NUMBER_CONST__VALUE = EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Number Const</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NUMBER_CONST_FEATURE_COUNT = EXPRESSION_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Number Const</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NUMBER_CONST_OPERATION_COUNT = EXPRESSION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.SensorExprImpl <em>Sensor Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.SensorExprImpl
	 * @see roboML.impl.RoboMLPackageImpl#getSensorExpr()
	 * @generated
	 */
	int SENSOR_EXPR = 43;

	/**
	 * The number of structural features of the '<em>Sensor Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_EXPR_FEATURE_COUNT = EXPRESSION_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Sensor Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SENSOR_EXPR_OPERATION_COUNT = EXPRESSION_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ObstacleDistanceGetterImpl <em>Obstacle Distance Getter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ObstacleDistanceGetterImpl
	 * @see roboML.impl.RoboMLPackageImpl#getObstacleDistanceGetter()
	 * @generated
	 */
	int OBSTACLE_DISTANCE_GETTER = 44;

	/**
	 * The feature id for the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT = SENSOR_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Obstacle Distance Getter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSTACLE_DISTANCE_GETTER_FEATURE_COUNT = SENSOR_EXPR_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Obstacle Distance Getter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OBSTACLE_DISTANCE_GETTER_OPERATION_COUNT = SENSOR_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.TimeGetterImpl <em>Time Getter</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.TimeGetterImpl
	 * @see roboML.impl.RoboMLPackageImpl#getTimeGetter()
	 * @generated
	 */
	int TIME_GETTER = 45;

	/**
	 * The number of structural features of the '<em>Time Getter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_GETTER_FEATURE_COUNT = SENSOR_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Time Getter</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TIME_GETTER_OPERATION_COUNT = SENSOR_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.ArithmeticExprImpl <em>Arithmetic Expr</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.ArithmeticExprImpl
	 * @see roboML.impl.RoboMLPackageImpl#getArithmeticExpr()
	 * @generated
	 */
	int ARITHMETIC_EXPR = 46;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARITHMETIC_EXPR__LEFT_EXPR = BINARY_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARITHMETIC_EXPR__RIGHT_EXPR = BINARY_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Arithmetic Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARITHMETIC_EXPR_FEATURE_COUNT = BINARY_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Arithmetic Expr</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ARITHMETIC_EXPR_OPERATION_COUNT = BINARY_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.PlusOpImpl <em>Plus Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.PlusOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getPlusOp()
	 * @generated
	 */
	int PLUS_OP = 47;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLUS_OP__LEFT_EXPR = ARITHMETIC_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLUS_OP__RIGHT_EXPR = ARITHMETIC_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Plus Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLUS_OP_FEATURE_COUNT = ARITHMETIC_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Plus Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLUS_OP_OPERATION_COUNT = ARITHMETIC_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.MinusOpImpl <em>Minus Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.MinusOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getMinusOp()
	 * @generated
	 */
	int MINUS_OP = 48;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MINUS_OP__LEFT_EXPR = ARITHMETIC_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MINUS_OP__RIGHT_EXPR = ARITHMETIC_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Minus Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MINUS_OP_FEATURE_COUNT = ARITHMETIC_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Minus Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MINUS_OP_OPERATION_COUNT = ARITHMETIC_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.DivOpImpl <em>Div Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.DivOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getDivOp()
	 * @generated
	 */
	int DIV_OP = 49;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV_OP__LEFT_EXPR = ARITHMETIC_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV_OP__RIGHT_EXPR = ARITHMETIC_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Div Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV_OP_FEATURE_COUNT = ARITHMETIC_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Div Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int DIV_OP_OPERATION_COUNT = ARITHMETIC_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.MultOpImpl <em>Mult Op</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.MultOpImpl
	 * @see roboML.impl.RoboMLPackageImpl#getMultOp()
	 * @generated
	 */
	int MULT_OP = 50;

	/**
	 * The feature id for the '<em><b>Left Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT_OP__LEFT_EXPR = ARITHMETIC_EXPR__LEFT_EXPR;

	/**
	 * The feature id for the '<em><b>Right Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT_OP__RIGHT_EXPR = ARITHMETIC_EXPR__RIGHT_EXPR;

	/**
	 * The number of structural features of the '<em>Mult Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT_OP_FEATURE_COUNT = ARITHMETIC_EXPR_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Mult Op</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MULT_OP_OPERATION_COUNT = ARITHMETIC_EXPR_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link roboML.impl.CallStmtImpl <em>Call Stmt</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see roboML.impl.CallStmtImpl
	 * @see roboML.impl.RoboMLPackageImpl#getCallStmt()
	 * @generated
	 */
	int CALL_STMT = 52;

	/**
	 * The feature id for the '<em><b>Func Call</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL_STMT__FUNC_CALL = STATEMENT_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Call Stmt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL_STMT_FEATURE_COUNT = STATEMENT_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Call Stmt</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CALL_STMT_OPERATION_COUNT = STATEMENT_OPERATION_COUNT + 0;

	/**
	 * Returns the meta object for class '{@link roboML.RoboMLProgram <em>Program</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Program</em>'.
	 * @see roboML.RoboMLProgram
	 * @generated
	 */
	EClass getRoboMLProgram();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.RoboMLProgram#getFunction <em>Function</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Function</em>'.
	 * @see roboML.RoboMLProgram#getFunction()
	 * @see #getRoboMLProgram()
	 * @generated
	 */
	EReference getRoboMLProgram_Function();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.RoboMLProgram#getEntryFunction <em>Entry Function</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Entry Function</em>'.
	 * @see roboML.RoboMLProgram#getEntryFunction()
	 * @see #getRoboMLProgram()
	 * @generated
	 */
	EReference getRoboMLProgram_EntryFunction();

	/**
	 * Returns the meta object for class '{@link roboML.EntryFunc <em>Entry Func</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Entry Func</em>'.
	 * @see roboML.EntryFunc
	 * @generated
	 */
	EClass getEntryFunc();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.EntryFunc#getStatement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Statement</em>'.
	 * @see roboML.EntryFunc#getStatement()
	 * @see #getEntryFunc()
	 * @generated
	 */
	EReference getEntryFunc_Statement();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.EntryFunc#getVoidtype <em>Voidtype</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Voidtype</em>'.
	 * @see roboML.EntryFunc#getVoidtype()
	 * @see #getEntryFunc()
	 * @generated
	 */
	EReference getEntryFunc_Voidtype();

	/**
	 * Returns the meta object for class '{@link roboML.Func <em>Func</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Func</em>'.
	 * @see roboML.Func
	 * @generated
	 */
	EClass getFunc();

	/**
	 * Returns the meta object for the attribute '{@link roboML.Func#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see roboML.Func#getName()
	 * @see #getFunc()
	 * @generated
	 */
	EAttribute getFunc_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.Func#getParameter <em>Parameter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Parameter</em>'.
	 * @see roboML.Func#getParameter()
	 * @see #getFunc()
	 * @generated
	 */
	EReference getFunc_Parameter();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.Func#getStatement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Statement</em>'.
	 * @see roboML.Func#getStatement()
	 * @see #getFunc()
	 * @generated
	 */
	EReference getFunc_Statement();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.Func#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Type</em>'.
	 * @see roboML.Func#getType()
	 * @see #getFunc()
	 * @generated
	 */
	EReference getFunc_Type();

	/**
	 * Returns the meta object for class '{@link roboML.Parameter <em>Parameter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Parameter</em>'.
	 * @see roboML.Parameter
	 * @generated
	 */
	EClass getParameter();

	/**
	 * Returns the meta object for class '{@link roboML.Statement <em>Statement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Statement</em>'.
	 * @see roboML.Statement
	 * @generated
	 */
	EClass getStatement();

	/**
	 * Returns the meta object for class '{@link roboML.Primitive <em>Primitive</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Primitive</em>'.
	 * @see roboML.Primitive
	 * @generated
	 */
	EClass getPrimitive();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.Primitive#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Expression</em>'.
	 * @see roboML.Primitive#getExpression()
	 * @see #getPrimitive()
	 * @generated
	 */
	EReference getPrimitive_Expression();

	/**
	 * Returns the meta object for class '{@link roboML.Return <em>Return</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Return</em>'.
	 * @see roboML.Return
	 * @generated
	 */
	EClass getReturn();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.Return#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Expression</em>'.
	 * @see roboML.Return#getExpression()
	 * @see #getReturn()
	 * @generated
	 */
	EReference getReturn_Expression();

	/**
	 * Returns the meta object for class '{@link roboML.ControlStruct <em>Control Struct</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Control Struct</em>'.
	 * @see roboML.ControlStruct
	 * @generated
	 */
	EClass getControlStruct();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.ControlStruct#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Expression</em>'.
	 * @see roboML.ControlStruct#getExpression()
	 * @see #getControlStruct()
	 * @generated
	 */
	EReference getControlStruct_Expression();

	/**
	 * Returns the meta object for class '{@link roboML.FuncCall <em>Func Call</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Func Call</em>'.
	 * @see roboML.FuncCall
	 * @generated
	 */
	EClass getFuncCall();

	/**
	 * Returns the meta object for the reference '{@link roboML.FuncCall#getFunction <em>Function</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Function</em>'.
	 * @see roboML.FuncCall#getFunction()
	 * @see #getFuncCall()
	 * @generated
	 */
	EReference getFuncCall_Function();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.FuncCall#getParams <em>Params</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Params</em>'.
	 * @see roboML.FuncCall#getParams()
	 * @see #getFuncCall()
	 * @generated
	 */
	EReference getFuncCall_Params();

	/**
	 * Returns the meta object for class '{@link roboML.VarDecl <em>Var Decl</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Var Decl</em>'.
	 * @see roboML.VarDecl
	 * @generated
	 */
	EClass getVarDecl();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.VarDecl#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Expression</em>'.
	 * @see roboML.VarDecl#getExpression()
	 * @see #getVarDecl()
	 * @generated
	 */
	EReference getVarDecl_Expression();

	/**
	 * Returns the meta object for class '{@link roboML.VarAssign <em>Var Assign</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Var Assign</em>'.
	 * @see roboML.VarAssign
	 * @generated
	 */
	EClass getVarAssign();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.VarAssign#getExpression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Expression</em>'.
	 * @see roboML.VarAssign#getExpression()
	 * @see #getVarAssign()
	 * @generated
	 */
	EReference getVarAssign_Expression();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.VarAssign#getVarCallExpr <em>Var Call Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Var Call Expr</em>'.
	 * @see roboML.VarAssign#getVarCallExpr()
	 * @see #getVarAssign()
	 * @generated
	 */
	EReference getVarAssign_VarCallExpr();

	/**
	 * Returns the meta object for class '{@link roboML.If <em>If</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>If</em>'.
	 * @see roboML.If
	 * @generated
	 */
	EClass getIf();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.If#getThenBody <em>Then Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Then Body</em>'.
	 * @see roboML.If#getThenBody()
	 * @see #getIf()
	 * @generated
	 */
	EReference getIf_ThenBody();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.If#getElseBody <em>Else Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Else Body</em>'.
	 * @see roboML.If#getElseBody()
	 * @see #getIf()
	 * @generated
	 */
	EReference getIf_ElseBody();

	/**
	 * Returns the meta object for class '{@link roboML.Loop <em>Loop</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Loop</em>'.
	 * @see roboML.Loop
	 * @generated
	 */
	EClass getLoop();

	/**
	 * Returns the meta object for the containment reference list '{@link roboML.Loop#getBody <em>Body</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Body</em>'.
	 * @see roboML.Loop#getBody()
	 * @see #getLoop()
	 * @generated
	 */
	EReference getLoop_Body();

	/**
	 * Returns the meta object for class '{@link roboML.Type <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Type</em>'.
	 * @see roboML.Type
	 * @generated
	 */
	EClass getType();

	/**
	 * Returns the meta object for class '{@link roboML.Datatype <em>Datatype</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Datatype</em>'.
	 * @see roboML.Datatype
	 * @generated
	 */
	EClass getDatatype();

	/**
	 * Returns the meta object for class '{@link roboML.VoidType <em>Void Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Void Type</em>'.
	 * @see roboML.VoidType
	 * @generated
	 */
	EClass getVoidType();

	/**
	 * Returns the meta object for class '{@link roboML.NumberType <em>Number Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Number Type</em>'.
	 * @see roboML.NumberType
	 * @generated
	 */
	EClass getNumberType();

	/**
	 * Returns the meta object for class '{@link roboML.BooleanType <em>Boolean Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Boolean Type</em>'.
	 * @see roboML.BooleanType
	 * @generated
	 */
	EClass getBooleanType();

	/**
	 * Returns the meta object for class '{@link roboML.Rotation <em>Rotation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Rotation</em>'.
	 * @see roboML.Rotation
	 * @generated
	 */
	EClass getRotation();

	/**
	 * Returns the meta object for class '{@link roboML.SpeedSetter <em>Speed Setter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Speed Setter</em>'.
	 * @see roboML.SpeedSetter
	 * @generated
	 */
	EClass getSpeedSetter();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.SpeedSetter#getDistanceUnit <em>Distance Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Distance Unit</em>'.
	 * @see roboML.SpeedSetter#getDistanceUnit()
	 * @see #getSpeedSetter()
	 * @generated
	 */
	EReference getSpeedSetter_DistanceUnit();

	/**
	 * Returns the meta object for class '{@link roboML.Unclock <em>Unclock</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Unclock</em>'.
	 * @see roboML.Unclock
	 * @generated
	 */
	EClass getUnclock();

	/**
	 * Returns the meta object for class '{@link roboML.Clock <em>Clock</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Clock</em>'.
	 * @see roboML.Clock
	 * @generated
	 */
	EClass getClock();

	/**
	 * Returns the meta object for class '{@link roboML.Movement <em>Movement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Movement</em>'.
	 * @see roboML.Movement
	 * @generated
	 */
	EClass getMovement();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.Movement#getDistanceUnit <em>Distance Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Distance Unit</em>'.
	 * @see roboML.Movement#getDistanceUnit()
	 * @see #getMovement()
	 * @generated
	 */
	EReference getMovement_DistanceUnit();

	/**
	 * Returns the meta object for class '{@link roboML.Right <em>Right</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Right</em>'.
	 * @see roboML.Right
	 * @generated
	 */
	EClass getRight();

	/**
	 * Returns the meta object for class '{@link roboML.Left <em>Left</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Left</em>'.
	 * @see roboML.Left
	 * @generated
	 */
	EClass getLeft();

	/**
	 * Returns the meta object for class '{@link roboML.Forward <em>Forward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Forward</em>'.
	 * @see roboML.Forward
	 * @generated
	 */
	EClass getForward();

	/**
	 * Returns the meta object for class '{@link roboML.Backward <em>Backward</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Backward</em>'.
	 * @see roboML.Backward
	 * @generated
	 */
	EClass getBackward();

	/**
	 * Returns the meta object for class '{@link roboML.Expression <em>Expression</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Expression</em>'.
	 * @see roboML.Expression
	 * @generated
	 */
	EClass getExpression();

	/**
	 * Returns the meta object for class '{@link roboML.DistanceUnit <em>Distance Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Distance Unit</em>'.
	 * @see roboML.DistanceUnit
	 * @generated
	 */
	EClass getDistanceUnit();

	/**
	 * Returns the meta object for class '{@link roboML.Centimeters <em>Centimeters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Centimeters</em>'.
	 * @see roboML.Centimeters
	 * @generated
	 */
	EClass getCentimeters();

	/**
	 * Returns the meta object for class '{@link roboML.Meters <em>Meters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Meters</em>'.
	 * @see roboML.Meters
	 * @generated
	 */
	EClass getMeters();

	/**
	 * Returns the meta object for class '{@link roboML.Millimeters <em>Millimeters</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Millimeters</em>'.
	 * @see roboML.Millimeters
	 * @generated
	 */
	EClass getMillimeters();

	/**
	 * Returns the meta object for class '{@link roboML.VarCallExpr <em>Var Call Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Var Call Expr</em>'.
	 * @see roboML.VarCallExpr
	 * @generated
	 */
	EClass getVarCallExpr();

	/**
	 * Returns the meta object for the reference '{@link roboML.VarCallExpr#getDeclaration <em>Declaration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Declaration</em>'.
	 * @see roboML.VarCallExpr#getDeclaration()
	 * @see #getVarCallExpr()
	 * @generated
	 */
	EReference getVarCallExpr_Declaration();

	/**
	 * Returns the meta object for class '{@link roboML.BooleanConst <em>Boolean Const</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Boolean Const</em>'.
	 * @see roboML.BooleanConst
	 * @generated
	 */
	EClass getBooleanConst();

	/**
	 * Returns the meta object for the attribute '{@link roboML.BooleanConst#isValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see roboML.BooleanConst#isValue()
	 * @see #getBooleanConst()
	 * @generated
	 */
	EAttribute getBooleanConst_Value();

	/**
	 * Returns the meta object for class '{@link roboML.LogicExpr <em>Logic Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Logic Expr</em>'.
	 * @see roboML.LogicExpr
	 * @generated
	 */
	EClass getLogicExpr();

	/**
	 * Returns the meta object for class '{@link roboML.ComparisonExpr <em>Comparison Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Comparison Expr</em>'.
	 * @see roboML.ComparisonExpr
	 * @generated
	 */
	EClass getComparisonExpr();

	/**
	 * Returns the meta object for class '{@link roboML.OrOp <em>Or Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Or Op</em>'.
	 * @see roboML.OrOp
	 * @generated
	 */
	EClass getOrOp();

	/**
	 * Returns the meta object for class '{@link roboML.AndOp <em>And Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>And Op</em>'.
	 * @see roboML.AndOp
	 * @generated
	 */
	EClass getAndOp();

	/**
	 * Returns the meta object for class '{@link roboML.EqualOp <em>Equal Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Equal Op</em>'.
	 * @see roboML.EqualOp
	 * @generated
	 */
	EClass getEqualOp();

	/**
	 * Returns the meta object for class '{@link roboML.DiffOp <em>Diff Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Diff Op</em>'.
	 * @see roboML.DiffOp
	 * @generated
	 */
	EClass getDiffOp();

	/**
	 * Returns the meta object for class '{@link roboML.SupOp <em>Sup Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sup Op</em>'.
	 * @see roboML.SupOp
	 * @generated
	 */
	EClass getSupOp();

	/**
	 * Returns the meta object for class '{@link roboML.InfOp <em>Inf Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Inf Op</em>'.
	 * @see roboML.InfOp
	 * @generated
	 */
	EClass getInfOp();

	/**
	 * Returns the meta object for class '{@link roboML.NumberConst <em>Number Const</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Number Const</em>'.
	 * @see roboML.NumberConst
	 * @generated
	 */
	EClass getNumberConst();

	/**
	 * Returns the meta object for the attribute '{@link roboML.NumberConst#getValue <em>Value</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Value</em>'.
	 * @see roboML.NumberConst#getValue()
	 * @see #getNumberConst()
	 * @generated
	 */
	EAttribute getNumberConst_Value();

	/**
	 * Returns the meta object for class '{@link roboML.SensorExpr <em>Sensor Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Sensor Expr</em>'.
	 * @see roboML.SensorExpr
	 * @generated
	 */
	EClass getSensorExpr();

	/**
	 * Returns the meta object for class '{@link roboML.ObstacleDistanceGetter <em>Obstacle Distance Getter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Obstacle Distance Getter</em>'.
	 * @see roboML.ObstacleDistanceGetter
	 * @generated
	 */
	EClass getObstacleDistanceGetter();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.ObstacleDistanceGetter#getDistanceUnit <em>Distance Unit</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Distance Unit</em>'.
	 * @see roboML.ObstacleDistanceGetter#getDistanceUnit()
	 * @see #getObstacleDistanceGetter()
	 * @generated
	 */
	EReference getObstacleDistanceGetter_DistanceUnit();

	/**
	 * Returns the meta object for class '{@link roboML.TimeGetter <em>Time Getter</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Time Getter</em>'.
	 * @see roboML.TimeGetter
	 * @generated
	 */
	EClass getTimeGetter();

	/**
	 * Returns the meta object for class '{@link roboML.ArithmeticExpr <em>Arithmetic Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Arithmetic Expr</em>'.
	 * @see roboML.ArithmeticExpr
	 * @generated
	 */
	EClass getArithmeticExpr();

	/**
	 * Returns the meta object for class '{@link roboML.PlusOp <em>Plus Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Plus Op</em>'.
	 * @see roboML.PlusOp
	 * @generated
	 */
	EClass getPlusOp();

	/**
	 * Returns the meta object for class '{@link roboML.MinusOp <em>Minus Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Minus Op</em>'.
	 * @see roboML.MinusOp
	 * @generated
	 */
	EClass getMinusOp();

	/**
	 * Returns the meta object for class '{@link roboML.DivOp <em>Div Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Div Op</em>'.
	 * @see roboML.DivOp
	 * @generated
	 */
	EClass getDivOp();

	/**
	 * Returns the meta object for class '{@link roboML.MultOp <em>Mult Op</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mult Op</em>'.
	 * @see roboML.MultOp
	 * @generated
	 */
	EClass getMultOp();

	/**
	 * Returns the meta object for class '{@link roboML.BinaryExpr <em>Binary Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Binary Expr</em>'.
	 * @see roboML.BinaryExpr
	 * @generated
	 */
	EClass getBinaryExpr();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.BinaryExpr#getLeftExpr <em>Left Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Left Expr</em>'.
	 * @see roboML.BinaryExpr#getLeftExpr()
	 * @see #getBinaryExpr()
	 * @generated
	 */
	EReference getBinaryExpr_LeftExpr();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.BinaryExpr#getRightExpr <em>Right Expr</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Right Expr</em>'.
	 * @see roboML.BinaryExpr#getRightExpr()
	 * @see #getBinaryExpr()
	 * @generated
	 */
	EReference getBinaryExpr_RightExpr();

	/**
	 * Returns the meta object for class '{@link roboML.CallStmt <em>Call Stmt</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Call Stmt</em>'.
	 * @see roboML.CallStmt
	 * @generated
	 */
	EClass getCallStmt();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.CallStmt#getFuncCall <em>Func Call</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Func Call</em>'.
	 * @see roboML.CallStmt#getFuncCall()
	 * @see #getCallStmt()
	 * @generated
	 */
	EReference getCallStmt_FuncCall();

	/**
	 * Returns the meta object for class '{@link roboML.Declaration <em>Declaration</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Declaration</em>'.
	 * @see roboML.Declaration
	 * @generated
	 */
	EClass getDeclaration();

	/**
	 * Returns the meta object for the attribute '{@link roboML.Declaration#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see roboML.Declaration#getName()
	 * @see #getDeclaration()
	 * @generated
	 */
	EAttribute getDeclaration_Name();

	/**
	 * Returns the meta object for the containment reference '{@link roboML.Declaration#getDatatype <em>Datatype</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Datatype</em>'.
	 * @see roboML.Declaration#getDatatype()
	 * @see #getDeclaration()
	 * @generated
	 */
	EReference getDeclaration_Datatype();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	RoboMLFactory getRoboMLFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link roboML.impl.RoboMLProgramImpl <em>Program</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.RoboMLProgramImpl
		 * @see roboML.impl.RoboMLPackageImpl#getRoboMLProgram()
		 * @generated
		 */
		EClass ROBO_ML_PROGRAM = eINSTANCE.getRoboMLProgram();

		/**
		 * The meta object literal for the '<em><b>Function</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ROBO_ML_PROGRAM__FUNCTION = eINSTANCE.getRoboMLProgram_Function();

		/**
		 * The meta object literal for the '<em><b>Entry Function</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ROBO_ML_PROGRAM__ENTRY_FUNCTION = eINSTANCE.getRoboMLProgram_EntryFunction();

		/**
		 * The meta object literal for the '{@link roboML.impl.EntryFuncImpl <em>Entry Func</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.EntryFuncImpl
		 * @see roboML.impl.RoboMLPackageImpl#getEntryFunc()
		 * @generated
		 */
		EClass ENTRY_FUNC = eINSTANCE.getEntryFunc();

		/**
		 * The meta object literal for the '<em><b>Statement</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY_FUNC__STATEMENT = eINSTANCE.getEntryFunc_Statement();

		/**
		 * The meta object literal for the '<em><b>Voidtype</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ENTRY_FUNC__VOIDTYPE = eINSTANCE.getEntryFunc_Voidtype();

		/**
		 * The meta object literal for the '{@link roboML.impl.FuncImpl <em>Func</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.FuncImpl
		 * @see roboML.impl.RoboMLPackageImpl#getFunc()
		 * @generated
		 */
		EClass FUNC = eINSTANCE.getFunc();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FUNC__NAME = eINSTANCE.getFunc_Name();

		/**
		 * The meta object literal for the '<em><b>Parameter</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FUNC__PARAMETER = eINSTANCE.getFunc_Parameter();

		/**
		 * The meta object literal for the '<em><b>Statement</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FUNC__STATEMENT = eINSTANCE.getFunc_Statement();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FUNC__TYPE = eINSTANCE.getFunc_Type();

		/**
		 * The meta object literal for the '{@link roboML.impl.ParameterImpl <em>Parameter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ParameterImpl
		 * @see roboML.impl.RoboMLPackageImpl#getParameter()
		 * @generated
		 */
		EClass PARAMETER = eINSTANCE.getParameter();

		/**
		 * The meta object literal for the '{@link roboML.impl.StatementImpl <em>Statement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.StatementImpl
		 * @see roboML.impl.RoboMLPackageImpl#getStatement()
		 * @generated
		 */
		EClass STATEMENT = eINSTANCE.getStatement();

		/**
		 * The meta object literal for the '{@link roboML.impl.PrimitiveImpl <em>Primitive</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.PrimitiveImpl
		 * @see roboML.impl.RoboMLPackageImpl#getPrimitive()
		 * @generated
		 */
		EClass PRIMITIVE = eINSTANCE.getPrimitive();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference PRIMITIVE__EXPRESSION = eINSTANCE.getPrimitive_Expression();

		/**
		 * The meta object literal for the '{@link roboML.impl.ReturnImpl <em>Return</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ReturnImpl
		 * @see roboML.impl.RoboMLPackageImpl#getReturn()
		 * @generated
		 */
		EClass RETURN = eINSTANCE.getReturn();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RETURN__EXPRESSION = eINSTANCE.getReturn_Expression();

		/**
		 * The meta object literal for the '{@link roboML.impl.ControlStructImpl <em>Control Struct</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ControlStructImpl
		 * @see roboML.impl.RoboMLPackageImpl#getControlStruct()
		 * @generated
		 */
		EClass CONTROL_STRUCT = eINSTANCE.getControlStruct();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CONTROL_STRUCT__EXPRESSION = eINSTANCE.getControlStruct_Expression();

		/**
		 * The meta object literal for the '{@link roboML.impl.FuncCallImpl <em>Func Call</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.FuncCallImpl
		 * @see roboML.impl.RoboMLPackageImpl#getFuncCall()
		 * @generated
		 */
		EClass FUNC_CALL = eINSTANCE.getFuncCall();

		/**
		 * The meta object literal for the '<em><b>Function</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FUNC_CALL__FUNCTION = eINSTANCE.getFuncCall_Function();

		/**
		 * The meta object literal for the '<em><b>Params</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FUNC_CALL__PARAMS = eINSTANCE.getFuncCall_Params();

		/**
		 * The meta object literal for the '{@link roboML.impl.VarDeclImpl <em>Var Decl</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.VarDeclImpl
		 * @see roboML.impl.RoboMLPackageImpl#getVarDecl()
		 * @generated
		 */
		EClass VAR_DECL = eINSTANCE.getVarDecl();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VAR_DECL__EXPRESSION = eINSTANCE.getVarDecl_Expression();

		/**
		 * The meta object literal for the '{@link roboML.impl.VarAssignImpl <em>Var Assign</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.VarAssignImpl
		 * @see roboML.impl.RoboMLPackageImpl#getVarAssign()
		 * @generated
		 */
		EClass VAR_ASSIGN = eINSTANCE.getVarAssign();

		/**
		 * The meta object literal for the '<em><b>Expression</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VAR_ASSIGN__EXPRESSION = eINSTANCE.getVarAssign_Expression();

		/**
		 * The meta object literal for the '<em><b>Var Call Expr</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VAR_ASSIGN__VAR_CALL_EXPR = eINSTANCE.getVarAssign_VarCallExpr();

		/**
		 * The meta object literal for the '{@link roboML.impl.IfImpl <em>If</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.IfImpl
		 * @see roboML.impl.RoboMLPackageImpl#getIf()
		 * @generated
		 */
		EClass IF = eINSTANCE.getIf();

		/**
		 * The meta object literal for the '<em><b>Then Body</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference IF__THEN_BODY = eINSTANCE.getIf_ThenBody();

		/**
		 * The meta object literal for the '<em><b>Else Body</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference IF__ELSE_BODY = eINSTANCE.getIf_ElseBody();

		/**
		 * The meta object literal for the '{@link roboML.impl.LoopImpl <em>Loop</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.LoopImpl
		 * @see roboML.impl.RoboMLPackageImpl#getLoop()
		 * @generated
		 */
		EClass LOOP = eINSTANCE.getLoop();

		/**
		 * The meta object literal for the '<em><b>Body</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LOOP__BODY = eINSTANCE.getLoop_Body();

		/**
		 * The meta object literal for the '{@link roboML.impl.TypeImpl <em>Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.TypeImpl
		 * @see roboML.impl.RoboMLPackageImpl#getType()
		 * @generated
		 */
		EClass TYPE = eINSTANCE.getType();

		/**
		 * The meta object literal for the '{@link roboML.impl.DatatypeImpl <em>Datatype</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.DatatypeImpl
		 * @see roboML.impl.RoboMLPackageImpl#getDatatype()
		 * @generated
		 */
		EClass DATATYPE = eINSTANCE.getDatatype();

		/**
		 * The meta object literal for the '{@link roboML.impl.VoidTypeImpl <em>Void Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.VoidTypeImpl
		 * @see roboML.impl.RoboMLPackageImpl#getVoidType()
		 * @generated
		 */
		EClass VOID_TYPE = eINSTANCE.getVoidType();

		/**
		 * The meta object literal for the '{@link roboML.impl.NumberTypeImpl <em>Number Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.NumberTypeImpl
		 * @see roboML.impl.RoboMLPackageImpl#getNumberType()
		 * @generated
		 */
		EClass NUMBER_TYPE = eINSTANCE.getNumberType();

		/**
		 * The meta object literal for the '{@link roboML.impl.BooleanTypeImpl <em>Boolean Type</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.BooleanTypeImpl
		 * @see roboML.impl.RoboMLPackageImpl#getBooleanType()
		 * @generated
		 */
		EClass BOOLEAN_TYPE = eINSTANCE.getBooleanType();

		/**
		 * The meta object literal for the '{@link roboML.impl.RotationImpl <em>Rotation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.RotationImpl
		 * @see roboML.impl.RoboMLPackageImpl#getRotation()
		 * @generated
		 */
		EClass ROTATION = eINSTANCE.getRotation();

		/**
		 * The meta object literal for the '{@link roboML.impl.SpeedSetterImpl <em>Speed Setter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.SpeedSetterImpl
		 * @see roboML.impl.RoboMLPackageImpl#getSpeedSetter()
		 * @generated
		 */
		EClass SPEED_SETTER = eINSTANCE.getSpeedSetter();

		/**
		 * The meta object literal for the '<em><b>Distance Unit</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference SPEED_SETTER__DISTANCE_UNIT = eINSTANCE.getSpeedSetter_DistanceUnit();

		/**
		 * The meta object literal for the '{@link roboML.impl.UnclockImpl <em>Unclock</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.UnclockImpl
		 * @see roboML.impl.RoboMLPackageImpl#getUnclock()
		 * @generated
		 */
		EClass UNCLOCK = eINSTANCE.getUnclock();

		/**
		 * The meta object literal for the '{@link roboML.impl.ClockImpl <em>Clock</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ClockImpl
		 * @see roboML.impl.RoboMLPackageImpl#getClock()
		 * @generated
		 */
		EClass CLOCK = eINSTANCE.getClock();

		/**
		 * The meta object literal for the '{@link roboML.impl.MovementImpl <em>Movement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.MovementImpl
		 * @see roboML.impl.RoboMLPackageImpl#getMovement()
		 * @generated
		 */
		EClass MOVEMENT = eINSTANCE.getMovement();

		/**
		 * The meta object literal for the '<em><b>Distance Unit</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MOVEMENT__DISTANCE_UNIT = eINSTANCE.getMovement_DistanceUnit();

		/**
		 * The meta object literal for the '{@link roboML.impl.RightImpl <em>Right</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.RightImpl
		 * @see roboML.impl.RoboMLPackageImpl#getRight()
		 * @generated
		 */
		EClass RIGHT = eINSTANCE.getRight();

		/**
		 * The meta object literal for the '{@link roboML.impl.LeftImpl <em>Left</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.LeftImpl
		 * @see roboML.impl.RoboMLPackageImpl#getLeft()
		 * @generated
		 */
		EClass LEFT = eINSTANCE.getLeft();

		/**
		 * The meta object literal for the '{@link roboML.impl.ForwardImpl <em>Forward</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ForwardImpl
		 * @see roboML.impl.RoboMLPackageImpl#getForward()
		 * @generated
		 */
		EClass FORWARD = eINSTANCE.getForward();

		/**
		 * The meta object literal for the '{@link roboML.impl.BackwardImpl <em>Backward</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.BackwardImpl
		 * @see roboML.impl.RoboMLPackageImpl#getBackward()
		 * @generated
		 */
		EClass BACKWARD = eINSTANCE.getBackward();

		/**
		 * The meta object literal for the '{@link roboML.impl.ExpressionImpl <em>Expression</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ExpressionImpl
		 * @see roboML.impl.RoboMLPackageImpl#getExpression()
		 * @generated
		 */
		EClass EXPRESSION = eINSTANCE.getExpression();

		/**
		 * The meta object literal for the '{@link roboML.impl.DistanceUnitImpl <em>Distance Unit</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.DistanceUnitImpl
		 * @see roboML.impl.RoboMLPackageImpl#getDistanceUnit()
		 * @generated
		 */
		EClass DISTANCE_UNIT = eINSTANCE.getDistanceUnit();

		/**
		 * The meta object literal for the '{@link roboML.impl.CentimetersImpl <em>Centimeters</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.CentimetersImpl
		 * @see roboML.impl.RoboMLPackageImpl#getCentimeters()
		 * @generated
		 */
		EClass CENTIMETERS = eINSTANCE.getCentimeters();

		/**
		 * The meta object literal for the '{@link roboML.impl.MetersImpl <em>Meters</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.MetersImpl
		 * @see roboML.impl.RoboMLPackageImpl#getMeters()
		 * @generated
		 */
		EClass METERS = eINSTANCE.getMeters();

		/**
		 * The meta object literal for the '{@link roboML.impl.MillimetersImpl <em>Millimeters</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.MillimetersImpl
		 * @see roboML.impl.RoboMLPackageImpl#getMillimeters()
		 * @generated
		 */
		EClass MILLIMETERS = eINSTANCE.getMillimeters();

		/**
		 * The meta object literal for the '{@link roboML.impl.VarCallExprImpl <em>Var Call Expr</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.VarCallExprImpl
		 * @see roboML.impl.RoboMLPackageImpl#getVarCallExpr()
		 * @generated
		 */
		EClass VAR_CALL_EXPR = eINSTANCE.getVarCallExpr();

		/**
		 * The meta object literal for the '<em><b>Declaration</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VAR_CALL_EXPR__DECLARATION = eINSTANCE.getVarCallExpr_Declaration();

		/**
		 * The meta object literal for the '{@link roboML.impl.BooleanConstImpl <em>Boolean Const</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.BooleanConstImpl
		 * @see roboML.impl.RoboMLPackageImpl#getBooleanConst()
		 * @generated
		 */
		EClass BOOLEAN_CONST = eINSTANCE.getBooleanConst();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute BOOLEAN_CONST__VALUE = eINSTANCE.getBooleanConst_Value();

		/**
		 * The meta object literal for the '{@link roboML.impl.LogicExprImpl <em>Logic Expr</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.LogicExprImpl
		 * @see roboML.impl.RoboMLPackageImpl#getLogicExpr()
		 * @generated
		 */
		EClass LOGIC_EXPR = eINSTANCE.getLogicExpr();

		/**
		 * The meta object literal for the '{@link roboML.impl.ComparisonExprImpl <em>Comparison Expr</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ComparisonExprImpl
		 * @see roboML.impl.RoboMLPackageImpl#getComparisonExpr()
		 * @generated
		 */
		EClass COMPARISON_EXPR = eINSTANCE.getComparisonExpr();

		/**
		 * The meta object literal for the '{@link roboML.impl.OrOpImpl <em>Or Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.OrOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getOrOp()
		 * @generated
		 */
		EClass OR_OP = eINSTANCE.getOrOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.AndOpImpl <em>And Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.AndOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getAndOp()
		 * @generated
		 */
		EClass AND_OP = eINSTANCE.getAndOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.EqualOpImpl <em>Equal Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.EqualOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getEqualOp()
		 * @generated
		 */
		EClass EQUAL_OP = eINSTANCE.getEqualOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.DiffOpImpl <em>Diff Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.DiffOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getDiffOp()
		 * @generated
		 */
		EClass DIFF_OP = eINSTANCE.getDiffOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.SupOpImpl <em>Sup Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.SupOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getSupOp()
		 * @generated
		 */
		EClass SUP_OP = eINSTANCE.getSupOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.InfOpImpl <em>Inf Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.InfOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getInfOp()
		 * @generated
		 */
		EClass INF_OP = eINSTANCE.getInfOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.NumberConstImpl <em>Number Const</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.NumberConstImpl
		 * @see roboML.impl.RoboMLPackageImpl#getNumberConst()
		 * @generated
		 */
		EClass NUMBER_CONST = eINSTANCE.getNumberConst();

		/**
		 * The meta object literal for the '<em><b>Value</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NUMBER_CONST__VALUE = eINSTANCE.getNumberConst_Value();

		/**
		 * The meta object literal for the '{@link roboML.impl.SensorExprImpl <em>Sensor Expr</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.SensorExprImpl
		 * @see roboML.impl.RoboMLPackageImpl#getSensorExpr()
		 * @generated
		 */
		EClass SENSOR_EXPR = eINSTANCE.getSensorExpr();

		/**
		 * The meta object literal for the '{@link roboML.impl.ObstacleDistanceGetterImpl <em>Obstacle Distance Getter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ObstacleDistanceGetterImpl
		 * @see roboML.impl.RoboMLPackageImpl#getObstacleDistanceGetter()
		 * @generated
		 */
		EClass OBSTACLE_DISTANCE_GETTER = eINSTANCE.getObstacleDistanceGetter();

		/**
		 * The meta object literal for the '<em><b>Distance Unit</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT = eINSTANCE.getObstacleDistanceGetter_DistanceUnit();

		/**
		 * The meta object literal for the '{@link roboML.impl.TimeGetterImpl <em>Time Getter</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.TimeGetterImpl
		 * @see roboML.impl.RoboMLPackageImpl#getTimeGetter()
		 * @generated
		 */
		EClass TIME_GETTER = eINSTANCE.getTimeGetter();

		/**
		 * The meta object literal for the '{@link roboML.impl.ArithmeticExprImpl <em>Arithmetic Expr</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.ArithmeticExprImpl
		 * @see roboML.impl.RoboMLPackageImpl#getArithmeticExpr()
		 * @generated
		 */
		EClass ARITHMETIC_EXPR = eINSTANCE.getArithmeticExpr();

		/**
		 * The meta object literal for the '{@link roboML.impl.PlusOpImpl <em>Plus Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.PlusOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getPlusOp()
		 * @generated
		 */
		EClass PLUS_OP = eINSTANCE.getPlusOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.MinusOpImpl <em>Minus Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.MinusOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getMinusOp()
		 * @generated
		 */
		EClass MINUS_OP = eINSTANCE.getMinusOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.DivOpImpl <em>Div Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.DivOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getDivOp()
		 * @generated
		 */
		EClass DIV_OP = eINSTANCE.getDivOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.MultOpImpl <em>Mult Op</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.MultOpImpl
		 * @see roboML.impl.RoboMLPackageImpl#getMultOp()
		 * @generated
		 */
		EClass MULT_OP = eINSTANCE.getMultOp();

		/**
		 * The meta object literal for the '{@link roboML.impl.BinaryExprImpl <em>Binary Expr</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.BinaryExprImpl
		 * @see roboML.impl.RoboMLPackageImpl#getBinaryExpr()
		 * @generated
		 */
		EClass BINARY_EXPR = eINSTANCE.getBinaryExpr();

		/**
		 * The meta object literal for the '<em><b>Left Expr</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BINARY_EXPR__LEFT_EXPR = eINSTANCE.getBinaryExpr_LeftExpr();

		/**
		 * The meta object literal for the '<em><b>Right Expr</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference BINARY_EXPR__RIGHT_EXPR = eINSTANCE.getBinaryExpr_RightExpr();

		/**
		 * The meta object literal for the '{@link roboML.impl.CallStmtImpl <em>Call Stmt</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.CallStmtImpl
		 * @see roboML.impl.RoboMLPackageImpl#getCallStmt()
		 * @generated
		 */
		EClass CALL_STMT = eINSTANCE.getCallStmt();

		/**
		 * The meta object literal for the '<em><b>Func Call</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CALL_STMT__FUNC_CALL = eINSTANCE.getCallStmt_FuncCall();

		/**
		 * The meta object literal for the '{@link roboML.impl.DeclarationImpl <em>Declaration</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see roboML.impl.DeclarationImpl
		 * @see roboML.impl.RoboMLPackageImpl#getDeclaration()
		 * @generated
		 */
		EClass DECLARATION = eINSTANCE.getDeclaration();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute DECLARATION__NAME = eINSTANCE.getDeclaration_Name();

		/**
		 * The meta object literal for the '<em><b>Datatype</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference DECLARATION__DATATYPE = eINSTANCE.getDeclaration_Datatype();

	}

} //RoboMLPackage
