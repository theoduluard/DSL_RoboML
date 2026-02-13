/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Entry Function</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.EntryFunction#getStatement <em>Statement</em>}</li>
 *   <li>{@link roboML.EntryFunction#getVoidtype <em>Voidtype</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getEntryFunction()
 * @model
 * @generated
 */
public interface EntryFunction extends EObject {
	/**
	 * Returns the value of the '<em><b>Statement</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Statement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Statement</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getEntryFunction_Statement()
	 * @model containment="true"
	 * @generated
	 */
	EList<Statement> getStatement();

	/**
	 * Returns the value of the '<em><b>Voidtype</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Voidtype</em>' containment reference.
	 * @see #setVoidtype(VoidType)
	 * @see roboML.RoboMLPackage#getEntryFunction_Voidtype()
	 * @model containment="true" required="true"
	 * @generated
	 */
	VoidType getVoidtype();

	/**
	 * Sets the value of the '{@link roboML.EntryFunction#getVoidtype <em>Voidtype</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Voidtype</em>' containment reference.
	 * @see #getVoidtype()
	 * @generated
	 */
	void setVoidtype(VoidType value);

} // EntryFunction
