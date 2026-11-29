/**
 */
package resultMM.impl;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import resultMM.Match;
import resultMM.ResultMMPackage;
import resultMM.Score;
import resultMM.TeamStats;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Match</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link resultMM.impl.MatchImpl#getMatchId <em>Match Id</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getNumOfRuns <em>Num Of Runs</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getHomeWinRate <em>Home Win Rate</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getDrawRate <em>Draw Rate</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getAwayWinRate <em>Away Win Rate</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getAvgGoals <em>Avg Goals</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getAvgShots <em>Avg Shots</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getShotConversion <em>Shot Conversion</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getAvgPasses <em>Avg Passes</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getPassCompletion <em>Pass Completion</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getHome <em>Home</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getAway <em>Away</em>}</li>
 *   <li>{@link resultMM.impl.MatchImpl#getMostCommonScore <em>Most Common Score</em>}</li>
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
	 * The default value of the '{@link #getNumOfRuns() <em>Num Of Runs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumOfRuns()
	 * @generated
	 * @ordered
	 */
	protected static final int NUM_OF_RUNS_EDEFAULT = 0;

	/**
	 * The cached value of the '{@link #getNumOfRuns() <em>Num Of Runs</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNumOfRuns()
	 * @generated
	 * @ordered
	 */
	protected int numOfRuns = NUM_OF_RUNS_EDEFAULT;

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
	 * The default value of the '{@link #getShotConversion() <em>Shot Conversion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShotConversion()
	 * @generated
	 * @ordered
	 */
	protected static final double SHOT_CONVERSION_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getShotConversion() <em>Shot Conversion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getShotConversion()
	 * @generated
	 * @ordered
	 */
	protected double shotConversion = SHOT_CONVERSION_EDEFAULT;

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
	 * The default value of the '{@link #getPassCompletion() <em>Pass Completion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPassCompletion()
	 * @generated
	 * @ordered
	 */
	protected static final double PASS_COMPLETION_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getPassCompletion() <em>Pass Completion</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPassCompletion()
	 * @generated
	 * @ordered
	 */
	protected double passCompletion = PASS_COMPLETION_EDEFAULT;

	/**
	 * The cached value of the '{@link #getHome() <em>Home</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getHome()
	 * @generated
	 * @ordered
	 */
	protected TeamStats home;

	/**
	 * The cached value of the '{@link #getAway() <em>Away</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAway()
	 * @generated
	 * @ordered
	 */
	protected TeamStats away;

	/**
	 * The cached value of the '{@link #getMostCommonScore() <em>Most Common Score</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMostCommonScore()
	 * @generated
	 * @ordered
	 */
	protected Score mostCommonScore;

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
		return ResultMMPackage.Literals.MATCH;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__MATCH_ID, oldMatchId,
					matchId));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getNumOfRuns() {
		return numOfRuns;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNumOfRuns(int newNumOfRuns) {
		int oldNumOfRuns = numOfRuns;
		numOfRuns = newNumOfRuns;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__NUM_OF_RUNS, oldNumOfRuns,
					numOfRuns));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__HOME_WIN_RATE, oldHomeWinRate,
					homeWinRate));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__DRAW_RATE, oldDrawRate,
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__AWAY_WIN_RATE, oldAwayWinRate,
					awayWinRate));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__AVG_GOALS, oldAvgGoals,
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__AVG_SHOTS, oldAvgShots,
					avgShots));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getShotConversion() {
		return shotConversion;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setShotConversion(double newShotConversion) {
		double oldShotConversion = shotConversion;
		shotConversion = newShotConversion;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__SHOT_CONVERSION,
					oldShotConversion, shotConversion));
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__AVG_PASSES, oldAvgPasses,
					avgPasses));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getPassCompletion() {
		return passCompletion;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPassCompletion(double newPassCompletion) {
		double oldPassCompletion = passCompletion;
		passCompletion = newPassCompletion;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__PASS_COMPLETION,
					oldPassCompletion, passCompletion));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TeamStats getHome() {
		return home;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetHome(TeamStats newHome, NotificationChain msgs) {
		TeamStats oldHome = home;
		home = newHome;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__HOME,
					oldHome, newHome);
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
	public void setHome(TeamStats newHome) {
		if (newHome != home) {
			NotificationChain msgs = null;
			if (home != null)
				msgs = ((InternalEObject) home).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ResultMMPackage.MATCH__HOME, null, msgs);
			if (newHome != null)
				msgs = ((InternalEObject) newHome).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ResultMMPackage.MATCH__HOME, null, msgs);
			msgs = basicSetHome(newHome, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__HOME, newHome, newHome));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TeamStats getAway() {
		return away;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetAway(TeamStats newAway, NotificationChain msgs) {
		TeamStats oldAway = away;
		away = newAway;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__AWAY,
					oldAway, newAway);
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
	public void setAway(TeamStats newAway) {
		if (newAway != away) {
			NotificationChain msgs = null;
			if (away != null)
				msgs = ((InternalEObject) away).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ResultMMPackage.MATCH__AWAY, null, msgs);
			if (newAway != null)
				msgs = ((InternalEObject) newAway).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ResultMMPackage.MATCH__AWAY, null, msgs);
			msgs = basicSetAway(newAway, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__AWAY, newAway, newAway));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Score getMostCommonScore() {
		return mostCommonScore;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetMostCommonScore(Score newMostCommonScore, NotificationChain msgs) {
		Score oldMostCommonScore = mostCommonScore;
		mostCommonScore = newMostCommonScore;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET,
					ResultMMPackage.MATCH__MOST_COMMON_SCORE, oldMostCommonScore, newMostCommonScore);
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
	public void setMostCommonScore(Score newMostCommonScore) {
		if (newMostCommonScore != mostCommonScore) {
			NotificationChain msgs = null;
			if (mostCommonScore != null)
				msgs = ((InternalEObject) mostCommonScore).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - ResultMMPackage.MATCH__MOST_COMMON_SCORE, null, msgs);
			if (newMostCommonScore != null)
				msgs = ((InternalEObject) newMostCommonScore).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - ResultMMPackage.MATCH__MOST_COMMON_SCORE, null, msgs);
			msgs = basicSetMostCommonScore(newMostCommonScore, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultMMPackage.MATCH__MOST_COMMON_SCORE,
					newMostCommonScore, newMostCommonScore));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case ResultMMPackage.MATCH__HOME:
			return basicSetHome(null, msgs);
		case ResultMMPackage.MATCH__AWAY:
			return basicSetAway(null, msgs);
		case ResultMMPackage.MATCH__MOST_COMMON_SCORE:
			return basicSetMostCommonScore(null, msgs);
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
		case ResultMMPackage.MATCH__MATCH_ID:
			return getMatchId();
		case ResultMMPackage.MATCH__NUM_OF_RUNS:
			return getNumOfRuns();
		case ResultMMPackage.MATCH__HOME_WIN_RATE:
			return getHomeWinRate();
		case ResultMMPackage.MATCH__DRAW_RATE:
			return getDrawRate();
		case ResultMMPackage.MATCH__AWAY_WIN_RATE:
			return getAwayWinRate();
		case ResultMMPackage.MATCH__AVG_GOALS:
			return getAvgGoals();
		case ResultMMPackage.MATCH__AVG_SHOTS:
			return getAvgShots();
		case ResultMMPackage.MATCH__SHOT_CONVERSION:
			return getShotConversion();
		case ResultMMPackage.MATCH__AVG_PASSES:
			return getAvgPasses();
		case ResultMMPackage.MATCH__PASS_COMPLETION:
			return getPassCompletion();
		case ResultMMPackage.MATCH__HOME:
			return getHome();
		case ResultMMPackage.MATCH__AWAY:
			return getAway();
		case ResultMMPackage.MATCH__MOST_COMMON_SCORE:
			return getMostCommonScore();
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
		case ResultMMPackage.MATCH__MATCH_ID:
			setMatchId((Integer) newValue);
			return;
		case ResultMMPackage.MATCH__NUM_OF_RUNS:
			setNumOfRuns((Integer) newValue);
			return;
		case ResultMMPackage.MATCH__HOME_WIN_RATE:
			setHomeWinRate((Double) newValue);
			return;
		case ResultMMPackage.MATCH__DRAW_RATE:
			setDrawRate((Double) newValue);
			return;
		case ResultMMPackage.MATCH__AWAY_WIN_RATE:
			setAwayWinRate((Double) newValue);
			return;
		case ResultMMPackage.MATCH__AVG_GOALS:
			setAvgGoals((Double) newValue);
			return;
		case ResultMMPackage.MATCH__AVG_SHOTS:
			setAvgShots((Double) newValue);
			return;
		case ResultMMPackage.MATCH__SHOT_CONVERSION:
			setShotConversion((Double) newValue);
			return;
		case ResultMMPackage.MATCH__AVG_PASSES:
			setAvgPasses((Double) newValue);
			return;
		case ResultMMPackage.MATCH__PASS_COMPLETION:
			setPassCompletion((Double) newValue);
			return;
		case ResultMMPackage.MATCH__HOME:
			setHome((TeamStats) newValue);
			return;
		case ResultMMPackage.MATCH__AWAY:
			setAway((TeamStats) newValue);
			return;
		case ResultMMPackage.MATCH__MOST_COMMON_SCORE:
			setMostCommonScore((Score) newValue);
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
		case ResultMMPackage.MATCH__MATCH_ID:
			setMatchId(MATCH_ID_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__NUM_OF_RUNS:
			setNumOfRuns(NUM_OF_RUNS_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__HOME_WIN_RATE:
			setHomeWinRate(HOME_WIN_RATE_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__DRAW_RATE:
			setDrawRate(DRAW_RATE_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__AWAY_WIN_RATE:
			setAwayWinRate(AWAY_WIN_RATE_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__AVG_GOALS:
			setAvgGoals(AVG_GOALS_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__AVG_SHOTS:
			setAvgShots(AVG_SHOTS_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__SHOT_CONVERSION:
			setShotConversion(SHOT_CONVERSION_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__AVG_PASSES:
			setAvgPasses(AVG_PASSES_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__PASS_COMPLETION:
			setPassCompletion(PASS_COMPLETION_EDEFAULT);
			return;
		case ResultMMPackage.MATCH__HOME:
			setHome((TeamStats) null);
			return;
		case ResultMMPackage.MATCH__AWAY:
			setAway((TeamStats) null);
			return;
		case ResultMMPackage.MATCH__MOST_COMMON_SCORE:
			setMostCommonScore((Score) null);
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
		case ResultMMPackage.MATCH__MATCH_ID:
			return matchId != MATCH_ID_EDEFAULT;
		case ResultMMPackage.MATCH__NUM_OF_RUNS:
			return numOfRuns != NUM_OF_RUNS_EDEFAULT;
		case ResultMMPackage.MATCH__HOME_WIN_RATE:
			return homeWinRate != HOME_WIN_RATE_EDEFAULT;
		case ResultMMPackage.MATCH__DRAW_RATE:
			return drawRate != DRAW_RATE_EDEFAULT;
		case ResultMMPackage.MATCH__AWAY_WIN_RATE:
			return awayWinRate != AWAY_WIN_RATE_EDEFAULT;
		case ResultMMPackage.MATCH__AVG_GOALS:
			return avgGoals != AVG_GOALS_EDEFAULT;
		case ResultMMPackage.MATCH__AVG_SHOTS:
			return avgShots != AVG_SHOTS_EDEFAULT;
		case ResultMMPackage.MATCH__SHOT_CONVERSION:
			return shotConversion != SHOT_CONVERSION_EDEFAULT;
		case ResultMMPackage.MATCH__AVG_PASSES:
			return avgPasses != AVG_PASSES_EDEFAULT;
		case ResultMMPackage.MATCH__PASS_COMPLETION:
			return passCompletion != PASS_COMPLETION_EDEFAULT;
		case ResultMMPackage.MATCH__HOME:
			return home != null;
		case ResultMMPackage.MATCH__AWAY:
			return away != null;
		case ResultMMPackage.MATCH__MOST_COMMON_SCORE:
			return mostCommonScore != null;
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
		result.append(", numOfRuns: ");
		result.append(numOfRuns);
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
		result.append(", shotConversion: ");
		result.append(shotConversion);
		result.append(", avgPasses: ");
		result.append(avgPasses);
		result.append(", passCompletion: ");
		result.append(passCompletion);
		result.append(')');
		return result.toString();
	}

} //MatchImpl
