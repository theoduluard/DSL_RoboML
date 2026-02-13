/**
 */
package roboML;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Obstacle Distance Getter</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.ObstacleDistanceGetter#getDistanceUnit <em>Distance Unit</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getObstacleDistanceGetter()
 * @model
 * @generated
 */
public interface ObstacleDistanceGetter extends SensorExpr {
	/**
	 * Returns the value of the '<em><b>Distance Unit</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Distance Unit</em>' containment reference.
	 * @see #setDistanceUnit(DistanceUnit)
	 * @see roboML.RoboMLPackage#getObstacleDistanceGetter_DistanceUnit()
	 * @model containment="true" required="true"
	 * @generated
	 */
	DistanceUnit getDistanceUnit();

	/**
	 * Sets the value of the '{@link roboML.ObstacleDistanceGetter#getDistanceUnit <em>Distance Unit</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Distance Unit</em>' containment reference.
	 * @see #getDistanceUnit()
	 * @generated
	 */
	void setDistanceUnit(DistanceUnit value);

} // ObstacleDistanceGetter
