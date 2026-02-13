/**
 */
package roboML;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Var Call Expr</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.VarCallExpr#getVarDecl <em>Var Decl</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getVarCallExpr()
 * @model
 * @generated
 */
public interface VarCallExpr extends Expression {
	/**
	 * Returns the value of the '<em><b>Var Decl</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Var Decl</em>' reference.
	 * @see #setVarDecl(VarDecl)
	 * @see roboML.RoboMLPackage#getVarCallExpr_VarDecl()
	 * @model required="true"
	 * @generated
	 */
	VarDecl getVarDecl();

	/**
	 * Sets the value of the '{@link roboML.VarCallExpr#getVarDecl <em>Var Decl</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Var Decl</em>' reference.
	 * @see #getVarDecl()
	 * @generated
	 */
	void setVarDecl(VarDecl value);

} // VarCallExpr
