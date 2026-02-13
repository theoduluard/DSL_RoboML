/**
 */
package roboML;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Var Assign</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.VarAssign#getExpression <em>Expression</em>}</li>
 *   <li>{@link roboML.VarAssign#getVarCallExpr <em>Var Call Expr</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getVarAssign()
 * @model
 * @generated
 */
public interface VarAssign extends Statement {
	/**
	 * Returns the value of the '<em><b>Expression</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Expression</em>' containment reference.
	 * @see #setExpression(Expression)
	 * @see roboML.RoboMLPackage#getVarAssign_Expression()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Expression getExpression();

	/**
	 * Sets the value of the '{@link roboML.VarAssign#getExpression <em>Expression</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Expression</em>' containment reference.
	 * @see #getExpression()
	 * @generated
	 */
	void setExpression(Expression value);

	/**
	 * Returns the value of the '<em><b>Var Call Expr</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Var Call Expr</em>' containment reference.
	 * @see #setVarCallExpr(VarCallExpr)
	 * @see roboML.RoboMLPackage#getVarAssign_VarCallExpr()
	 * @model containment="true" required="true"
	 * @generated
	 */
	VarCallExpr getVarCallExpr();

	/**
	 * Sets the value of the '{@link roboML.VarAssign#getVarCallExpr <em>Var Call Expr</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Var Call Expr</em>' containment reference.
	 * @see #getVarCallExpr()
	 * @generated
	 */
	void setVarCallExpr(VarCallExpr value);

} // VarAssign
