/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Robo ML</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.RoboML#getFunction <em>Function</em>}</li>
 *   <li>{@link roboML.RoboML#getEntryFunction <em>Entry Function</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getRoboML()
 * @model
 * @generated
 */
public interface RoboML extends EObject {
	/**
	 * Returns the value of the '<em><b>Function</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Function}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Function</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getRoboML_Function()
	 * @model containment="true"
	 * @generated
	 */
	EList<Function> getFunction();

	/**
	 * Returns the value of the '<em><b>Entry Function</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Entry Function</em>' containment reference.
	 * @see #setEntryFunction(EntryFunction)
	 * @see roboML.RoboMLPackage#getRoboML_EntryFunction()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EntryFunction getEntryFunction();

	/**
	 * Sets the value of the '{@link roboML.RoboML#getEntryFunction <em>Entry Function</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Entry Function</em>' containment reference.
	 * @see #getEntryFunction()
	 * @generated
	 */
	void setEntryFunction(EntryFunction value);

} // RoboML
