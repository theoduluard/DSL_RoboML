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

import roboML.EntryFunc;
import roboML.RoboMLPackage;
import roboML.Statement;
import roboML.VoidType;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Entry Func</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.EntryFuncImpl#getStatement <em>Statement</em>}</li>
 *   <li>{@link roboML.impl.EntryFuncImpl#getVoidtype <em>Voidtype</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EntryFuncImpl extends MinimalEObjectImpl.Container implements EntryFunc {
	/**
	 * The cached value of the '{@link #getStatement() <em>Statement</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatement()
	 * @generated
	 * @ordered
	 */
	protected EList<Statement> statement;

	/**
	 * The cached value of the '{@link #getVoidtype() <em>Voidtype</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVoidtype()
	 * @generated
	 * @ordered
	 */
	protected VoidType voidtype;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EntryFuncImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.ENTRY_FUNC;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Statement> getStatement() {
		if (statement == null) {
			statement = new EObjectContainmentEList<Statement>(Statement.class, this,
					RoboMLPackage.ENTRY_FUNC__STATEMENT);
		}
		return statement;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VoidType getVoidtype() {
		return voidtype;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetVoidtype(VoidType newVoidtype, NotificationChain msgs) {
		VoidType oldVoidtype = voidtype;
		voidtype = newVoidtype;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.ENTRY_FUNC__VOIDTYPE, oldVoidtype, newVoidtype);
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
	public void setVoidtype(VoidType newVoidtype) {
		if (newVoidtype != voidtype) {
			NotificationChain msgs = null;
			if (voidtype != null)
				msgs = ((InternalEObject) voidtype).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.ENTRY_FUNC__VOIDTYPE, null, msgs);
			if (newVoidtype != null)
				msgs = ((InternalEObject) newVoidtype).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.ENTRY_FUNC__VOIDTYPE, null, msgs);
			msgs = basicSetVoidtype(newVoidtype, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.ENTRY_FUNC__VOIDTYPE, newVoidtype,
					newVoidtype));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.ENTRY_FUNC__STATEMENT:
			return ((InternalEList<?>) getStatement()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.ENTRY_FUNC__VOIDTYPE:
			return basicSetVoidtype(null, msgs);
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
		case RoboMLPackage.ENTRY_FUNC__STATEMENT:
			return getStatement();
		case RoboMLPackage.ENTRY_FUNC__VOIDTYPE:
			return getVoidtype();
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
		case RoboMLPackage.ENTRY_FUNC__STATEMENT:
			getStatement().clear();
			getStatement().addAll((Collection<? extends Statement>) newValue);
			return;
		case RoboMLPackage.ENTRY_FUNC__VOIDTYPE:
			setVoidtype((VoidType) newValue);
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
		case RoboMLPackage.ENTRY_FUNC__STATEMENT:
			getStatement().clear();
			return;
		case RoboMLPackage.ENTRY_FUNC__VOIDTYPE:
			setVoidtype((VoidType) null);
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
		case RoboMLPackage.ENTRY_FUNC__STATEMENT:
			return statement != null && !statement.isEmpty();
		case RoboMLPackage.ENTRY_FUNC__VOIDTYPE:
			return voidtype != null;
		}
		return super.eIsSet(featureID);
	}

} //EntryFuncImpl
