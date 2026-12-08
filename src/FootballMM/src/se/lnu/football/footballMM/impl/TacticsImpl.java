/**
 */
package se.lnu.football.footballMM.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.Formation;
import se.lnu.football.footballMM.PassingStyle;
import se.lnu.football.footballMM.Tactics;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Tactics</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.impl.TacticsImpl#getFormation <em>Formation</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TacticsImpl#getDepth <em>Depth</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TacticsImpl#getPassingStyle <em>Passing Style</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TacticsImpl extends MinimalEObjectImpl.Container implements Tactics {
	/**
	 * The default value of the '{@link #getFormation() <em>Formation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormation()
	 * @generated
	 * @ordered
	 */
	protected static final Formation FORMATION_EDEFAULT = Formation.F442;

	/**
	 * The cached value of the '{@link #getFormation() <em>Formation</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormation()
	 * @generated
	 * @ordered
	 */
	protected Formation formation = FORMATION_EDEFAULT;

	/**
	 * The default value of the '{@link #getDepth() <em>Depth</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDepth()
	 * @generated
	 * @ordered
	 */
	protected static final int DEPTH_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDepth() <em>Depth</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDepth()
	 * @generated
	 * @ordered
	 */
	protected int depth = DEPTH_EDEFAULT;

	/**
	 * The default value of the '{@link #getPassingStyle() <em>Passing Style</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPassingStyle()
	 * @generated
	 * @ordered
	 */
	protected static final PassingStyle PASSING_STYLE_EDEFAULT = PassingStyle.LONGBALLS;

	/**
	 * The cached value of the '{@link #getPassingStyle() <em>Passing Style</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPassingStyle()
	 * @generated
	 * @ordered
	 */
	protected PassingStyle passingStyle = PASSING_STYLE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TacticsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FootballMMPackage.Literals.TACTICS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Formation getFormation() {
		return formation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFormation(Formation newFormation) {
		Formation oldFormation = formation;
		formation = newFormation == null ? FORMATION_EDEFAULT : newFormation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TACTICS__FORMATION, oldFormation,
					formation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDepth() {
		return depth;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDepth(int newDepth) {
		int oldDepth = depth;
		depth = newDepth;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TACTICS__DEPTH, oldDepth, depth));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public PassingStyle getPassingStyle() {
		return passingStyle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPassingStyle(PassingStyle newPassingStyle) {
		PassingStyle oldPassingStyle = passingStyle;
		passingStyle = newPassingStyle == null ? PASSING_STYLE_EDEFAULT : newPassingStyle;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TACTICS__PASSING_STYLE,
					oldPassingStyle, passingStyle));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case FootballMMPackage.TACTICS__FORMATION:
			return getFormation();
		case FootballMMPackage.TACTICS__DEPTH:
			return getDepth();
		case FootballMMPackage.TACTICS__PASSING_STYLE:
			return getPassingStyle();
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
		case FootballMMPackage.TACTICS__FORMATION:
			setFormation((Formation) newValue);
			return;
		case FootballMMPackage.TACTICS__DEPTH:
			setDepth((Integer) newValue);
			return;
		case FootballMMPackage.TACTICS__PASSING_STYLE:
			setPassingStyle((PassingStyle) newValue);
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
		case FootballMMPackage.TACTICS__FORMATION:
			setFormation(FORMATION_EDEFAULT);
			return;
		case FootballMMPackage.TACTICS__DEPTH:
			setDepth(DEPTH_EDEFAULT);
			return;
		case FootballMMPackage.TACTICS__PASSING_STYLE:
			setPassingStyle(PASSING_STYLE_EDEFAULT);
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
		case FootballMMPackage.TACTICS__FORMATION:
			return formation != FORMATION_EDEFAULT;
		case FootballMMPackage.TACTICS__DEPTH:
			return depth != DEPTH_EDEFAULT;
		case FootballMMPackage.TACTICS__PASSING_STYLE:
			return passingStyle != PASSING_STYLE_EDEFAULT;
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (formation: ");
		result.append(formation);
		result.append(", depth: ");
		result.append(depth);
		result.append(", passingStyle: ");
		result.append(passingStyle);
		result.append(')');
		return result.toString();
	}

} //TacticsImpl
