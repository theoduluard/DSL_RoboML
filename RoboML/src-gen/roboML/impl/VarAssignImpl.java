/**
 */
package roboML.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import roboML.Expression;
import roboML.RoboMLPackage;
import roboML.VarAssign;
import roboML.VarCallExpr;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Var Assign</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.VarAssignImpl#getExpression <em>Expression</em>}</li>
 *   <li>{@link roboML.impl.VarAssignImpl#getVarCallExpr <em>Var Call Expr</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VarAssignImpl extends StatementImpl implements VarAssign {
	/**
	 * The cached value of the '{@link #getExpression() <em>Expression</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getExpression()
	 * @generated
	 * @ordered
	 */
	protected Expression expression;

	/**
	 * The cached value of the '{@link #getVarCallExpr() <em>Var Call Expr</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVarCallExpr()
	 * @generated
	 * @ordered
	 */
	protected VarCallExpr varCallExpr;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VarAssignImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.VAR_ASSIGN;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Expression getExpression() {
		return expression;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetExpression(Expression newExpression, NotificationChain msgs) {
		Expression oldExpression = expression;
		expression = newExpression;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.VAR_ASSIGN__EXPRESSION, oldExpression, newExpression);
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
	public void setExpression(Expression newExpression) {
		if (newExpression != expression) {
			NotificationChain msgs = null;
			if (expression != null)
				msgs = ((InternalEObject) expression).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.VAR_ASSIGN__EXPRESSION, null, msgs);
			if (newExpression != null)
				msgs = ((InternalEObject) newExpression).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.VAR_ASSIGN__EXPRESSION, null, msgs);
			msgs = basicSetExpression(newExpression, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.VAR_ASSIGN__EXPRESSION, newExpression,
					newExpression));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VarCallExpr getVarCallExpr() {
		return varCallExpr;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetVarCallExpr(VarCallExpr newVarCallExpr, NotificationChain msgs) {
		VarCallExpr oldVarCallExpr = varCallExpr;
		varCallExpr = newVarCallExpr;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR, oldVarCallExpr, newVarCallExpr);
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
	public void setVarCallExpr(VarCallExpr newVarCallExpr) {
		if (newVarCallExpr != varCallExpr) {
			NotificationChain msgs = null;
			if (varCallExpr != null)
				msgs = ((InternalEObject) varCallExpr).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR, null, msgs);
			if (newVarCallExpr != null)
				msgs = ((InternalEObject) newVarCallExpr).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR, null, msgs);
			msgs = basicSetVarCallExpr(newVarCallExpr, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR,
					newVarCallExpr, newVarCallExpr));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.VAR_ASSIGN__EXPRESSION:
			return basicSetExpression(null, msgs);
		case RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR:
			return basicSetVarCallExpr(null, msgs);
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
		case RoboMLPackage.VAR_ASSIGN__EXPRESSION:
			return getExpression();
		case RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR:
			return getVarCallExpr();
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
		case RoboMLPackage.VAR_ASSIGN__EXPRESSION:
			setExpression((Expression) newValue);
			return;
		case RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR:
			setVarCallExpr((VarCallExpr) newValue);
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
		case RoboMLPackage.VAR_ASSIGN__EXPRESSION:
			setExpression((Expression) null);
			return;
		case RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR:
			setVarCallExpr((VarCallExpr) null);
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
		case RoboMLPackage.VAR_ASSIGN__EXPRESSION:
			return expression != null;
		case RoboMLPackage.VAR_ASSIGN__VAR_CALL_EXPR:
			return varCallExpr != null;
		}
		return super.eIsSet(featureID);
	}

} //VarAssignImpl
