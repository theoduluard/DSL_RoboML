/**
 */
package roboML.provider;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IEditingDomainItemProvider;
import org.eclipse.emf.edit.provider.IItemLabelProvider;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.IItemPropertySource;
import org.eclipse.emf.edit.provider.IStructuredItemContentProvider;
import org.eclipse.emf.edit.provider.ITreeItemContentProvider;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemProviderAdapter;
import org.eclipse.emf.edit.provider.ViewerNotification;

import roboML.Function;
import roboML.RoboMLFactory;
import roboML.RoboMLPackage;

/**
 * This is the item provider adapter for a {@link roboML.Function} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class FunctionItemProvider extends ItemProviderAdapter implements IEditingDomainItemProvider,
		IStructuredItemContentProvider, ITreeItemContentProvider, IItemLabelProvider, IItemPropertySource {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public FunctionItemProvider(AdapterFactory adapterFactory) {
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
						getResourceLocator(), getString("_UI_Function_name_feature"),
						getString("_UI_PropertyDescriptor_description", "_UI_Function_name_feature",
								"_UI_Function_type"),
						RoboMLPackage.Literals.FUNCTION__NAME, true, false, false,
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
			childrenFeatures.add(RoboMLPackage.Literals.FUNCTION__PARAMETER);
			childrenFeatures.add(RoboMLPackage.Literals.FUNCTION__STATEMENT);
			childrenFeatures.add(RoboMLPackage.Literals.FUNCTION__TYPE);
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
	 * This returns Function.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/Function"));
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
		String label = ((Function) object).getName();
		return label == null || label.length() == 0 ? getString("_UI_Function_type")
				: getString("_UI_Function_type") + " " + label;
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

		switch (notification.getFeatureID(Function.class)) {
		case RoboMLPackage.FUNCTION__NAME:
			fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
			return;
		case RoboMLPackage.FUNCTION__PARAMETER:
		case RoboMLPackage.FUNCTION__STATEMENT:
		case RoboMLPackage.FUNCTION__TYPE:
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

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__PARAMETER,
				RoboMLFactory.eINSTANCE.createParameter()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createReturn()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createVarDecl()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createVarAssign()));

		newChildDescriptors.add(
				createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT, RoboMLFactory.eINSTANCE.createIf()));

		newChildDescriptors.add(
				createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT, RoboMLFactory.eINSTANCE.createLoop()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createSpeedSetter()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createUnclock()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createClock()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createRight()));

		newChildDescriptors.add(
				createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT, RoboMLFactory.eINSTANCE.createLeft()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createForward()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createBackward()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__STATEMENT,
				RoboMLFactory.eINSTANCE.createCallStmt()));

		newChildDescriptors.add(
				createChildParameter(RoboMLPackage.Literals.FUNCTION__TYPE, RoboMLFactory.eINSTANCE.createVoidType()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__TYPE,
				RoboMLFactory.eINSTANCE.createNumberType()));

		newChildDescriptors.add(createChildParameter(RoboMLPackage.Literals.FUNCTION__TYPE,
				RoboMLFactory.eINSTANCE.createBooleanType()));
	}

	/**
	 * Return the resource locator for this item provider's resources.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return RoboMLEditPlugin.INSTANCE;
	}

}
