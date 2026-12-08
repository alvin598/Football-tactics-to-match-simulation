/**
 */
package se.lnu.football.footballMM;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EOperation;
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
 * @see se.lnu.football.footballMM.FootballMMFactory
 * @model kind="package"
 *        annotation="http://www.eclipse.org/emf/2002/Ecore"
 * @generated
 */
public interface FootballMMPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "footballMM";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://lnu.se/4dt903/football";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "footballMM";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	FootballMMPackage eINSTANCE = se.lnu.football.footballMM.impl.FootballMMPackageImpl.init();

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.TeamImpl <em>Team</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.TeamImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getTeam()
	 * @generated
	 */
	int TEAM = 0;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM__NAME = 0;

	/**
	 * The feature id for the '<em><b>Player</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM__PLAYER = 1;

	/**
	 * The feature id for the '<em><b>Tactics</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM__TACTICS = 2;

	/**
	 * The number of structural features of the '<em>Team</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_FEATURE_COUNT = 3;

	/**
	 * The operation id for the '<em>One Goalkeeper</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM___ONE_GOALKEEPER__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Team</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TEAM_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.PlayerImpl <em>Player</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.PlayerImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getPlayer()
	 * @generated
	 */
	int PLAYER = 1;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLAYER__ID = 0;

	/**
	 * The feature id for the '<em><b>Passing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLAYER__PASSING = 1;

	/**
	 * The number of structural features of the '<em>Player</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLAYER_FEATURE_COUNT = 2;

	/**
	 * The operation id for the '<em>Passing In Range</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLAYER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The number of operations of the '<em>Player</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PLAYER_OPERATION_COUNT = 1;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.TacticsImpl <em>Tactics</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.TacticsImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getTactics()
	 * @generated
	 */
	int TACTICS = 2;

	/**
	 * The feature id for the '<em><b>Formation</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TACTICS__FORMATION = 0;

	/**
	 * The feature id for the '<em><b>Depth</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TACTICS__DEPTH = 1;

	/**
	 * The feature id for the '<em><b>Passing Style</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TACTICS__PASSING_STYLE = 2;

	/**
	 * The number of structural features of the '<em>Tactics</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TACTICS_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Tactics</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TACTICS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.LeagueImpl <em>League</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.LeagueImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getLeague()
	 * @generated
	 */
	int LEAGUE = 3;

	/**
	 * The feature id for the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE__NAME = 0;

	/**
	 * The feature id for the '<em><b>Team</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE__TEAM = 1;

	/**
	 * The feature id for the '<em><b>Num Of Legs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE__NUM_OF_LEGS = 2;

	/**
	 * The feature id for the '<em><b>Num Of Runs</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE__NUM_OF_RUNS = 3;

	/**
	 * The feature id for the '<em><b>Match</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE__MATCH = 4;

	/**
	 * The feature id for the '<em><b>Table</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE__TABLE = 5;

	/**
	 * The number of structural features of the '<em>League</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE_FEATURE_COUNT = 6;

	/**
	 * The operation id for the '<em>Positive Runs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE___POSITIVE_RUNS__DIAGNOSTICCHAIN_MAP = 0;

	/**
	 * The operation id for the '<em>Unique Team Names</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE___UNIQUE_TEAM_NAMES__DIAGNOSTICCHAIN_MAP = 1;

	/**
	 * The operation id for the '<em>Even Teams</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE___EVEN_TEAMS__DIAGNOSTICCHAIN_MAP = 2;

	/**
	 * The operation id for the '<em>Valid Legs</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE___VALID_LEGS__DIAGNOSTICCHAIN_MAP = 3;

	/**
	 * The number of operations of the '<em>League</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int LEAGUE_OPERATION_COUNT = 4;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.MatchImpl <em>Match</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.MatchImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getMatch()
	 * @generated
	 */
	int MATCH = 4;

	/**
	 * The feature id for the '<em><b>Match Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__MATCH_ID = 0;

	/**
	 * The feature id for the '<em><b>Round</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__ROUND = 1;

	/**
	 * The feature id for the '<em><b>Home Team</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_TEAM = 2;

	/**
	 * The feature id for the '<em><b>Away Team</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_TEAM = 3;

	/**
	 * The feature id for the '<em><b>Is Played</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__IS_PLAYED = 4;

	/**
	 * The feature id for the '<em><b>Home Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_GOALS = 5;

	/**
	 * The feature id for the '<em><b>Away Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_GOALS = 6;

	/**
	 * The feature id for the '<em><b>Home Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_WIN_RATE = 7;

	/**
	 * The feature id for the '<em><b>Draw Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__DRAW_RATE = 8;

	/**
	 * The feature id for the '<em><b>Away Win Rate</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_WIN_RATE = 9;

	/**
	 * The feature id for the '<em><b>Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AVG_GOALS = 10;

	/**
	 * The feature id for the '<em><b>Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AVG_SHOTS = 11;

	/**
	 * The feature id for the '<em><b>Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AVG_PASSES = 12;

	/**
	 * The feature id for the '<em><b>Home Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_AVG_GOALS = 13;

	/**
	 * The feature id for the '<em><b>Home Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_AVG_SHOTS = 14;

	/**
	 * The feature id for the '<em><b>Home Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_AVG_PASSES = 15;

	/**
	 * The feature id for the '<em><b>Home Possession</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__HOME_POSSESSION = 16;

	/**
	 * The feature id for the '<em><b>Away Avg Goals</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_AVG_GOALS = 17;

	/**
	 * The feature id for the '<em><b>Away Avg Shots</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_AVG_SHOTS = 18;

	/**
	 * The feature id for the '<em><b>Away Avg Passes</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_AVG_PASSES = 19;

	/**
	 * The feature id for the '<em><b>Away Possession</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH__AWAY_POSSESSION = 20;

	/**
	 * The number of structural features of the '<em>Match</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_FEATURE_COUNT = 21;

	/**
	 * The number of operations of the '<em>Match</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATCH_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.TableEntryImpl <em>Table Entry</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.TableEntryImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getTableEntry()
	 * @generated
	 */
	int TABLE_ENTRY = 5;

	/**
	 * The feature id for the '<em><b>Team</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__TEAM = 0;

	/**
	 * The feature id for the '<em><b>Played</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__PLAYED = 1;

	/**
	 * The feature id for the '<em><b>Won</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__WON = 2;

	/**
	 * The feature id for the '<em><b>Drawn</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__DRAWN = 3;

	/**
	 * The feature id for the '<em><b>Lost</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__LOST = 4;

	/**
	 * The feature id for the '<em><b>Goals For</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__GOALS_FOR = 5;

	/**
	 * The feature id for the '<em><b>Goals Against</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__GOALS_AGAINST = 6;

	/**
	 * The feature id for the '<em><b>Points</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY__POINTS = 7;

	/**
	 * The number of structural features of the '<em>Table Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Table Entry</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TABLE_ENTRY_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.OutfieldPlayerImpl <em>Outfield Player</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.OutfieldPlayerImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getOutfieldPlayer()
	 * @generated
	 */
	int OUTFIELD_PLAYER = 6;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER__ID = PLAYER__ID;

	/**
	 * The feature id for the '<em><b>Passing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER__PASSING = PLAYER__PASSING;

	/**
	 * The feature id for the '<em><b>Shooting</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER__SHOOTING = PLAYER_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Defending</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER__DEFENDING = PLAYER_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Position</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER__POSITION = PLAYER_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Outfield Player</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER_FEATURE_COUNT = PLAYER_FEATURE_COUNT + 3;

	/**
	 * The operation id for the '<em>Passing In Range</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP = PLAYER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Ratings In Range</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER___RATINGS_IN_RANGE__DIAGNOSTICCHAIN_MAP = PLAYER_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Outfield Player</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int OUTFIELD_PLAYER_OPERATION_COUNT = PLAYER_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.impl.GoalKeeperImpl <em>Goal Keeper</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.impl.GoalKeeperImpl
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getGoalKeeper()
	 * @generated
	 */
	int GOAL_KEEPER = 7;

	/**
	 * The feature id for the '<em><b>Id</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER__ID = PLAYER__ID;

	/**
	 * The feature id for the '<em><b>Passing</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER__PASSING = PLAYER__PASSING;

	/**
	 * The feature id for the '<em><b>Goalkeeping</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER__GOALKEEPING = PLAYER_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Goal Keeper</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER_FEATURE_COUNT = PLAYER_FEATURE_COUNT + 1;

	/**
	 * The operation id for the '<em>Passing In Range</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP = PLAYER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP;

	/**
	 * The operation id for the '<em>Goalkeeping In Range</em>' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER___GOALKEEPING_IN_RANGE__DIAGNOSTICCHAIN_MAP = PLAYER_OPERATION_COUNT + 0;

	/**
	 * The number of operations of the '<em>Goal Keeper</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GOAL_KEEPER_OPERATION_COUNT = PLAYER_OPERATION_COUNT + 1;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.Position <em>Position</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.Position
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getPosition()
	 * @generated
	 */
	int POSITION = 8;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.Formation <em>Formation</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.Formation
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getFormation()
	 * @generated
	 */
	int FORMATION = 9;

	/**
	 * The meta object id for the '{@link se.lnu.football.footballMM.PassingStyle <em>Passing Style</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see se.lnu.football.footballMM.PassingStyle
	 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getPassingStyle()
	 * @generated
	 */
	int PASSING_STYLE = 10;

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.Team <em>Team</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Team</em>'.
	 * @see se.lnu.football.footballMM.Team
	 * @generated
	 */
	EClass getTeam();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Team#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see se.lnu.football.footballMM.Team#getName()
	 * @see #getTeam()
	 * @generated
	 */
	EAttribute getTeam_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link se.lnu.football.footballMM.Team#getPlayer <em>Player</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Player</em>'.
	 * @see se.lnu.football.footballMM.Team#getPlayer()
	 * @see #getTeam()
	 * @generated
	 */
	EReference getTeam_Player();

	/**
	 * Returns the meta object for the containment reference '{@link se.lnu.football.footballMM.Team#getTactics <em>Tactics</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Tactics</em>'.
	 * @see se.lnu.football.footballMM.Team#getTactics()
	 * @see #getTeam()
	 * @generated
	 */
	EReference getTeam_Tactics();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.Team#oneGoalkeeper(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>One Goalkeeper</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>One Goalkeeper</em>' operation.
	 * @see se.lnu.football.footballMM.Team#oneGoalkeeper(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getTeam__OneGoalkeeper__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.Player <em>Player</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Player</em>'.
	 * @see se.lnu.football.footballMM.Player
	 * @generated
	 */
	EClass getPlayer();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Player#getId <em>Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Id</em>'.
	 * @see se.lnu.football.footballMM.Player#getId()
	 * @see #getPlayer()
	 * @generated
	 */
	EAttribute getPlayer_Id();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Player#getPassing <em>Passing</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Passing</em>'.
	 * @see se.lnu.football.footballMM.Player#getPassing()
	 * @see #getPlayer()
	 * @generated
	 */
	EAttribute getPlayer_Passing();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.Player#passingInRange(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Passing In Range</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Passing In Range</em>' operation.
	 * @see se.lnu.football.footballMM.Player#passingInRange(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getPlayer__PassingInRange__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.Tactics <em>Tactics</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Tactics</em>'.
	 * @see se.lnu.football.footballMM.Tactics
	 * @generated
	 */
	EClass getTactics();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Tactics#getFormation <em>Formation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Formation</em>'.
	 * @see se.lnu.football.footballMM.Tactics#getFormation()
	 * @see #getTactics()
	 * @generated
	 */
	EAttribute getTactics_Formation();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Tactics#getDepth <em>Depth</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Depth</em>'.
	 * @see se.lnu.football.footballMM.Tactics#getDepth()
	 * @see #getTactics()
	 * @generated
	 */
	EAttribute getTactics_Depth();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Tactics#getPassingStyle <em>Passing Style</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Passing Style</em>'.
	 * @see se.lnu.football.footballMM.Tactics#getPassingStyle()
	 * @see #getTactics()
	 * @generated
	 */
	EAttribute getTactics_PassingStyle();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.League <em>League</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>League</em>'.
	 * @see se.lnu.football.footballMM.League
	 * @generated
	 */
	EClass getLeague();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.League#getName <em>Name</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Name</em>'.
	 * @see se.lnu.football.footballMM.League#getName()
	 * @see #getLeague()
	 * @generated
	 */
	EAttribute getLeague_Name();

	/**
	 * Returns the meta object for the containment reference list '{@link se.lnu.football.footballMM.League#getTeam <em>Team</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Team</em>'.
	 * @see se.lnu.football.footballMM.League#getTeam()
	 * @see #getLeague()
	 * @generated
	 */
	EReference getLeague_Team();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.League#getNumOfLegs <em>Num Of Legs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Num Of Legs</em>'.
	 * @see se.lnu.football.footballMM.League#getNumOfLegs()
	 * @see #getLeague()
	 * @generated
	 */
	EAttribute getLeague_NumOfLegs();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.League#getNumOfRuns <em>Num Of Runs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Num Of Runs</em>'.
	 * @see se.lnu.football.footballMM.League#getNumOfRuns()
	 * @see #getLeague()
	 * @generated
	 */
	EAttribute getLeague_NumOfRuns();

	/**
	 * Returns the meta object for the containment reference list '{@link se.lnu.football.footballMM.League#getMatch <em>Match</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Match</em>'.
	 * @see se.lnu.football.footballMM.League#getMatch()
	 * @see #getLeague()
	 * @generated
	 */
	EReference getLeague_Match();

	/**
	 * Returns the meta object for the containment reference list '{@link se.lnu.football.footballMM.League#getTable <em>Table</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Table</em>'.
	 * @see se.lnu.football.footballMM.League#getTable()
	 * @see #getLeague()
	 * @generated
	 */
	EReference getLeague_Table();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.League#positiveRuns(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Positive Runs</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Positive Runs</em>' operation.
	 * @see se.lnu.football.footballMM.League#positiveRuns(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLeague__PositiveRuns__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.League#uniqueTeamNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Unique Team Names</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Unique Team Names</em>' operation.
	 * @see se.lnu.football.footballMM.League#uniqueTeamNames(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLeague__UniqueTeamNames__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.League#evenTeams(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Even Teams</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Even Teams</em>' operation.
	 * @see se.lnu.football.footballMM.League#evenTeams(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLeague__EvenTeams__DiagnosticChain_Map();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.League#validLegs(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Valid Legs</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Valid Legs</em>' operation.
	 * @see se.lnu.football.footballMM.League#validLegs(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getLeague__ValidLegs__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.Match <em>Match</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Match</em>'.
	 * @see se.lnu.football.footballMM.Match
	 * @generated
	 */
	EClass getMatch();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getMatchId <em>Match Id</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Match Id</em>'.
	 * @see se.lnu.football.footballMM.Match#getMatchId()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_MatchId();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getRound <em>Round</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Round</em>'.
	 * @see se.lnu.football.footballMM.Match#getRound()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_Round();

	/**
	 * Returns the meta object for the reference '{@link se.lnu.football.footballMM.Match#getHomeTeam <em>Home Team</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Home Team</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomeTeam()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_HomeTeam();

	/**
	 * Returns the meta object for the reference '{@link se.lnu.football.footballMM.Match#getAwayTeam <em>Away Team</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Away Team</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayTeam()
	 * @see #getMatch()
	 * @generated
	 */
	EReference getMatch_AwayTeam();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#isIsPlayed <em>Is Played</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Is Played</em>'.
	 * @see se.lnu.football.footballMM.Match#isIsPlayed()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_IsPlayed();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getHomeGoals <em>Home Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Goals</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomeGoals()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomeGoals();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAwayGoals <em>Away Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Goals</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayGoals()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayGoals();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getHomeWinRate <em>Home Win Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Win Rate</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomeWinRate()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomeWinRate();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getDrawRate <em>Draw Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Draw Rate</em>'.
	 * @see se.lnu.football.footballMM.Match#getDrawRate()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_DrawRate();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAwayWinRate <em>Away Win Rate</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Win Rate</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayWinRate()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayWinRate();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAvgGoals <em>Avg Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Goals</em>'.
	 * @see se.lnu.football.footballMM.Match#getAvgGoals()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AvgGoals();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAvgShots <em>Avg Shots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Shots</em>'.
	 * @see se.lnu.football.footballMM.Match#getAvgShots()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AvgShots();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAvgPasses <em>Avg Passes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Avg Passes</em>'.
	 * @see se.lnu.football.footballMM.Match#getAvgPasses()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AvgPasses();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getHomeAvgGoals <em>Home Avg Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Avg Goals</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomeAvgGoals()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomeAvgGoals();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getHomeAvgShots <em>Home Avg Shots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Avg Shots</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomeAvgShots()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomeAvgShots();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getHomeAvgPasses <em>Home Avg Passes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Avg Passes</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomeAvgPasses()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomeAvgPasses();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getHomePossession <em>Home Possession</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Home Possession</em>'.
	 * @see se.lnu.football.footballMM.Match#getHomePossession()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_HomePossession();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAwayAvgGoals <em>Away Avg Goals</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Avg Goals</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayAvgGoals()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayAvgGoals();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAwayAvgShots <em>Away Avg Shots</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Avg Shots</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayAvgShots()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayAvgShots();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAwayAvgPasses <em>Away Avg Passes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Avg Passes</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayAvgPasses()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayAvgPasses();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.Match#getAwayPossession <em>Away Possession</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Away Possession</em>'.
	 * @see se.lnu.football.footballMM.Match#getAwayPossession()
	 * @see #getMatch()
	 * @generated
	 */
	EAttribute getMatch_AwayPossession();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.TableEntry <em>Table Entry</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Table Entry</em>'.
	 * @see se.lnu.football.footballMM.TableEntry
	 * @generated
	 */
	EClass getTableEntry();

	/**
	 * Returns the meta object for the reference '{@link se.lnu.football.footballMM.TableEntry#getTeam <em>Team</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Team</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getTeam()
	 * @see #getTableEntry()
	 * @generated
	 */
	EReference getTableEntry_Team();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getPlayed <em>Played</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Played</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getPlayed()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_Played();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getWon <em>Won</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Won</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getWon()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_Won();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getDrawn <em>Drawn</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Drawn</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getDrawn()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_Drawn();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getLost <em>Lost</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Lost</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getLost()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_Lost();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getGoalsFor <em>Goals For</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Goals For</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getGoalsFor()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_GoalsFor();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getGoalsAgainst <em>Goals Against</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Goals Against</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getGoalsAgainst()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_GoalsAgainst();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.TableEntry#getPoints <em>Points</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Points</em>'.
	 * @see se.lnu.football.footballMM.TableEntry#getPoints()
	 * @see #getTableEntry()
	 * @generated
	 */
	EAttribute getTableEntry_Points();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.OutfieldPlayer <em>Outfield Player</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Outfield Player</em>'.
	 * @see se.lnu.football.footballMM.OutfieldPlayer
	 * @generated
	 */
	EClass getOutfieldPlayer();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.OutfieldPlayer#getShooting <em>Shooting</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Shooting</em>'.
	 * @see se.lnu.football.footballMM.OutfieldPlayer#getShooting()
	 * @see #getOutfieldPlayer()
	 * @generated
	 */
	EAttribute getOutfieldPlayer_Shooting();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.OutfieldPlayer#getDefending <em>Defending</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Defending</em>'.
	 * @see se.lnu.football.footballMM.OutfieldPlayer#getDefending()
	 * @see #getOutfieldPlayer()
	 * @generated
	 */
	EAttribute getOutfieldPlayer_Defending();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.OutfieldPlayer#getPosition <em>Position</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Position</em>'.
	 * @see se.lnu.football.footballMM.OutfieldPlayer#getPosition()
	 * @see #getOutfieldPlayer()
	 * @generated
	 */
	EAttribute getOutfieldPlayer_Position();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.OutfieldPlayer#ratingsInRange(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Ratings In Range</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Ratings In Range</em>' operation.
	 * @see se.lnu.football.footballMM.OutfieldPlayer#ratingsInRange(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getOutfieldPlayer__RatingsInRange__DiagnosticChain_Map();

	/**
	 * Returns the meta object for class '{@link se.lnu.football.footballMM.GoalKeeper <em>Goal Keeper</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Goal Keeper</em>'.
	 * @see se.lnu.football.footballMM.GoalKeeper
	 * @generated
	 */
	EClass getGoalKeeper();

	/**
	 * Returns the meta object for the attribute '{@link se.lnu.football.footballMM.GoalKeeper#getGoalkeeping <em>Goalkeeping</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Goalkeeping</em>'.
	 * @see se.lnu.football.footballMM.GoalKeeper#getGoalkeeping()
	 * @see #getGoalKeeper()
	 * @generated
	 */
	EAttribute getGoalKeeper_Goalkeeping();

	/**
	 * Returns the meta object for the '{@link se.lnu.football.footballMM.GoalKeeper#goalkeepingInRange(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map) <em>Goalkeeping In Range</em>}' operation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the '<em>Goalkeeping In Range</em>' operation.
	 * @see se.lnu.football.footballMM.GoalKeeper#goalkeepingInRange(org.eclipse.emf.common.util.DiagnosticChain, java.util.Map)
	 * @generated
	 */
	EOperation getGoalKeeper__GoalkeepingInRange__DiagnosticChain_Map();

	/**
	 * Returns the meta object for enum '{@link se.lnu.football.footballMM.Position <em>Position</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Position</em>'.
	 * @see se.lnu.football.footballMM.Position
	 * @generated
	 */
	EEnum getPosition();

	/**
	 * Returns the meta object for enum '{@link se.lnu.football.footballMM.Formation <em>Formation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Formation</em>'.
	 * @see se.lnu.football.footballMM.Formation
	 * @generated
	 */
	EEnum getFormation();

	/**
	 * Returns the meta object for enum '{@link se.lnu.football.footballMM.PassingStyle <em>Passing Style</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Passing Style</em>'.
	 * @see se.lnu.football.footballMM.PassingStyle
	 * @generated
	 */
	EEnum getPassingStyle();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	FootballMMFactory getFootballMMFactory();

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
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.TeamImpl <em>Team</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.TeamImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getTeam()
		 * @generated
		 */
		EClass TEAM = eINSTANCE.getTeam();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TEAM__NAME = eINSTANCE.getTeam_Name();

		/**
		 * The meta object literal for the '<em><b>Player</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEAM__PLAYER = eINSTANCE.getTeam_Player();

		/**
		 * The meta object literal for the '<em><b>Tactics</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TEAM__TACTICS = eINSTANCE.getTeam_Tactics();

		/**
		 * The meta object literal for the '<em><b>One Goalkeeper</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation TEAM___ONE_GOALKEEPER__DIAGNOSTICCHAIN_MAP = eINSTANCE.getTeam__OneGoalkeeper__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.PlayerImpl <em>Player</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.PlayerImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getPlayer()
		 * @generated
		 */
		EClass PLAYER = eINSTANCE.getPlayer();

		/**
		 * The meta object literal for the '<em><b>Id</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PLAYER__ID = eINSTANCE.getPlayer_Id();

		/**
		 * The meta object literal for the '<em><b>Passing</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PLAYER__PASSING = eINSTANCE.getPlayer_Passing();

		/**
		 * The meta object literal for the '<em><b>Passing In Range</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation PLAYER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getPlayer__PassingInRange__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.TacticsImpl <em>Tactics</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.TacticsImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getTactics()
		 * @generated
		 */
		EClass TACTICS = eINSTANCE.getTactics();

		/**
		 * The meta object literal for the '<em><b>Formation</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TACTICS__FORMATION = eINSTANCE.getTactics_Formation();

		/**
		 * The meta object literal for the '<em><b>Depth</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TACTICS__DEPTH = eINSTANCE.getTactics_Depth();

		/**
		 * The meta object literal for the '<em><b>Passing Style</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TACTICS__PASSING_STYLE = eINSTANCE.getTactics_PassingStyle();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.LeagueImpl <em>League</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.LeagueImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getLeague()
		 * @generated
		 */
		EClass LEAGUE = eINSTANCE.getLeague();

		/**
		 * The meta object literal for the '<em><b>Name</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEAGUE__NAME = eINSTANCE.getLeague_Name();

		/**
		 * The meta object literal for the '<em><b>Team</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEAGUE__TEAM = eINSTANCE.getLeague_Team();

		/**
		 * The meta object literal for the '<em><b>Num Of Legs</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEAGUE__NUM_OF_LEGS = eINSTANCE.getLeague_NumOfLegs();

		/**
		 * The meta object literal for the '<em><b>Num Of Runs</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute LEAGUE__NUM_OF_RUNS = eINSTANCE.getLeague_NumOfRuns();

		/**
		 * The meta object literal for the '<em><b>Match</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEAGUE__MATCH = eINSTANCE.getLeague_Match();

		/**
		 * The meta object literal for the '<em><b>Table</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference LEAGUE__TABLE = eINSTANCE.getLeague_Table();

		/**
		 * The meta object literal for the '<em><b>Positive Runs</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LEAGUE___POSITIVE_RUNS__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getLeague__PositiveRuns__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Unique Team Names</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LEAGUE___UNIQUE_TEAM_NAMES__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getLeague__UniqueTeamNames__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Even Teams</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LEAGUE___EVEN_TEAMS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLeague__EvenTeams__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '<em><b>Valid Legs</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation LEAGUE___VALID_LEGS__DIAGNOSTICCHAIN_MAP = eINSTANCE.getLeague__ValidLegs__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.MatchImpl <em>Match</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.MatchImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getMatch()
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
		 * The meta object literal for the '<em><b>Round</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__ROUND = eINSTANCE.getMatch_Round();

		/**
		 * The meta object literal for the '<em><b>Home Team</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATCH__HOME_TEAM = eINSTANCE.getMatch_HomeTeam();

		/**
		 * The meta object literal for the '<em><b>Away Team</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATCH__AWAY_TEAM = eINSTANCE.getMatch_AwayTeam();

		/**
		 * The meta object literal for the '<em><b>Is Played</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__IS_PLAYED = eINSTANCE.getMatch_IsPlayed();

		/**
		 * The meta object literal for the '<em><b>Home Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__HOME_GOALS = eINSTANCE.getMatch_HomeGoals();

		/**
		 * The meta object literal for the '<em><b>Away Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AWAY_GOALS = eINSTANCE.getMatch_AwayGoals();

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
		 * The meta object literal for the '<em><b>Avg Passes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AVG_PASSES = eINSTANCE.getMatch_AvgPasses();

		/**
		 * The meta object literal for the '<em><b>Home Avg Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__HOME_AVG_GOALS = eINSTANCE.getMatch_HomeAvgGoals();

		/**
		 * The meta object literal for the '<em><b>Home Avg Shots</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__HOME_AVG_SHOTS = eINSTANCE.getMatch_HomeAvgShots();

		/**
		 * The meta object literal for the '<em><b>Home Avg Passes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__HOME_AVG_PASSES = eINSTANCE.getMatch_HomeAvgPasses();

		/**
		 * The meta object literal for the '<em><b>Home Possession</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__HOME_POSSESSION = eINSTANCE.getMatch_HomePossession();

		/**
		 * The meta object literal for the '<em><b>Away Avg Goals</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AWAY_AVG_GOALS = eINSTANCE.getMatch_AwayAvgGoals();

		/**
		 * The meta object literal for the '<em><b>Away Avg Shots</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AWAY_AVG_SHOTS = eINSTANCE.getMatch_AwayAvgShots();

		/**
		 * The meta object literal for the '<em><b>Away Avg Passes</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AWAY_AVG_PASSES = eINSTANCE.getMatch_AwayAvgPasses();

		/**
		 * The meta object literal for the '<em><b>Away Possession</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATCH__AWAY_POSSESSION = eINSTANCE.getMatch_AwayPossession();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.TableEntryImpl <em>Table Entry</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.TableEntryImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getTableEntry()
		 * @generated
		 */
		EClass TABLE_ENTRY = eINSTANCE.getTableEntry();

		/**
		 * The meta object literal for the '<em><b>Team</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference TABLE_ENTRY__TEAM = eINSTANCE.getTableEntry_Team();

		/**
		 * The meta object literal for the '<em><b>Played</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__PLAYED = eINSTANCE.getTableEntry_Played();

		/**
		 * The meta object literal for the '<em><b>Won</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__WON = eINSTANCE.getTableEntry_Won();

		/**
		 * The meta object literal for the '<em><b>Drawn</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__DRAWN = eINSTANCE.getTableEntry_Drawn();

		/**
		 * The meta object literal for the '<em><b>Lost</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__LOST = eINSTANCE.getTableEntry_Lost();

		/**
		 * The meta object literal for the '<em><b>Goals For</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__GOALS_FOR = eINSTANCE.getTableEntry_GoalsFor();

		/**
		 * The meta object literal for the '<em><b>Goals Against</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__GOALS_AGAINST = eINSTANCE.getTableEntry_GoalsAgainst();

		/**
		 * The meta object literal for the '<em><b>Points</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TABLE_ENTRY__POINTS = eINSTANCE.getTableEntry_Points();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.OutfieldPlayerImpl <em>Outfield Player</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.OutfieldPlayerImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getOutfieldPlayer()
		 * @generated
		 */
		EClass OUTFIELD_PLAYER = eINSTANCE.getOutfieldPlayer();

		/**
		 * The meta object literal for the '<em><b>Shooting</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OUTFIELD_PLAYER__SHOOTING = eINSTANCE.getOutfieldPlayer_Shooting();

		/**
		 * The meta object literal for the '<em><b>Defending</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OUTFIELD_PLAYER__DEFENDING = eINSTANCE.getOutfieldPlayer_Defending();

		/**
		 * The meta object literal for the '<em><b>Position</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute OUTFIELD_PLAYER__POSITION = eINSTANCE.getOutfieldPlayer_Position();

		/**
		 * The meta object literal for the '<em><b>Ratings In Range</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation OUTFIELD_PLAYER___RATINGS_IN_RANGE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getOutfieldPlayer__RatingsInRange__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.impl.GoalKeeperImpl <em>Goal Keeper</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.impl.GoalKeeperImpl
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getGoalKeeper()
		 * @generated
		 */
		EClass GOAL_KEEPER = eINSTANCE.getGoalKeeper();

		/**
		 * The meta object literal for the '<em><b>Goalkeeping</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GOAL_KEEPER__GOALKEEPING = eINSTANCE.getGoalKeeper_Goalkeeping();

		/**
		 * The meta object literal for the '<em><b>Goalkeeping In Range</b></em>' operation.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EOperation GOAL_KEEPER___GOALKEEPING_IN_RANGE__DIAGNOSTICCHAIN_MAP = eINSTANCE
				.getGoalKeeper__GoalkeepingInRange__DiagnosticChain_Map();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.Position <em>Position</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.Position
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getPosition()
		 * @generated
		 */
		EEnum POSITION = eINSTANCE.getPosition();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.Formation <em>Formation</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.Formation
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getFormation()
		 * @generated
		 */
		EEnum FORMATION = eINSTANCE.getFormation();

		/**
		 * The meta object literal for the '{@link se.lnu.football.footballMM.PassingStyle <em>Passing Style</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see se.lnu.football.footballMM.PassingStyle
		 * @see se.lnu.football.footballMM.impl.FootballMMPackageImpl#getPassingStyle()
		 * @generated
		 */
		EEnum PASSING_STYLE = eINSTANCE.getPassingStyle();

	}

} //FootballMMPackage
