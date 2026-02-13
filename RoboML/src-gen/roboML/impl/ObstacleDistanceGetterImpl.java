/**
 */
package roboML.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import roboML.DistanceUnit;
import roboML.ObstacleDistanceGetter;
import roboML.RoboMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Obstacle Distance Getter</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.ObstacleDistanceGetterImpl#getDistanceUnit <em>Distance Unit</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ObstacleDistanceGetterImpl extends SensorExprImpl implements ObstacleDistanceGetter {
	/**
	 * The cached value of the '{@link #getDistanceUnit() <em>Distance Unit</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDistanceUnit()
	 * @generated
	 * @ordered
	 */
	protected DistanceUnit distanceUnit;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ObstacleDistanceGetterImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.OBSTACLE_DISTANCE_GETTER;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public DistanceUnit getDistanceUnit() {
		return distanceUnit;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetDistanceUnit(DistanceUnit newDistanceUnit, NotificationChain msgs) {
		DistanceUnit oldDistanceUnit = distanceUnit;
		distanceUnit = newDistanceUnit;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT, oldDistanceUnit, newDistanceUnit);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDistanceUnit(DistanceUnit newDistanceUnit) {
		if (newDistanceUnit != distanceUnit) {
			NotificationChain msgs = null;
			if (distanceUnit != null)
				msgs = ((InternalEObject) distanceUnit).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT, null, msgs);
			if (newDistanceUnit != null)
				msgs = ((InternalEObject) newDistanceUnit).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT, null, msgs);
			msgs = basicSetDistanceUnit(newDistanceUnit, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT,
					newDistanceUnit, newDistanceUnit));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT:
			return basicSetDistanceUnit(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT:
			return getDistanceUnit();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT:
			setDistanceUnit((DistanceUnit) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT:
			setDistanceUnit((DistanceUnit) null);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case RoboMLPackage.OBSTACLE_DISTANCE_GETTER__DISTANCE_UNIT:
			return distanceUnit != null;
		}
		return super.eIsSet(featureID);
	}

} //ObstacleDistanceGetterImpl
