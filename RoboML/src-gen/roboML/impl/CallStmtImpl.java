/**
 */
package roboML.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import roboML.CallStmt;
import roboML.FuncCall;
import roboML.RoboMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Call Stmt</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.CallStmtImpl#getFuncCall <em>Func Call</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CallStmtImpl extends StatementImpl implements CallStmt {
	/**
	 * The cached value of the '{@link #getFuncCall() <em>Func Call</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFuncCall()
	 * @generated
	 * @ordered
	 */
	protected FuncCall funcCall;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CallStmtImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.CALL_STMT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FuncCall getFuncCall() {
		return funcCall;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetFuncCall(FuncCall newFuncCall, NotificationChain msgs) {
		FuncCall oldFuncCall = funcCall;
		funcCall = newFuncCall;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.CALL_STMT__FUNC_CALL, oldFuncCall, newFuncCall);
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
	public void setFuncCall(FuncCall newFuncCall) {
		if (newFuncCall != funcCall) {
			NotificationChain msgs = null;
			if (funcCall != null)
				msgs = ((InternalEObject) funcCall).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.CALL_STMT__FUNC_CALL, null, msgs);
			if (newFuncCall != null)
				msgs = ((InternalEObject) newFuncCall).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.CALL_STMT__FUNC_CALL, null, msgs);
			msgs = basicSetFuncCall(newFuncCall, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.CALL_STMT__FUNC_CALL, newFuncCall,
					newFuncCall));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.CALL_STMT__FUNC_CALL:
			return basicSetFuncCall(null, msgs);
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
		case RoboMLPackage.CALL_STMT__FUNC_CALL:
			return getFuncCall();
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
		case RoboMLPackage.CALL_STMT__FUNC_CALL:
			setFuncCall((FuncCall) newValue);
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
		case RoboMLPackage.CALL_STMT__FUNC_CALL:
			setFuncCall((FuncCall) null);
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
		case RoboMLPackage.CALL_STMT__FUNC_CALL:
			return funcCall != null;
		}
		return super.eIsSet(featureID);
	}

} //CallStmtImpl
