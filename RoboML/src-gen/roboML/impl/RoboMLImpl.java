/**
 */
package roboML.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import roboML.EntryFunction;
import roboML.Function;
import roboML.RoboML;
import roboML.RoboMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Robo ML</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.RoboMLImpl#getFunction <em>Function</em>}</li>
 *   <li>{@link roboML.impl.RoboMLImpl#getEntryFunction <em>Entry Function</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RoboMLImpl extends MinimalEObjectImpl.Container implements RoboML {
	/**
	 * The cached value of the '{@link #getFunction() <em>Function</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFunction()
	 * @generated
	 * @ordered
	 */
	protected EList<Function> function;

	/**
	 * The cached value of the '{@link #getEntryFunction() <em>Entry Function</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEntryFunction()
	 * @generated
	 * @ordered
	 */
	protected EntryFunction entryFunction;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RoboMLImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.ROBO_ML;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Function> getFunction() {
		if (function == null) {
			function = new EObjectContainmentEList<Function>(Function.class, this, RoboMLPackage.ROBO_ML__FUNCTION);
		}
		return function;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EntryFunction getEntryFunction() {
		return entryFunction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetEntryFunction(EntryFunction newEntryFunction, NotificationChain msgs) {
		EntryFunction oldEntryFunction = entryFunction;
		entryFunction = newEntryFunction;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.ROBO_ML__ENTRY_FUNCTION, oldEntryFunction, newEntryFunction);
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
	public void setEntryFunction(EntryFunction newEntryFunction) {
		if (newEntryFunction != entryFunction) {
			NotificationChain msgs = null;
			if (entryFunction != null)
				msgs = ((InternalEObject) entryFunction).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.ROBO_ML__ENTRY_FUNCTION, null, msgs);
			if (newEntryFunction != null)
				msgs = ((InternalEObject) newEntryFunction).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.ROBO_ML__ENTRY_FUNCTION, null, msgs);
			msgs = basicSetEntryFunction(newEntryFunction, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.ROBO_ML__ENTRY_FUNCTION,
					newEntryFunction, newEntryFunction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.ROBO_ML__FUNCTION:
			return ((InternalEList<?>) getFunction()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.ROBO_ML__ENTRY_FUNCTION:
			return basicSetEntryFunction(null, msgs);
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
		case RoboMLPackage.ROBO_ML__FUNCTION:
			return getFunction();
		case RoboMLPackage.ROBO_ML__ENTRY_FUNCTION:
			return getEntryFunction();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case RoboMLPackage.ROBO_ML__FUNCTION:
			getFunction().clear();
			getFunction().addAll((Collection<? extends Function>) newValue);
			return;
		case RoboMLPackage.ROBO_ML__ENTRY_FUNCTION:
			setEntryFunction((EntryFunction) newValue);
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
		case RoboMLPackage.ROBO_ML__FUNCTION:
			getFunction().clear();
			return;
		case RoboMLPackage.ROBO_ML__ENTRY_FUNCTION:
			setEntryFunction((EntryFunction) null);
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
		case RoboMLPackage.ROBO_ML__FUNCTION:
			return function != null && !function.isEmpty();
		case RoboMLPackage.ROBO_ML__ENTRY_FUNCTION:
			return entryFunction != null;
		}
		return super.eIsSet(featureID);
	}

} //RoboMLImpl
