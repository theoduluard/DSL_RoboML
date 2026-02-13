/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Loop</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Loop#getBody <em>Body</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getLoop()
 * @model
 * @generated
 */
public interface Loop extends ControlStruct {
	/**
	 * Returns the value of the '<em><b>Body</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Statement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Body</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getLoop_Body()
	 * @model containment="true"
	 * @generated
	 */
	EList<Statement> getBody();

} // Loop
