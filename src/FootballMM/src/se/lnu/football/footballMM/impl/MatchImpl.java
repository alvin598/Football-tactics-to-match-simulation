/**
 */
package se.lnu.football.footballMM.impl;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.Match;
import se.lnu.football.footballMM.Team;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Match</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getMatchId <em>Match Id</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getRound <em>Round</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomeTeam <em>Home Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayTeam <em>Away Team</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#isIsPlayed <em>Is Played</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomeGoals <em>Home Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayGoals <em>Away Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomeWinRate <em>Home Win Rate</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getDrawRate <em>Draw Rate</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayWinRate <em>Away Win Rate</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAvgGoals <em>Avg Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAvgShots <em>Avg Shots</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAvgPasses <em>Avg Passes</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomeAvgGoals <em>Home Avg Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomeAvgShots <em>Home Avg Shots</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomeAvgPasses <em>Home Avg Passes</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getHomePossession <em>Home Possession</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayAvgGoals <em>Away Avg Goals</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayAvgShots <em>Away Avg Shots</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayAvgPasses <em>Away Avg Passes</em>}</li>
 *   <li>{@link se.lnu.football.footballMM.impl.MatchImpl#getAwayPossession <em>Away Possession</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MatchImpl extends MinimalEObjectImpl.Container implements Match {
	/**
	 * The default value of the '{@link #getMatchId() <em>Match Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMatchId()
	 * @generated
	 * @ordered
	 */
	protected static final int MATCH_ID_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getMatchId() <em>Match Id</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMatchId()
	 * @generated
	 * @ordered
	 */
	protected int matchId = MATCH_ID_EDEFAULT;

	/**
	 * The default value of the '{@link #getRound() <em>Round</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRound()
	 * @generated
	 * @ordered
	 */
	protected static final int ROUND_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getRound() <em>Round</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRound()
	 * @generated
	 * @ordered
	 */
	protected int round = ROUND_EDEFAULT;

	/**
	 * The cached value of the '{@link #getHomeTeam() <em>Home Team</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeTeam()
	 * @generated
	 * @ordered
	 */
	protected Team homeTeam;

	/**
	 * The cached value of the '{@link #getAwayTeam() <em>Away Team</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayTeam()
	 * @generated
	 * @ordered
	 */
	protected Team awayTeam;

	/**
	 * The default value of the '{@link #isIsPlayed() <em>Is Played</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isIsPlayed()
	 * @generated
	 * @ordered
	 */
	protected static final boolean IS_PLAYED_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isIsPlayed() <em>Is Played</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isIsPlayed()
	 * @generated
	 * @ordered
	 */
	protected boolean isPlayed = IS_PLAYED_EDEFAULT;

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
	 * The default value of the '{@link #getHomeWinRate() <em>Home Win Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeWinRate()
	 * @generated
	 * @ordered
	 */
	protected static final double HOME_WIN_RATE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getHomeWinRate() <em>Home Win Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeWinRate()
	 * @generated
	 * @ordered
	 */
	protected double homeWinRate = HOME_WIN_RATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getDrawRate() <em>Draw Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDrawRate()
	 * @generated
	 * @ordered
	 */
	protected static final double DRAW_RATE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getDrawRate() <em>Draw Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getDrawRate()
	 * @generated
	 * @ordered
	 */
	protected double drawRate = DRAW_RATE_EDEFAULT;

	/**
	 * The default value of the '{@link #getAwayWinRate() <em>Away Win Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayWinRate()
	 * @generated
	 * @ordered
	 */
	protected static final double AWAY_WIN_RATE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAwayWinRate() <em>Away Win Rate</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayWinRate()
	 * @generated
	 * @ordered
	 */
	protected double awayWinRate = AWAY_WIN_RATE_EDEFAULT;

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
	 * The default value of the '{@link #getHomeAvgGoals() <em>Home Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeAvgGoals()
	 * @generated
	 * @ordered
	 */
	protected static final double HOME_AVG_GOALS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getHomeAvgGoals() <em>Home Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeAvgGoals()
	 * @generated
	 * @ordered
	 */
	protected double homeAvgGoals = HOME_AVG_GOALS_EDEFAULT;

	/**
	 * The default value of the '{@link #getHomeAvgShots() <em>Home Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeAvgShots()
	 * @generated
	 * @ordered
	 */
	protected static final double HOME_AVG_SHOTS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getHomeAvgShots() <em>Home Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeAvgShots()
	 * @generated
	 * @ordered
	 */
	protected double homeAvgShots = HOME_AVG_SHOTS_EDEFAULT;

	/**
	 * The default value of the '{@link #getHomeAvgPasses() <em>Home Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeAvgPasses()
	 * @generated
	 * @ordered
	 */
	protected static final double HOME_AVG_PASSES_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getHomeAvgPasses() <em>Home Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomeAvgPasses()
	 * @generated
	 * @ordered
	 */
	protected double homeAvgPasses = HOME_AVG_PASSES_EDEFAULT;

	/**
	 * The default value of the '{@link #getHomePossession() <em>Home Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomePossession()
	 * @generated
	 * @ordered
	 */
	protected static final double HOME_POSSESSION_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getHomePossession() <em>Home Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHomePossession()
	 * @generated
	 * @ordered
	 */
	protected double homePossession = HOME_POSSESSION_EDEFAULT;

	/**
	 * The default value of the '{@link #getAwayAvgGoals() <em>Away Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayAvgGoals()
	 * @generated
	 * @ordered
	 */
	protected static final double AWAY_AVG_GOALS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAwayAvgGoals() <em>Away Avg Goals</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayAvgGoals()
	 * @generated
	 * @ordered
	 */
	protected double awayAvgGoals = AWAY_AVG_GOALS_EDEFAULT;

	/**
	 * The default value of the '{@link #getAwayAvgShots() <em>Away Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayAvgShots()
	 * @generated
	 * @ordered
	 */
	protected static final double AWAY_AVG_SHOTS_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAwayAvgShots() <em>Away Avg Shots</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayAvgShots()
	 * @generated
	 * @ordered
	 */
	protected double awayAvgShots = AWAY_AVG_SHOTS_EDEFAULT;

	/**
	 * The default value of the '{@link #getAwayAvgPasses() <em>Away Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayAvgPasses()
	 * @generated
	 * @ordered
	 */
	protected static final double AWAY_AVG_PASSES_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAwayAvgPasses() <em>Away Avg Passes</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayAvgPasses()
	 * @generated
	 * @ordered
	 */
	protected double awayAvgPasses = AWAY_AVG_PASSES_EDEFAULT;

	/**
	 * The default value of the '{@link #getAwayPossession() <em>Away Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayPossession()
	 * @generated
	 * @ordered
	 */
	protected static final double AWAY_POSSESSION_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getAwayPossession() <em>Away Possession</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAwayPossession()
	 * @generated
	 * @ordered
	 */
	protected double awayPossession = AWAY_POSSESSION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MatchImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return FootballMMPackage.Literals.MATCH;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getMatchId() {
		return matchId;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMatchId(int newMatchId) {
		int oldMatchId = matchId;
		matchId = newMatchId;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__MATCH_ID, oldMatchId,
					matchId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getRound() {
		return round;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRound(int newRound) {
		int oldRound = round;
		round = newRound;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__ROUND, oldRound, round));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Team getHomeTeam() {
		if (homeTeam != null && homeTeam.eIsProxy()) {
			InternalEObject oldHomeTeam = (InternalEObject) homeTeam;
			homeTeam = (Team) eResolveProxy(oldHomeTeam);
			if (homeTeam != oldHomeTeam) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FootballMMPackage.MATCH__HOME_TEAM,
							oldHomeTeam, homeTeam));
			}
		}
		return homeTeam;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Team basicGetHomeTeam() {
		return homeTeam;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomeTeam(Team newHomeTeam) {
		Team oldHomeTeam = homeTeam;
		homeTeam = newHomeTeam;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_TEAM, oldHomeTeam,
					homeTeam));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Team getAwayTeam() {
		if (awayTeam != null && awayTeam.eIsProxy()) {
			InternalEObject oldAwayTeam = (InternalEObject) awayTeam;
			awayTeam = (Team) eResolveProxy(oldAwayTeam);
			if (awayTeam != oldAwayTeam) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, FootballMMPackage.MATCH__AWAY_TEAM,
							oldAwayTeam, awayTeam));
			}
		}
		return awayTeam;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Team basicGetAwayTeam() {
		return awayTeam;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayTeam(Team newAwayTeam) {
		Team oldAwayTeam = awayTeam;
		awayTeam = newAwayTeam;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_TEAM, oldAwayTeam,
					awayTeam));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isIsPlayed() {
		return isPlayed;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setIsPlayed(boolean newIsPlayed) {
		boolean oldIsPlayed = isPlayed;
		isPlayed = newIsPlayed;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__IS_PLAYED, oldIsPlayed,
					isPlayed));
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
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_GOALS, oldHomeGoals,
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
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_GOALS, oldAwayGoals,
					awayGoals));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getHomeWinRate() {
		return homeWinRate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomeWinRate(double newHomeWinRate) {
		double oldHomeWinRate = homeWinRate;
		homeWinRate = newHomeWinRate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_WIN_RATE,
					oldHomeWinRate, homeWinRate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getDrawRate() {
		return drawRate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setDrawRate(double newDrawRate) {
		double oldDrawRate = drawRate;
		drawRate = newDrawRate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__DRAW_RATE, oldDrawRate,
					drawRate));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAwayWinRate() {
		return awayWinRate;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayWinRate(double newAwayWinRate) {
		double oldAwayWinRate = awayWinRate;
		awayWinRate = newAwayWinRate;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_WIN_RATE,
					oldAwayWinRate, awayWinRate));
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
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AVG_GOALS, oldAvgGoals,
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
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AVG_SHOTS, oldAvgShots,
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
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AVG_PASSES, oldAvgPasses,
					avgPasses));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getHomeAvgGoals() {
		return homeAvgGoals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomeAvgGoals(double newHomeAvgGoals) {
		double oldHomeAvgGoals = homeAvgGoals;
		homeAvgGoals = newHomeAvgGoals;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_AVG_GOALS,
					oldHomeAvgGoals, homeAvgGoals));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getHomeAvgShots() {
		return homeAvgShots;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomeAvgShots(double newHomeAvgShots) {
		double oldHomeAvgShots = homeAvgShots;
		homeAvgShots = newHomeAvgShots;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_AVG_SHOTS,
					oldHomeAvgShots, homeAvgShots));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getHomeAvgPasses() {
		return homeAvgPasses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomeAvgPasses(double newHomeAvgPasses) {
		double oldHomeAvgPasses = homeAvgPasses;
		homeAvgPasses = newHomeAvgPasses;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_AVG_PASSES,
					oldHomeAvgPasses, homeAvgPasses));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getHomePossession() {
		return homePossession;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setHomePossession(double newHomePossession) {
		double oldHomePossession = homePossession;
		homePossession = newHomePossession;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__HOME_POSSESSION,
					oldHomePossession, homePossession));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAwayAvgGoals() {
		return awayAvgGoals;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayAvgGoals(double newAwayAvgGoals) {
		double oldAwayAvgGoals = awayAvgGoals;
		awayAvgGoals = newAwayAvgGoals;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_AVG_GOALS,
					oldAwayAvgGoals, awayAvgGoals));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAwayAvgShots() {
		return awayAvgShots;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayAvgShots(double newAwayAvgShots) {
		double oldAwayAvgShots = awayAvgShots;
		awayAvgShots = newAwayAvgShots;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_AVG_SHOTS,
					oldAwayAvgShots, awayAvgShots));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAwayAvgPasses() {
		return awayAvgPasses;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayAvgPasses(double newAwayAvgPasses) {
		double oldAwayAvgPasses = awayAvgPasses;
		awayAvgPasses = newAwayAvgPasses;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_AVG_PASSES,
					oldAwayAvgPasses, awayAvgPasses));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getAwayPossession() {
		return awayPossession;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAwayPossession(double newAwayPossession) {
		double oldAwayPossession = awayPossession;
		awayPossession = newAwayPossession;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, FootballMMPackage.MATCH__AWAY_POSSESSION,
					oldAwayPossession, awayPossession));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case FootballMMPackage.MATCH__MATCH_ID:
			return getMatchId();
		case FootballMMPackage.MATCH__ROUND:
			return getRound();
		case FootballMMPackage.MATCH__HOME_TEAM:
			if (resolve)
				return getHomeTeam();
			return basicGetHomeTeam();
		case FootballMMPackage.MATCH__AWAY_TEAM:
			if (resolve)
				return getAwayTeam();
			return basicGetAwayTeam();
		case FootballMMPackage.MATCH__IS_PLAYED:
			return isIsPlayed();
		case FootballMMPackage.MATCH__HOME_GOALS:
			return getHomeGoals();
		case FootballMMPackage.MATCH__AWAY_GOALS:
			return getAwayGoals();
		case FootballMMPackage.MATCH__HOME_WIN_RATE:
			return getHomeWinRate();
		case FootballMMPackage.MATCH__DRAW_RATE:
			return getDrawRate();
		case FootballMMPackage.MATCH__AWAY_WIN_RATE:
			return getAwayWinRate();
		case FootballMMPackage.MATCH__AVG_GOALS:
			return getAvgGoals();
		case FootballMMPackage.MATCH__AVG_SHOTS:
			return getAvgShots();
		case FootballMMPackage.MATCH__AVG_PASSES:
			return getAvgPasses();
		case FootballMMPackage.MATCH__HOME_AVG_GOALS:
			return getHomeAvgGoals();
		case FootballMMPackage.MATCH__HOME_AVG_SHOTS:
			return getHomeAvgShots();
		case FootballMMPackage.MATCH__HOME_AVG_PASSES:
			return getHomeAvgPasses();
		case FootballMMPackage.MATCH__HOME_POSSESSION:
			return getHomePossession();
		case FootballMMPackage.MATCH__AWAY_AVG_GOALS:
			return getAwayAvgGoals();
		case FootballMMPackage.MATCH__AWAY_AVG_SHOTS:
			return getAwayAvgShots();
		case FootballMMPackage.MATCH__AWAY_AVG_PASSES:
			return getAwayAvgPasses();
		case FootballMMPackage.MATCH__AWAY_POSSESSION:
			return getAwayPossession();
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
		case FootballMMPackage.MATCH__MATCH_ID:
			setMatchId((Integer) newValue);
			return;
		case FootballMMPackage.MATCH__ROUND:
			setRound((Integer) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_TEAM:
			setHomeTeam((Team) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_TEAM:
			setAwayTeam((Team) newValue);
			return;
		case FootballMMPackage.MATCH__IS_PLAYED:
			setIsPlayed((Boolean) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_GOALS:
			setHomeGoals((Integer) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_GOALS:
			setAwayGoals((Integer) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_WIN_RATE:
			setHomeWinRate((Double) newValue);
			return;
		case FootballMMPackage.MATCH__DRAW_RATE:
			setDrawRate((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_WIN_RATE:
			setAwayWinRate((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AVG_GOALS:
			setAvgGoals((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AVG_SHOTS:
			setAvgShots((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AVG_PASSES:
			setAvgPasses((Double) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_AVG_GOALS:
			setHomeAvgGoals((Double) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_AVG_SHOTS:
			setHomeAvgShots((Double) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_AVG_PASSES:
			setHomeAvgPasses((Double) newValue);
			return;
		case FootballMMPackage.MATCH__HOME_POSSESSION:
			setHomePossession((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_AVG_GOALS:
			setAwayAvgGoals((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_AVG_SHOTS:
			setAwayAvgShots((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_AVG_PASSES:
			setAwayAvgPasses((Double) newValue);
			return;
		case FootballMMPackage.MATCH__AWAY_POSSESSION:
			setAwayPossession((Double) newValue);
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
		case FootballMMPackage.MATCH__MATCH_ID:
			setMatchId(MATCH_ID_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__ROUND:
			setRound(ROUND_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_TEAM:
			setHomeTeam((Team) null);
			return;
		case FootballMMPackage.MATCH__AWAY_TEAM:
			setAwayTeam((Team) null);
			return;
		case FootballMMPackage.MATCH__IS_PLAYED:
			setIsPlayed(IS_PLAYED_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_GOALS:
			setHomeGoals(HOME_GOALS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AWAY_GOALS:
			setAwayGoals(AWAY_GOALS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_WIN_RATE:
			setHomeWinRate(HOME_WIN_RATE_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__DRAW_RATE:
			setDrawRate(DRAW_RATE_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AWAY_WIN_RATE:
			setAwayWinRate(AWAY_WIN_RATE_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AVG_GOALS:
			setAvgGoals(AVG_GOALS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AVG_SHOTS:
			setAvgShots(AVG_SHOTS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AVG_PASSES:
			setAvgPasses(AVG_PASSES_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_AVG_GOALS:
			setHomeAvgGoals(HOME_AVG_GOALS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_AVG_SHOTS:
			setHomeAvgShots(HOME_AVG_SHOTS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_AVG_PASSES:
			setHomeAvgPasses(HOME_AVG_PASSES_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__HOME_POSSESSION:
			setHomePossession(HOME_POSSESSION_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AWAY_AVG_GOALS:
			setAwayAvgGoals(AWAY_AVG_GOALS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AWAY_AVG_SHOTS:
			setAwayAvgShots(AWAY_AVG_SHOTS_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AWAY_AVG_PASSES:
			setAwayAvgPasses(AWAY_AVG_PASSES_EDEFAULT);
			return;
		case FootballMMPackage.MATCH__AWAY_POSSESSION:
			setAwayPossession(AWAY_POSSESSION_EDEFAULT);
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
		case FootballMMPackage.MATCH__MATCH_ID:
			return matchId != MATCH_ID_EDEFAULT;
		case FootballMMPackage.MATCH__ROUND:
			return round != ROUND_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_TEAM:
			return homeTeam != null;
		case FootballMMPackage.MATCH__AWAY_TEAM:
			return awayTeam != null;
		case FootballMMPackage.MATCH__IS_PLAYED:
			return isPlayed != IS_PLAYED_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_GOALS:
			return homeGoals != HOME_GOALS_EDEFAULT;
		case FootballMMPackage.MATCH__AWAY_GOALS:
			return awayGoals != AWAY_GOALS_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_WIN_RATE:
			return homeWinRate != HOME_WIN_RATE_EDEFAULT;
		case FootballMMPackage.MATCH__DRAW_RATE:
			return drawRate != DRAW_RATE_EDEFAULT;
		case FootballMMPackage.MATCH__AWAY_WIN_RATE:
			return awayWinRate != AWAY_WIN_RATE_EDEFAULT;
		case FootballMMPackage.MATCH__AVG_GOALS:
			return avgGoals != AVG_GOALS_EDEFAULT;
		case FootballMMPackage.MATCH__AVG_SHOTS:
			return avgShots != AVG_SHOTS_EDEFAULT;
		case FootballMMPackage.MATCH__AVG_PASSES:
			return avgPasses != AVG_PASSES_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_AVG_GOALS:
			return homeAvgGoals != HOME_AVG_GOALS_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_AVG_SHOTS:
			return homeAvgShots != HOME_AVG_SHOTS_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_AVG_PASSES:
			return homeAvgPasses != HOME_AVG_PASSES_EDEFAULT;
		case FootballMMPackage.MATCH__HOME_POSSESSION:
			return homePossession != HOME_POSSESSION_EDEFAULT;
		case FootballMMPackage.MATCH__AWAY_AVG_GOALS:
			return awayAvgGoals != AWAY_AVG_GOALS_EDEFAULT;
		case FootballMMPackage.MATCH__AWAY_AVG_SHOTS:
			return awayAvgShots != AWAY_AVG_SHOTS_EDEFAULT;
		case FootballMMPackage.MATCH__AWAY_AVG_PASSES:
			return awayAvgPasses != AWAY_AVG_PASSES_EDEFAULT;
		case FootballMMPackage.MATCH__AWAY_POSSESSION:
			return awayPossession != AWAY_POSSESSION_EDEFAULT;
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
		result.append(" (matchId: ");
		result.append(matchId);
		result.append(", round: ");
		result.append(round);
		result.append(", isPlayed: ");
		result.append(isPlayed);
		result.append(", homeGoals: ");
		result.append(homeGoals);
		result.append(", awayGoals: ");
		result.append(awayGoals);
		result.append(", homeWinRate: ");
		result.append(homeWinRate);
		result.append(", drawRate: ");
		result.append(drawRate);
		result.append(", awayWinRate: ");
		result.append(awayWinRate);
		result.append(", avgGoals: ");
		result.append(avgGoals);
		result.append(", avgShots: ");
		result.append(avgShots);
		result.append(", avgPasses: ");
		result.append(avgPasses);
		result.append(", homeAvgGoals: ");
		result.append(homeAvgGoals);
		result.append(", homeAvgShots: ");
		result.append(homeAvgShots);
		result.append(", homeAvgPasses: ");
		result.append(homeAvgPasses);
		result.append(", homePossession: ");
		result.append(homePossession);
		result.append(", awayAvgGoals: ");
		result.append(awayAvgGoals);
		result.append(", awayAvgShots: ");
		result.append(awayAvgShots);
		result.append(", awayAvgPasses: ");
		result.append(awayAvgPasses);
		result.append(", awayPossession: ");
		result.append(awayPossession);
		result.append(')');
		return result.toString();
	}

} //MatchImpl
