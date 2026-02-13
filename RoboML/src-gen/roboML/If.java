/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>If</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.If#getThenBody <em>Then Body</em>}</li>
 *   <li>{@link roboML.If#getElseBody <em>Else Body</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getIf()
 * @model
 * @generated
 */
public interface If extends ControlStruct {
	/**
	 * Returns the value of the '<em><b>Then Body</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Statement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Then Body</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getIf_ThenBody()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Statement> getThenBody();

	/**
	 * Returns the value of the '<em><b>Else Body</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Statement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Else Body</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getIf_ElseBody()
	 * @model containment="true"
	 * @generated
	 */
	EList<Statement> getElseBody();

} // If
