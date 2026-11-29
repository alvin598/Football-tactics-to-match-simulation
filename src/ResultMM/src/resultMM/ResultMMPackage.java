/**
 */
package resultMM;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see resultMM.ResultMMFactory
 * @model kind="package"
 * @generated
 */
public interface ResultMMPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "resultMM";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://lnu.se/4dt903/result";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "resultMM";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ResultMMPackage eINSTANCE = resultMM.impl.ResultMMPackageImpl.init();

	/**
	 * The meta object id for the '{@link resultMM.impl.MatchImpl <em>Match</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see resultMM.impl.MatchImpl
	 * @see resultMM.impl.ResultMMPackageImpl#getMatch()
	 * @generated
	 */
	int MATCH = 0;

	/**
	 * The feature id for the '<em><b>Match Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__MATCH_ID = 0;

	/**
	 * The feature id for the '<em><b>Num Of Runs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__NUM_OF_RUNS = 1;

	/**
	 * The feature id for the '<em><b>Home Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_WIN_RATE = 2;

	/**
	 * The feature id for the '<em><b>Draw Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__DRAW_RATE = 3;

	/**
	 * The feature id for the '<em><b>Away Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_WIN_RATE = 4;

	/**
	 * The feature id for the '<em><b>Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AVG_GOALS = 5;

	/**
	 * The feature id for the '<em><b>Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AVG_SHOTS = 6;

	/**
	 * The feature id for the '<em><b>Shot Conversion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__SHOT_CONVERSION = 7;

	/**
	 * The feature id for the '<em><b>Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AVG_PASSES = 8;

	/**
	 * The feature id for the '<em><b>Pass Completion</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__PASS_COMPLETION = 9;

	/**
	 * The feature id for the '<em><b>Home</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME = 10;

	/**
	 * The feature id for the '<em><b>Away</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY = 11;

	/**
	 * The feature id for the '<em><b>Most Common Score</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__MOST_COMMON_SCORE = 12;

	/**
	 * The number of structural features of the '<em>Match</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_FEATURE_COUNT = 13;

	/**
	 * The number of operations of the '<em>Match</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link resultMM.impl.TeamStatsImpl <em>Team Stats</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see resultMM.impl.TeamStatsImpl
	 * @see resultMM.impl.ResultMMPackageImpl#getTeamStats()
	 * @generated
	 */
	int TEAM_STATS = 1;

	/**
	 * The feature id for the '<em><b>Team Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_STATS__TEAM_NAME = 0;

	/**
	 * The feature id for the '<em><b>Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_STATS__AVG_GOALS = 1;

	/**
	 * The feature id for the '<em><b>Possession</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_STATS__POSSESSION = 2;

	/**
	 * The number of structural features of the '<em>Team Stats</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_STATS_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Team Stats</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_STATS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link resultMM.impl.ScoreImpl <em>Score</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see resultMM.impl.ScoreImpl
	 * @see resultMM.impl.ResultMMPackageImpl#getScore()
	 * @generated
	 */
	int SCORE = 2;

	/**
	 * The feature id for the '<em><b>Home Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCORE__HOME_GOALS = 0;

	/**
	 * The feature id for the '<em><b>Away Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCORE__AWAY_GOALS = 1;

	/**
	 * The feature id for the '<em><b>Frequency</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCORE__FREQUENCY = 2;

	/**
	 * The number of structural features of the '<em>Score</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCORE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Score</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SCORE_OPERATION_COUNT = 0;

	/**
	 * Returns the meta object for class '{@link resultMM.Match <em>Match</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match</em>'.
	 * @see resultMM.Match
	 * @generated
	 */
	EClass getMatch();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getMatchId <em>Match Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Match Id</em>'.
	 * @see resultMM.Match#getMatchId()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_MatchId();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getNumOfRuns <em>Num Of Runs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Num Of Runs</em>'.
	 * @see resultMM.Match#getNumOfRuns()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_NumOfRuns();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getHomeWinRate <em>Home Win Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Win Rate</em>'.
	 * @see resultMM.Match#getHomeWinRate()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomeWinRate();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getDrawRate <em>Draw Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Draw Rate</em>'.
	 * @see resultMM.Match#getDrawRate()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_DrawRate();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getAwayWinRate <em>Away Win Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Win Rate</em>'.
	 * @see resultMM.Match#getAwayWinRate()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayWinRate();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getAvgGoals <em>Avg Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Goals</em>'.
	 * @see resultMM.Match#getAvgGoals()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AvgGoals();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getAvgShots <em>Avg Shots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Shots</em>'.
	 * @see resultMM.Match#getAvgShots()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AvgShots();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getShotConversion <em>Shot Conversion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Shot Conversion</em>'.
	 * @see resultMM.Match#getShotConversion()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_ShotConversion();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getAvgPasses <em>Avg Passes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Passes</em>'.
	 * @see resultMM.Match#getAvgPasses()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AvgPasses();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Match#getPassCompletion <em>Pass Completion</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Pass Completion</em>'.
	 * @see resultMM.Match#getPassCompletion()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_PassCompletion();

	/**
	 * Returns the meta object for the containment reference '{@link resultMM.Match#getHome <em>Home</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Home</em>'.
	 * @see resultMM.Match#getHome()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_Home();

	/**
	 * Returns the meta object for the containment reference '{@link resultMM.Match#getAway <em>Away</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Away</em>'.
	 * @see resultMM.Match#getAway()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_Away();

	/**
	 * Returns the meta object for the containment reference '{@link resultMM.Match#getMostCommonScore <em>Most Common Score</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Most Common Score</em>'.
	 * @see resultMM.Match#getMostCommonScore()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_MostCommonScore();

	/**
	 * Returns the meta object for class '{@link resultMM.TeamStats <em>Team Stats</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Team Stats</em>'.
	 * @see resultMM.TeamStats
	 * @generated
	 */
	EClass getTeamStats();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.TeamStats#getTeamName <em>Team Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Team Name</em>'.
	 * @see resultMM.TeamStats#getTeamName()
	 * @see #getTeamStats()
	 * @generated
	 */
	EAttribute getTeamStats_TeamName();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.TeamStats#getAvgGoals <em>Avg Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Goals</em>'.
	 * @see resultMM.TeamStats#getAvgGoals()
	 * @see #getTeamStats()
	 * @generated
	 */
	EAttribute getTeamStats_AvgGoals();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.TeamStats#getPossession <em>Possession</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Possession</em>'.
	 * @see resultMM.TeamStats#getPossession()
	 * @see #getTeamStats()
	 * @generated
	 */
	EAttribute getTeamStats_Possession();

	/**
	 * Returns the meta object for class '{@link resultMM.Score <em>Score</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Score</em>'.
	 * @see resultMM.Score
	 * @generated
	 */
	EClass getScore();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Score#getHomeGoals <em>Home Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Goals</em>'.
	 * @see resultMM.Score#getHomeGoals()
	 * @see #getScore()
	 * @generated
	 */
	EAttribute getScore_HomeGoals();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Score#getAwayGoals <em>Away Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Goals</em>'.
	 * @see resultMM.Score#getAwayGoals()
	 * @see #getScore()
	 * @generated
	 */
	EAttribute getScore_AwayGoals();

	/**
	 * Returns the meta object for the attribute '{@link resultMM.Score#getFrequency <em>Frequency</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Frequency</em>'.
	 * @see resultMM.Score#getFrequency()
	 * @see #getScore()
	 * @generated
	 */
	EAttribute getScore_Frequency();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ResultMMFactory getResultMMFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link resultMM.impl.MatchImpl <em>Match</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see resultMM.impl.MatchImpl
		 * @see resultMM.impl.ResultMMPackageImpl#getMatch()
		 * @generated
		 */
		EClass MATCH = eINSTANCE.getMatch();

		/**
		 * The meta object literal for the '<em><b>Match Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__MATCH_ID = eINSTANCE.getMatch_MatchId();

		/**
		 * The meta object literal for the '<em><b>Num Of Runs</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__NUM_OF_RUNS = eINSTANCE.getMatch_NumOfRuns();

		/**
		 * The meta object literal for the '<em><b>Home Win Rate</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__HOME_WIN_RATE = eINSTANCE.getMatch_HomeWinRate();

		/**
		 * The meta object literal for the '<em><b>Draw Rate</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__DRAW_RATE = eINSTANCE.getMatch_DrawRate();

		/**
		 * The meta object literal for the '<em><b>Away Win Rate</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AWAY_WIN_RATE = eINSTANCE.getMatch_AwayWinRate();

		/**
		 * The meta object literal for the '<em><b>Avg Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AVG_GOALS = eINSTANCE.getMatch_AvgGoals();

		/**
		 * The meta object literal for the '<em><b>Avg Shots</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AVG_SHOTS = eINSTANCE.getMatch_AvgShots();

		/**
		 * The meta object literal for the '<em><b>Shot Conversion</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__SHOT_CONVERSION = eINSTANCE.getMatch_ShotConversion();

		/**
		 * The meta object literal for the '<em><b>Avg Passes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AVG_PASSES = eINSTANCE.getMatch_AvgPasses();

		/**
		 * The meta object literal for the '<em><b>Pass Completion</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__PASS_COMPLETION = eINSTANCE.getMatch_PassCompletion();

		/**
		 * The meta object literal for the '<em><b>Home</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATCH__HOME = eINSTANCE.getMatch_Home();

		/**
		 * The meta object literal for the '<em><b>Away</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATCH__AWAY = eINSTANCE.getMatch_Away();

		/**
		 * The meta object literal for the '<em><b>Most Common Score</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATCH__MOST_COMMON_SCORE = eINSTANCE.getMatch_MostCommonScore();

		/**
		 * The meta object literal for the '{@link resultMM.impl.TeamStatsImpl <em>Team Stats</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see resultMM.impl.TeamStatsImpl
		 * @see resultMM.impl.ResultMMPackageImpl#getTeamStats()
		 * @generated
		 */
		EClass TEAM_STATS = eINSTANCE.getTeamStats();

		/**
		 * The meta object literal for the '<em><b>Team Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEAM_STATS__TEAM_NAME = eINSTANCE.getTeamStats_TeamName();

		/**
		 * The meta object literal for the '<em><b>Avg Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEAM_STATS__AVG_GOALS = eINSTANCE.getTeamStats_AvgGoals();

		/**
		 * The meta object literal for the '<em><b>Possession</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEAM_STATS__POSSESSION = eINSTANCE.getTeamStats_Possession();

		/**
		 * The meta object literal for the '{@link resultMM.impl.ScoreImpl <em>Score</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see resultMM.impl.ScoreImpl
		 * @see resultMM.impl.ResultMMPackageImpl#getScore()
		 * @generated
		 */
		EClass SCORE = eINSTANCE.getScore();

		/**
		 * The meta object literal for the '<em><b>Home Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCORE__HOME_GOALS = eINSTANCE.getScore_HomeGoals();

		/**
		 * The meta object literal for the '<em><b>Away Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCORE__AWAY_GOALS = eINSTANCE.getScore_AwayGoals();

		/**
		 * The meta object literal for the '<em><b>Frequency</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SCORE__FREQUENCY = eINSTANCE.getScore_Frequency();

	}

} //ResultMMPackage
