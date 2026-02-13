/**
 */
package roboML;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Call Stmt</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.CallStmt#getFuncCall <em>Func Call</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getCallStmt()
 * @model
 * @generated
 */
public interface CallStmt extends Statement {
	/**
	 * Returns the value of the '<em><b>Func Call</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Func Call</em>' containment reference.
	 * @see #setFuncCall(FuncCall)
	 * @see roboML.RoboMLPackage#getCallStmt_FuncCall()
	 * @model containment="true" required="true"
	 * @generated
	 */
	FuncCall getFuncCall();

	/**
	 * Sets the value of the '{@link roboML.CallStmt#getFuncCall <em>Func Call</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Func Call</em>' containment reference.
	 * @see #getFuncCall()
	 * @generated
	 */
	void setFuncCall(FuncCall value);

} // CallStmt
