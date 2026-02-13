/**
 */
package roboML;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Movement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Movement#getDistanceUnit <em>Distance Unit</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getMovement()
 * @model abstract="true"
 * @generated
 */
public interface Movement extends Primitive {
	/**
	 * Returns the value of the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Distance Unit</em>' containment reference.
	 * @see #setDistanceUnit(DistanceUnit)
	 * @see roboML.RoboMLPackage#getMovement_DistanceUnit()
	 * @model containment="true" required="true"
	 * @generated
	 */
	DistanceUnit getDistanceUnit();

	/**
	 * Sets the value of the '{@link roboML.Movement#getDistanceUnit <em>Distance Unit</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Distance Unit</em>' containment reference.
	 * @see #getDistanceUnit()
	 * @generated
	 */
	void setDistanceUnit(DistanceUnit value);

} // Movement
