/**
 */
package roboML.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

import roboML.RoboMLFactory;
import roboML.RoboMLPackage;
import roboML.VarDecl;

/**
 * This is the item provider adapter for a {@link roboML.VarDecl} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class VarDeclItemProvider extends StatementItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VarDeclItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addNamePropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Name feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addNamePropertyDescriptor(Object object) {
		itemPropertyDescriptors
				.add(createItemPropertyDescriptor(((ComposeableAdapterFactory) adapterFactory).getRootAdapterFactory(),
						getResourceLocator(), getString("_UI_VarDecl_name_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_VarDecl_name_feature", "_UI_VarDecl_type"),
						RoboMLPackage.Literals.VAR_DECL__NAME, true, false, false,
						ItemPropertyDescriptor.GENERIC_VALUE_IMAGE, null, null));
	}

	/**
	 * This specifies how to implement {@link #getChildren} and is used to deduce an appropriate feature for an
	 * {@link org.eclipse.emf.edit.command.AddCommand}, {@link org.eclipse.emf.edit.command.RemoveCommand} or
	 * {@link org.eclipse.emf.edit.command.MoveCommand} in {@link #createCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Collection<? extends EStructuralFeature> getChildrenFeatures(Object object) {
		if (childrenFeatures == null) {
			super.getChildrenFeatures(object);
			childrenFeatures.add(RoboMLPackage.Literals.VAR_DECL__DATATYPE);
			childrenFeatures.add(RoboMLPackage.Literals.VAR_DECL__EXPRESSION);
		}
		return childrenFeatures;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EStructuralFeature getChildFeature(Object object, Object child) {
		// Check the type of the specified child object and return the proper feature to use for
		// adding (see {@link AddCommand}) it as a child.

		return super.getChildFeature(object, child);
	}

	/**
	 * This returns VarDecl.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/VarDecl"));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean shouldComposeCreationImage() {
		return true;
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		String label = ((VarDecl) object).getName();
		return label == null || label.length() == 0 ? getString("_UI_VarDecl_type")
				: getString("_UI_VarDecl_type") + " " + label;
	}

	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(VarDecl.class)) {
		case RoboMLPackage.VAR_DECL__NAME:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case RoboMLPackage.VAR_DECL__DATATYPE:
		case RoboMLPackage.VAR_DECL__EXPRESSION:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
			return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__DATATYPE,
				RoboMLFactory.eINSTANCE.createNumberType()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__DATATYPE,
				RoboMLFactory.eINSTANCE.createBooleanType()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createFuncCall()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createVarCallExpr()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createBooleanConst()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createOrOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createAndOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createEqualOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createDiffOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createSupOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createInfOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createNumberConst()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createObstacleDistanceGetter()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createTimeGetter()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createPlusOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createMinusOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createDivOp()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.VAR_DECL__EXPRESSION,
				RoboMLFactory.eINSTANCE.createMultOp()));
	}

}
