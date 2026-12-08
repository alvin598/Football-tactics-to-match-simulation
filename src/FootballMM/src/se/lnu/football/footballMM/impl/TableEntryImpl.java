/**
 */
package se.lnu.football.footballMM.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.TableEntry;
import se.lnu.football.footballMM.Team;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Table Entry</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getTeam <em>Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getPlayed <em>Played</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getWon <em>Won</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getDrawn <em>Drawn</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getLost <em>Lost</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getGoalsFor <em>Goals For</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getGoalsAgainst <em>Goals Against</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.TableEntryImpl#getPoints <em>Points</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TableEntryImpl extends MinimalEObjectImpl.Container implements TableEntry {
	/**
	 * The cached value of the '{@link #getTeam() <em>Team</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTeam()
	 * @generated
	 * @ordered
	 */
	protected Team team;

	/**
	 * The default value of the '{@link #getPlayed() <em>Played</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPlayed()
	 * @generated
	 * @ordered
	 */
	protected static final int PLAYED_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getPlayed() <em>Played</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPlayed()
	 * @generated
	 * @ordered
	 */
	protected int played = PLAYED_EDEFAULT;

	/**
	 * The default value of the '{@link #getWon() <em>Won</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWon()
	 * @generated
	 * @ordered
	 */
	protected static final int WON_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getWon() <em>Won</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getWon()
	 * @generated
	 * @ordered
	 */
	protected int won = WON_EDEFAULT;

	/**
	 * The default value of the '{@link #getDrawn() <em>Drawn</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDrawn()
	 * @generated
	 * @ordered
	 */
	protected static final int DRAWN_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getDrawn() <em>Drawn</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDrawn()
	 * @generated
	 * @ordered
	 */
	protected int drawn = DRAWN_EDEFAULT;

	/**
	 * The default value of the '{@link #getLost() <em>Lost</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLost()
	 * @generated
	 * @ordered
	 */
	protected static final int LOST_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getLost() <em>Lost</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLost()
	 * @generated
	 * @ordered
	 */
	protected int lost = LOST_EDEFAULT;

	/**
	 * The default value of the '{@link #getGoalsFor() <em>Goals For</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGoalsFor()
	 * @generated
	 * @ordered
	 */
	protected static final int GOALS_FOR_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getGoalsFor() <em>Goals For</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGoalsFor()
	 * @generated
	 * @ordered
	 */
	protected int goalsFor = GOALS_FOR_EDEFAULT;

	/**
	 * The default value of the '{@link #getGoalsAgainst() <em>Goals Against</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGoalsAgainst()
	 * @generated
	 * @ordered
	 */
	protected static final int GOALS_AGAINST_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getGoalsAgainst() <em>Goals Against</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGoalsAgainst()
	 * @generated
	 * @ordered
	 */
	protected int goalsAgainst = GOALS_AGAINST_EDEFAULT;

	/**
	 * The default value of the '{@link #getPoints() <em>Points</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoints()
	 * @generated
	 * @ordered
	 */
	protected static final int POINTS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getPoints() <em>Points</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPoints()
	 * @generated
	 * @ordered
	 */
	protected int points = POINTS_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TableEntryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FootballMMPackage.Literals.TABLE_ENTRY;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Team getTeam() {
		if (team != null && team.eIsProxy()) {
			InternalEObject oldTeam = (InternalEObject) team;
			team = (Team) eResolveProxy(oldTeam);
			if (team != oldTeam) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FootballMMPackage.TABLE_ENTRY__TEAM,
							oldTeam, team));
			}
		}
		return team;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Team basicGetTeam() {
		return team;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTeam(Team newTeam) {
		Team oldTeam = team;
		team = newTeam;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__TEAM, oldTeam, team));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getPlayed() {
		return played;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPlayed(int newPlayed) {
		int oldPlayed = played;
		played = newPlayed;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__PLAYED, oldPlayed,
					played));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getWon() {
		return won;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setWon(int newWon) {
		int oldWon = won;
		won = newWon;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__WON, oldWon, won));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getDrawn() {
		return drawn;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDrawn(int newDrawn) {
		int oldDrawn = drawn;
		drawn = newDrawn;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__DRAWN, oldDrawn,
					drawn));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getLost() {
		return lost;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLost(int newLost) {
		int oldLost = lost;
		lost = newLost;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__LOST, oldLost, lost));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getGoalsFor() {
		return goalsFor;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGoalsFor(int newGoalsFor) {
		int oldGoalsFor = goalsFor;
		goalsFor = newGoalsFor;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__GOALS_FOR, oldGoalsFor,
					goalsFor));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getGoalsAgainst() {
		return goalsAgainst;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGoalsAgainst(int newGoalsAgainst) {
		int oldGoalsAgainst = goalsAgainst;
		goalsAgainst = newGoalsAgainst;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__GOALS_AGAINST,
					oldGoalsAgainst, goalsAgainst));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getPoints() {
		return points;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPoints(int newPoints) {
		int oldPoints = points;
		points = newPoints;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.TABLE_ENTRY__POINTS, oldPoints,
					points));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case FootballMMPackage.TABLE_ENTRY__TEAM:
			if (resolve)
				return getTeam();
			return basicGetTeam();
		case FootballMMPackage.TABLE_ENTRY__PLAYED:
			return getPlayed();
		case FootballMMPackage.TABLE_ENTRY__WON:
			return getWon();
		case FootballMMPackage.TABLE_ENTRY__DRAWN:
			return getDrawn();
		case FootballMMPackage.TABLE_ENTRY__LOST:
			return getLost();
		case FootballMMPackage.TABLE_ENTRY__GOALS_FOR:
			return getGoalsFor();
		case FootballMMPackage.TABLE_ENTRY__GOALS_AGAINST:
			return getGoalsAgainst();
		case FootballMMPackage.TABLE_ENTRY__POINTS:
			return getPoints();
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
		case FootballMMPackage.TABLE_ENTRY__TEAM:
			setTeam((Team) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__PLAYED:
			setPlayed((Integer) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__WON:
			setWon((Integer) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__DRAWN:
			setDrawn((Integer) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__LOST:
			setLost((Integer) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__GOALS_FOR:
			setGoalsFor((Integer) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__GOALS_AGAINST:
			setGoalsAgainst((Integer) newValue);
			return;
		case FootballMMPackage.TABLE_ENTRY__POINTS:
			setPoints((Integer) newValue);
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
		case FootballMMPackage.TABLE_ENTRY__TEAM:
			setTeam((Team) null);
			return;
		case FootballMMPackage.TABLE_ENTRY__PLAYED:
			setPlayed(PLAYED_EDEFAULT);
			return;
		case FootballMMPackage.TABLE_ENTRY__WON:
			setWon(WON_EDEFAULT);
			return;
		case FootballMMPackage.TABLE_ENTRY__DRAWN:
			setDrawn(DRAWN_EDEFAULT);
			return;
		case FootballMMPackage.TABLE_ENTRY__LOST:
			setLost(LOST_EDEFAULT);
			return;
		case FootballMMPackage.TABLE_ENTRY__GOALS_FOR:
			setGoalsFor(GOALS_FOR_EDEFAULT);
			return;
		case FootballMMPackage.TABLE_ENTRY__GOALS_AGAINST:
			setGoalsAgainst(GOALS_AGAINST_EDEFAULT);
			return;
		case FootballMMPackage.TABLE_ENTRY__POINTS:
			setPoints(POINTS_EDEFAULT);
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
		case FootballMMPackage.TABLE_ENTRY__TEAM:
			return team != null;
		case FootballMMPackage.TABLE_ENTRY__PLAYED:
			return played != PLAYED_EDEFAULT;
		case FootballMMPackage.TABLE_ENTRY__WON:
			return won != WON_EDEFAULT;
		case FootballMMPackage.TABLE_ENTRY__DRAWN:
			return drawn != DRAWN_EDEFAULT;
		case FootballMMPackage.TABLE_ENTRY__LOST:
			return lost != LOST_EDEFAULT;
		case FootballMMPackage.TABLE_ENTRY__GOALS_FOR:
			return goalsFor != GOALS_FOR_EDEFAULT;
		case FootballMMPackage.TABLE_ENTRY__GOALS_AGAINST:
			return goalsAgainst != GOALS_AGAINST_EDEFAULT;
		case FootballMMPackage.TABLE_ENTRY__POINTS:
			return points != POINTS_EDEFAULT;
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
		result.append(" (played: ");
		result.append(played);
		result.append(", won: ");
		result.append(won);
		result.append(", drawn: ");
		result.append(drawn);
		result.append(", lost: ");
		result.append(lost);
		result.append(", goalsFor: ");
		result.append(goalsFor);
		result.append(", goalsAgainst: ");
		result.append(goalsAgainst);
		result.append(", points: ");
		result.append(points);
		result.append(')');
		return result.toString();
	}

} //TableEntryImpl
