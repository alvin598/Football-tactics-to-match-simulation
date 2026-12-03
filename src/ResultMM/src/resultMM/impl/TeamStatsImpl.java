/**
 */
package resultMM.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import resultMM.ResultMMPackage;
import resultMM.TeamStats;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Team Stats</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link resultMM.impl.TeamStatsImpl#getTeamName <em>Team Name</em>}</li>
 *   <li>{@link resultMM.impl.TeamStatsImpl#getAvgGoals <em>Avg Goals</em>}</li>
 *   <li>{@link resultMM.impl.TeamStatsImpl#getAvgShots <em>Avg Shots</em>}</li>
 *   <li>{@link resultMM.impl.TeamStatsImpl#getAvgPasses <em>Avg Passes</em>}</li>
 *   <li>{@link resultMM.impl.TeamStatsImpl#getPossession <em>Possession</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TeamStatsImpl extends MinimalEObjectImpl.Container implements TeamStats {
	/**
	 * The default value of the '{@link #getTeamName() <em>Team Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTeamName()
	 * @generated
	 * @ordered
	 */
	protected static final String TEAM_NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTeamName() <em>Team Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTeamName()
	 * @generated
	 * @ordered
	 */
	protected String teamName = TEAM_NAME_EDEFAULT;

	/**
	 * The default value of the '{@link #getAvgGoals() <em>Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAvgGoals()
	 * @generated
	 * @ordered
	 */
	protected static final double AVG_GOALS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAvgGoals() <em>Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAvgGoals()
	 * @generated
	 * @ordered
	 */
	protected double avgGoals = AVG_GOALS_EDEFAULT;

	/**
	 * The default value of the '{@link #getAvgShots() <em>Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAvgShots()
	 * @generated
	 * @ordered
	 */
	protected static final double AVG_SHOTS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAvgShots() <em>Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAvgShots()
	 * @generated
	 * @ordered
	 */
	protected double avgShots = AVG_SHOTS_EDEFAULT;

	/**
	 * The default value of the '{@link #getAvgPasses() <em>Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAvgPasses()
	 * @generated
	 * @ordered
	 */
	protected static final double AVG_PASSES_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAvgPasses() <em>Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAvgPasses()
	 * @generated
	 * @ordered
	 */
	protected double avgPasses = AVG_PASSES_EDEFAULT;

	/**
	 * The default value of the '{@link #getPossession() <em>Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPossession()
	 * @generated
	 * @ordered
	 */
	protected static final double POSSESSION_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPossession() <em>Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPossession()
	 * @generated
	 * @ordered
	 */
	protected double possession = POSSESSION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TeamStatsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultMMPackage.Literals.TEAM_STATS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTeamName() {
		return teamName;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTeamName(String newTeamName) {
		String oldTeamName = teamName;
		teamName = newTeamName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.TEAM_STATS__TEAM_NAME, oldTeamName,
					teamName));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAvgGoals() {
		return avgGoals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAvgGoals(double newAvgGoals) {
		double oldAvgGoals = avgGoals;
		avgGoals = newAvgGoals;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.TEAM_STATS__AVG_GOALS, oldAvgGoals,
					avgGoals));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAvgShots() {
		return avgShots;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAvgShots(double newAvgShots) {
		double oldAvgShots = avgShots;
		avgShots = newAvgShots;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.TEAM_STATS__AVG_SHOTS, oldAvgShots,
					avgShots));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAvgPasses() {
		return avgPasses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAvgPasses(double newAvgPasses) {
		double oldAvgPasses = avgPasses;
		avgPasses = newAvgPasses;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.TEAM_STATS__AVG_PASSES, oldAvgPasses,
					avgPasses));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPossession() {
		return possession;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPossession(double newPossession) {
		double oldPossession = possession;
		possession = newPossession;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.TEAM_STATS__POSSESSION, oldPossession,
					possession));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case ResultMMPackage.TEAM_STATS__TEAM_NAME:
			return getTeamName();
		case ResultMMPackage.TEAM_STATS__AVG_GOALS:
			return getAvgGoals();
		case ResultMMPackage.TEAM_STATS__AVG_SHOTS:
			return getAvgShots();
		case ResultMMPackage.TEAM_STATS__AVG_PASSES:
			return getAvgPasses();
		case ResultMMPackage.TEAM_STATS__POSSESSION:
			return getPossession();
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
		case ResultMMPackage.TEAM_STATS__TEAM_NAME:
			setTeamName((String) newValue);
			return;
		case ResultMMPackage.TEAM_STATS__AVG_GOALS:
			setAvgGoals((Double) newValue);
			return;
		case ResultMMPackage.TEAM_STATS__AVG_SHOTS:
			setAvgShots((Double) newValue);
			return;
		case ResultMMPackage.TEAM_STATS__AVG_PASSES:
			setAvgPasses((Double) newValue);
			return;
		case ResultMMPackage.TEAM_STATS__POSSESSION:
			setPossession((Double) newValue);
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
		case ResultMMPackage.TEAM_STATS__TEAM_NAME:
			setTeamName(TEAM_NAME_EDEFAULT);
			return;
		case ResultMMPackage.TEAM_STATS__AVG_GOALS:
			setAvgGoals(AVG_GOALS_EDEFAULT);
			return;
		case ResultMMPackage.TEAM_STATS__AVG_SHOTS:
			setAvgShots(AVG_SHOTS_EDEFAULT);
			return;
		case ResultMMPackage.TEAM_STATS__AVG_PASSES:
			setAvgPasses(AVG_PASSES_EDEFAULT);
			return;
		case ResultMMPackage.TEAM_STATS__POSSESSION:
			setPossession(POSSESSION_EDEFAULT);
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
		case ResultMMPackage.TEAM_STATS__TEAM_NAME:
			return TEAM_NAME_EDEFAULT == null ? teamName != null : !TEAM_NAME_EDEFAULT.equals(teamName);
		case ResultMMPackage.TEAM_STATS__AVG_GOALS:
			return avgGoals != AVG_GOALS_EDEFAULT;
		case ResultMMPackage.TEAM_STATS__AVG_SHOTS:
			return avgShots != AVG_SHOTS_EDEFAULT;
		case ResultMMPackage.TEAM_STATS__AVG_PASSES:
			return avgPasses != AVG_PASSES_EDEFAULT;
		case ResultMMPackage.TEAM_STATS__POSSESSION:
			return possession != POSSESSION_EDEFAULT;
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
		result.append(" (teamName: ");
		result.append(teamName);
		result.append(", avgGoals: ");
		result.append(avgGoals);
		result.append(", avgShots: ");
		result.append(avgShots);
		result.append(", avgPasses: ");
		result.append(avgPasses);
		result.append(", possession: ");
		result.append(possession);
		result.append(')');
		return result.toString();
	}

} //TeamStatsImpl
