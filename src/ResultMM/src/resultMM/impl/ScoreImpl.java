/**
 */
package resultMM.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import resultMM.ResultMMPackage;
import resultMM.Score;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Score</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link resultMM.impl.ScoreImpl#getHomeGoals <em>Home Goals</em>}</li>
 *   <li>{@link resultMM.impl.ScoreImpl#getAwayGoals <em>Away Goals</em>}</li>
 *   <li>{@link resultMM.impl.ScoreImpl#getFrequency <em>Frequency</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ScoreImpl extends MinimalEObjectImpl.Container implements Score {
	/**
	 * The default value of the '{@link #getHomeGoals() <em>Home Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeGoals()
	 * @generated
	 * @ordered
	 */
	protected static final int HOME_GOALS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getHomeGoals() <em>Home Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeGoals()
	 * @generated
	 * @ordered
	 */
	protected int homeGoals = HOME_GOALS_EDEFAULT;

	/**
	 * The default value of the '{@link #getAwayGoals() <em>Away Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayGoals()
	 * @generated
	 * @ordered
	 */
	protected static final int AWAY_GOALS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getAwayGoals() <em>Away Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayGoals()
	 * @generated
	 * @ordered
	 */
	protected int awayGoals = AWAY_GOALS_EDEFAULT;

	/**
	 * The default value of the '{@link #getFrequency() <em>Frequency</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFrequency()
	 * @generated
	 * @ordered
	 */
	protected static final double FREQUENCY_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getFrequency() <em>Frequency</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFrequency()
	 * @generated
	 * @ordered
	 */
	protected double frequency = FREQUENCY_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ScoreImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultMMPackage.Literals.SCORE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getHomeGoals() {
		return homeGoals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomeGoals(int newHomeGoals) {
		int oldHomeGoals = homeGoals;
		homeGoals = newHomeGoals;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.SCORE__HOME_GOALS, oldHomeGoals,
					homeGoals));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getAwayGoals() {
		return awayGoals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayGoals(int newAwayGoals) {
		int oldAwayGoals = awayGoals;
		awayGoals = newAwayGoals;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.SCORE__AWAY_GOALS, oldAwayGoals,
					awayGoals));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getFrequency() {
		return frequency;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFrequency(double newFrequency) {
		double oldFrequency = frequency;
		frequency = newFrequency;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.SCORE__FREQUENCY, oldFrequency,
					frequency));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ResultMMPackage.SCORE__HOME_GOALS:
			return getHomeGoals();
		case ResultMMPackage.SCORE__AWAY_GOALS:
			return getAwayGoals();
		case ResultMMPackage.SCORE__FREQUENCY:
			return getFrequency();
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
		case ResultMMPackage.SCORE__HOME_GOALS:
			setHomeGoals((Integer) newValue);
			return;
		case ResultMMPackage.SCORE__AWAY_GOALS:
			setAwayGoals((Integer) newValue);
			return;
		case ResultMMPackage.SCORE__FREQUENCY:
			setFrequency((Double) newValue);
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
		case ResultMMPackage.SCORE__HOME_GOALS:
			setHomeGoals(HOME_GOALS_EDEFAULT);
			return;
		case ResultMMPackage.SCORE__AWAY_GOALS:
			setAwayGoals(AWAY_GOALS_EDEFAULT);
			return;
		case ResultMMPackage.SCORE__FREQUENCY:
			setFrequency(FREQUENCY_EDEFAULT);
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
		case ResultMMPackage.SCORE__HOME_GOALS:
			return homeGoals != HOME_GOALS_EDEFAULT;
		case ResultMMPackage.SCORE__AWAY_GOALS:
			return awayGoals != AWAY_GOALS_EDEFAULT;
		case ResultMMPackage.SCORE__FREQUENCY:
			return frequency != FREQUENCY_EDEFAULT;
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
		result.append(" (homeGoals: ");
		result.append(homeGoals);
		result.append(", awayGoals: ");
		result.append(awayGoals);
		result.append(", frequency: ");
		result.append(frequency);
		result.append(')');
		return result.toString();
	}

} //ScoreImpl
