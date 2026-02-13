/**
 */
package roboML.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import roboML.If;
import roboML.RoboMLPackage;
import roboML.Statement;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>If</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.IfImpl#getThenBody <em>Then Body</em>}</li>
 *   <li>{@link roboML.impl.IfImpl#getElseBody <em>Else Body</em>}</li>
 * </ul>
 *
 * @generated
 */
public class IfImpl extends ControlStructImpl implements If {
	/**
	 * The cached value of the '{@link #getThenBody() <em>Then Body</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThenBody()
	 * @generated
	 * @ordered
	 */
	protected EList<Statement> thenBody;

	/**
	 * The cached value of the '{@link #getElseBody() <em>Else Body</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getElseBody()
	 * @generated
	 * @ordered
	 */
	protected EList<Statement> elseBody;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected IfImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.IF;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Statement> getThenBody() {
		if (thenBody == null) {
			thenBody = new EObjectContainmentEList<Statement>(Statement.class, this, RoboMLPackage.IF__THEN_BODY);
		}
		return thenBody;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Statement> getElseBody() {
		if (elseBody == null) {
			elseBody = new EObjectContainmentEList<Statement>(Statement.class, this, RoboMLPackage.IF__ELSE_BODY);
		}
		return elseBody;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.IF__THEN_BODY:
			return ((InternalEList<?>) getThenBody()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.IF__ELSE_BODY:
			return ((InternalEList<?>) getElseBody()).basicRemove(otherEnd, msgs);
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
		case RoboMLPackage.IF__THEN_BODY:
			return getThenBody();
		case RoboMLPackage.IF__ELSE_BODY:
			return getElseBody();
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
		case RoboMLPackage.IF__THEN_BODY:
			getThenBody().clear();
			getThenBody().addAll((Collection<? extends Statement>) newValue);
			return;
		case RoboMLPackage.IF__ELSE_BODY:
			getElseBody().clear();
			getElseBody().addAll((Collection<? extends Statement>) newValue);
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
		case RoboMLPackage.IF__THEN_BODY:
			getThenBody().clear();
			return;
		case RoboMLPackage.IF__ELSE_BODY:
			getElseBody().clear();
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
		case RoboMLPackage.IF__THEN_BODY:
			return thenBody != null && !thenBody.isEmpty();
		case RoboMLPackage.IF__ELSE_BODY:
			return elseBody != null && !elseBody.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //IfImpl
