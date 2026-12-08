/**
 */
package se.lnu.football.footballMM.impl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EGenericType;
import org.eclipse.emf.ecore.EOperation;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;
import org.eclipse.emf.ecore.EValidator;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import se.lnu.football.footballMM.FootballMMFactory;
import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.Formation;
import se.lnu.football.footballMM.GoalKeeper;
import se.lnu.football.footballMM.League;
import se.lnu.football.footballMM.Match;
import se.lnu.football.footballMM.OutfieldPlayer;
import se.lnu.football.footballMM.PassingStyle;
import se.lnu.football.footballMM.Player;
import se.lnu.football.footballMM.Position;
import se.lnu.football.footballMM.TableEntry;
import se.lnu.football.footballMM.Tactics;
import se.lnu.football.footballMM.Team;

import se.lnu.football.footballMM.util.FootballMMValidator;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class FootballMMPackageImpl extends EPackageImpl implements FootballMMPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass teamEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass playerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tacticsEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass leagueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass matchEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass tableEntryEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass outfieldPlayerEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass goalKeeperEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum positionEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum formationEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum passingStyleEEnum = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see se.lnu.football.footballMM.FootballMMPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private FootballMMPackageImpl() {
		super(eNS_URI, FootballMMFactory.eINSTANCE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link FootballMMPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static FootballMMPackage init() {
		if (isInited)
			return (FootballMMPackage) EPackage.Registry.INSTANCE.getEPackage(FootballMMPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredFootballMMPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		FootballMMPackageImpl theFootballMMPackage = registeredFootballMMPackage instanceof FootballMMPackageImpl
				? (FootballMMPackageImpl) registeredFootballMMPackage
				: new FootballMMPackageImpl();

		isInited = true;

		// Create package meta-data objects
		theFootballMMPackage.createPackageContents();

		// Initialize created meta-data
		theFootballMMPackage.initializePackageContents();

		// Register package validator
		EValidator.Registry.INSTANCE.put(theFootballMMPackage, new EValidator.Descriptor() {
			@Override
			public EValidator getEValidator() {
				return FootballMMValidator.INSTANCE;
			}
		});

		// Mark meta-data to indicate it can't be changed
		theFootballMMPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(FootballMMPackage.eNS_URI, theFootballMMPackage);
		return theFootballMMPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTeam() {
		return teamEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTeam_Name() {
		return (EAttribute) teamEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTeam_Player() {
		return (EReference) teamEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTeam_Tactics() {
		return (EReference) teamEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getTeam__OneGoalkeeper__DiagnosticChain_Map() {
		return teamEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getPlayer() {
		return playerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPlayer_Id() {
		return (EAttribute) playerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getPlayer_Passing() {
		return (EAttribute) playerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getPlayer__PassingInRange__DiagnosticChain_Map() {
		return playerEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTactics() {
		return tacticsEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTactics_Formation() {
		return (EAttribute) tacticsEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTactics_Depth() {
		return (EAttribute) tacticsEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTactics_PassingStyle() {
		return (EAttribute) tacticsEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getLeague() {
		return leagueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLeague_Name() {
		return (EAttribute) leagueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLeague_Team() {
		return (EReference) leagueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLeague_NumOfLegs() {
		return (EAttribute) leagueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getLeague_NumOfRuns() {
		return (EAttribute) leagueEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLeague_Match() {
		return (EReference) leagueEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getLeague_Table() {
		return (EReference) leagueEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLeague__PositiveRuns__DiagnosticChain_Map() {
		return leagueEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLeague__UniqueTeamNames__DiagnosticChain_Map() {
		return leagueEClass.getEOperations().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLeague__EvenTeams__DiagnosticChain_Map() {
		return leagueEClass.getEOperations().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getLeague__ValidLegs__DiagnosticChain_Map() {
		return leagueEClass.getEOperations().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMatch() {
		return matchEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_MatchId() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_Round() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMatch_HomeTeam() {
		return (EReference) matchEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMatch_AwayTeam() {
		return (EReference) matchEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_IsPlayed() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_HomeGoals() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AwayGoals() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_HomeWinRate() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_DrawRate() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(8);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AwayWinRate() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(9);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AvgGoals() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(10);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AvgShots() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(11);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AvgPasses() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(12);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_HomeAvgGoals() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(13);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_HomeAvgShots() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(14);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_HomeAvgPasses() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(15);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_HomePossession() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(16);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AwayAvgGoals() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(17);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AwayAvgShots() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(18);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AwayAvgPasses() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(19);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMatch_AwayPossession() {
		return (EAttribute) matchEClass.getEStructuralFeatures().get(20);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTableEntry() {
		return tableEntryEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getTableEntry_Team() {
		return (EReference) tableEntryEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_Played() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_Won() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_Drawn() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_Lost() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_GoalsFor() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_GoalsAgainst() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTableEntry_Points() {
		return (EAttribute) tableEntryEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getOutfieldPlayer() {
		return outfieldPlayerEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getOutfieldPlayer_Shooting() {
		return (EAttribute) outfieldPlayerEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getOutfieldPlayer_Defending() {
		return (EAttribute) outfieldPlayerEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getOutfieldPlayer_Position() {
		return (EAttribute) outfieldPlayerEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getOutfieldPlayer__RatingsInRange__DiagnosticChain_Map() {
		return outfieldPlayerEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getGoalKeeper() {
		return goalKeeperEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getGoalKeeper_Goalkeeping() {
		return (EAttribute) goalKeeperEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EOperation getGoalKeeper__GoalkeepingInRange__DiagnosticChain_Map() {
		return goalKeeperEClass.getEOperations().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getPosition() {
		return positionEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getFormation() {
		return formationEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getPassingStyle() {
		return passingStyleEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FootballMMFactory getFootballMMFactory() {
		return (FootballMMFactory) getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated)
			return;
		isCreated = true;

		// Create classes and their features
		teamEClass = createEClass(TEAM);
		createEAttribute(teamEClass, TEAM__NAME);
		createEReference(teamEClass, TEAM__PLAYER);
		createEReference(teamEClass, TEAM__TACTICS);
		createEOperation(teamEClass, TEAM___ONE_GOALKEEPER__DIAGNOSTICCHAIN_MAP);

		playerEClass = createEClass(PLAYER);
		createEAttribute(playerEClass, PLAYER__ID);
		createEAttribute(playerEClass, PLAYER__PASSING);
		createEOperation(playerEClass, PLAYER___PASSING_IN_RANGE__DIAGNOSTICCHAIN_MAP);

		tacticsEClass = createEClass(TACTICS);
		createEAttribute(tacticsEClass, TACTICS__FORMATION);
		createEAttribute(tacticsEClass, TACTICS__DEPTH);
		createEAttribute(tacticsEClass, TACTICS__PASSING_STYLE);

		leagueEClass = createEClass(LEAGUE);
		createEAttribute(leagueEClass, LEAGUE__NAME);
		createEReference(leagueEClass, LEAGUE__TEAM);
		createEAttribute(leagueEClass, LEAGUE__NUM_OF_LEGS);
		createEAttribute(leagueEClass, LEAGUE__NUM_OF_RUNS);
		createEReference(leagueEClass, LEAGUE__MATCH);
		createEReference(leagueEClass, LEAGUE__TABLE);
		createEOperation(leagueEClass, LEAGUE___POSITIVE_RUNS__DIAGNOSTICCHAIN_MAP);
		createEOperation(leagueEClass, LEAGUE___UNIQUE_TEAM_NAMES__DIAGNOSTICCHAIN_MAP);
		createEOperation(leagueEClass, LEAGUE___EVEN_TEAMS__DIAGNOSTICCHAIN_MAP);
		createEOperation(leagueEClass, LEAGUE___VALID_LEGS__DIAGNOSTICCHAIN_MAP);

		matchEClass = createEClass(MATCH);
		createEAttribute(matchEClass, MATCH__MATCH_ID);
		createEAttribute(matchEClass, MATCH__ROUND);
		createEReference(matchEClass, MATCH__HOME_TEAM);
		createEReference(matchEClass, MATCH__AWAY_TEAM);
		createEAttribute(matchEClass, MATCH__IS_PLAYED);
		createEAttribute(matchEClass, MATCH__HOME_GOALS);
		createEAttribute(matchEClass, MATCH__AWAY_GOALS);
		createEAttribute(matchEClass, MATCH__HOME_WIN_RATE);
		createEAttribute(matchEClass, MATCH__DRAW_RATE);
		createEAttribute(matchEClass, MATCH__AWAY_WIN_RATE);
		createEAttribute(matchEClass, MATCH__AVG_GOALS);
		createEAttribute(matchEClass, MATCH__AVG_SHOTS);
		createEAttribute(matchEClass, MATCH__AVG_PASSES);
		createEAttribute(matchEClass, MATCH__HOME_AVG_GOALS);
		createEAttribute(matchEClass, MATCH__HOME_AVG_SHOTS);
		createEAttribute(matchEClass, MATCH__HOME_AVG_PASSES);
		createEAttribute(matchEClass, MATCH__HOME_POSSESSION);
		createEAttribute(matchEClass, MATCH__AWAY_AVG_GOALS);
		createEAttribute(matchEClass, MATCH__AWAY_AVG_SHOTS);
		createEAttribute(matchEClass, MATCH__AWAY_AVG_PASSES);
		createEAttribute(matchEClass, MATCH__AWAY_POSSESSION);

		tableEntryEClass = createEClass(TABLE_ENTRY);
		createEReference(tableEntryEClass, TABLE_ENTRY__TEAM);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__PLAYED);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__WON);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__DRAWN);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__LOST);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__GOALS_FOR);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__GOALS_AGAINST);
		createEAttribute(tableEntryEClass, TABLE_ENTRY__POINTS);

		outfieldPlayerEClass = createEClass(OUTFIELD_PLAYER);
		createEAttribute(outfieldPlayerEClass, OUTFIELD_PLAYER__SHOOTING);
		createEAttribute(outfieldPlayerEClass, OUTFIELD_PLAYER__DEFENDING);
		createEAttribute(outfieldPlayerEClass, OUTFIELD_PLAYER__POSITION);
		createEOperation(outfieldPlayerEClass, OUTFIELD_PLAYER___RATINGS_IN_RANGE__DIAGNOSTICCHAIN_MAP);

		goalKeeperEClass = createEClass(GOAL_KEEPER);
		createEAttribute(goalKeeperEClass, GOAL_KEEPER__GOALKEEPING);
		createEOperation(goalKeeperEClass, GOAL_KEEPER___GOALKEEPING_IN_RANGE__DIAGNOSTICCHAIN_MAP);

		// Create enums
		positionEEnum = createEEnum(POSITION);
		formationEEnum = createEEnum(FORMATION);
		passingStyleEEnum = createEEnum(PASSING_STYLE);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized)
			return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		outfieldPlayerEClass.getESuperTypes().add(this.getPlayer());
		goalKeeperEClass.getESuperTypes().add(this.getPlayer());

		// Initialize classes, features, and operations; add parameters
		initEClass(teamEClass, Team.class, "Team", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTeam_Name(), ecorePackage.getEString(), "name", null, 1, 1, Team.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getTeam_Player(), this.getPlayer(), null, "player", null, 11, 11, Team.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEReference(getTeam_Tactics(), this.getTactics(), null, "tactics", null, 1, 1, Team.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);

		EOperation op = initEOperation(getTeam__OneGoalkeeper__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"oneGoalkeeper", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		EGenericType g1 = createEGenericType(ecorePackage.getEMap());
		EGenericType g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(playerEClass, Player.class, "Player", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getPlayer_Id(), ecorePackage.getEInt(), "id", null, 1, 1, Player.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getPlayer_Passing(), ecorePackage.getEInt(), "passing", null, 1, 1, Player.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getPlayer__PassingInRange__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"passingInRange", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(tacticsEClass, Tactics.class, "Tactics", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTactics_Formation(), this.getFormation(), "formation", null, 1, 1, Tactics.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTactics_Depth(), ecorePackage.getEInt(), "depth", null, 1, 1, Tactics.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTactics_PassingStyle(), this.getPassingStyle(), "passingStyle", null, 1, 1, Tactics.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(leagueEClass, League.class, "League", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getLeague_Name(), ecorePackage.getEString(), "name", null, 1, 1, League.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLeague_Team(), this.getTeam(), null, "team", null, 2, -1, League.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEAttribute(getLeague_NumOfLegs(), ecorePackage.getEInt(), "numOfLegs", null, 1, 1, League.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getLeague_NumOfRuns(), ecorePackage.getEInt(), "numOfRuns", null, 1, 1, League.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getLeague_Match(), this.getMatch(), null, "match", null, 0, -1, League.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEReference(getLeague_Table(), this.getTableEntry(), null, "table", null, 0, -1, League.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);

		op = initEOperation(getLeague__PositiveRuns__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "positiveRuns",
				0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getLeague__UniqueTeamNames__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"uniqueTeamNames", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getLeague__EvenTeams__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "evenTeams", 0, 1,
				IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		op = initEOperation(getLeague__ValidLegs__DiagnosticChain_Map(), ecorePackage.getEBoolean(), "validLegs", 0, 1,
				IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(matchEClass, Match.class, "Match", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getMatch_MatchId(), ecorePackage.getEInt(), "matchId", null, 1, 1, Match.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_Round(), ecorePackage.getEInt(), "round", null, 1, 1, Match.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getMatch_HomeTeam(), this.getTeam(), null, "homeTeam", null, 1, 1, Match.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEReference(getMatch_AwayTeam(), this.getTeam(), null, "awayTeam", null, 1, 1, Match.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEAttribute(getMatch_IsPlayed(), ecorePackage.getEBoolean(), "isPlayed", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_HomeGoals(), ecorePackage.getEInt(), "homeGoals", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AwayGoals(), ecorePackage.getEInt(), "awayGoals", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_HomeWinRate(), ecorePackage.getEDouble(), "homeWinRate", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_DrawRate(), ecorePackage.getEDouble(), "drawRate", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AwayWinRate(), ecorePackage.getEDouble(), "awayWinRate", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AvgGoals(), ecorePackage.getEDouble(), "avgGoals", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AvgShots(), ecorePackage.getEDouble(), "avgShots", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AvgPasses(), ecorePackage.getEDouble(), "avgPasses", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_HomeAvgGoals(), ecorePackage.getEDouble(), "homeAvgGoals", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_HomeAvgShots(), ecorePackage.getEDouble(), "homeAvgShots", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_HomeAvgPasses(), ecorePackage.getEDouble(), "homeAvgPasses", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_HomePossession(), ecorePackage.getEDouble(), "homePossession", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AwayAvgGoals(), ecorePackage.getEDouble(), "awayAvgGoals", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AwayAvgShots(), ecorePackage.getEDouble(), "awayAvgShots", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AwayAvgPasses(), ecorePackage.getEDouble(), "awayAvgPasses", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMatch_AwayPossession(), ecorePackage.getEDouble(), "awayPossession", null, 1, 1, Match.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(tableEntryEClass, TableEntry.class, "TableEntry", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEReference(getTableEntry_Team(), this.getTeam(), null, "team", null, 0, 1, TableEntry.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED,
				IS_ORDERED);
		initEAttribute(getTableEntry_Played(), ecorePackage.getEInt(), "played", null, 1, 1, TableEntry.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableEntry_Won(), ecorePackage.getEInt(), "won", null, 1, 1, TableEntry.class, !IS_TRANSIENT,
				!IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableEntry_Drawn(), ecorePackage.getEInt(), "drawn", null, 1, 1, TableEntry.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableEntry_Lost(), ecorePackage.getEInt(), "lost", null, 1, 1, TableEntry.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableEntry_GoalsFor(), ecorePackage.getEInt(), "goalsFor", null, 1, 1, TableEntry.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableEntry_GoalsAgainst(), ecorePackage.getEInt(), "goalsAgainst", null, 1, 1,
				TableEntry.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getTableEntry_Points(), ecorePackage.getEInt(), "points", null, 1, 1, TableEntry.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(outfieldPlayerEClass, OutfieldPlayer.class, "OutfieldPlayer", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getOutfieldPlayer_Shooting(), ecorePackage.getEInt(), "shooting", null, 1, 1,
				OutfieldPlayer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getOutfieldPlayer_Defending(), ecorePackage.getEInt(), "defending", null, 1, 1,
				OutfieldPlayer.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE,
				!IS_DERIVED, IS_ORDERED);
		initEAttribute(getOutfieldPlayer_Position(), this.getPosition(), "position", null, 1, 1, OutfieldPlayer.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getOutfieldPlayer__RatingsInRange__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"ratingsInRange", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		initEClass(goalKeeperEClass, GoalKeeper.class, "GoalKeeper", !IS_ABSTRACT, !IS_INTERFACE,
				IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getGoalKeeper_Goalkeeping(), ecorePackage.getEInt(), "goalkeeping", null, 1, 1, GoalKeeper.class,
				!IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		op = initEOperation(getGoalKeeper__GoalkeepingInRange__DiagnosticChain_Map(), ecorePackage.getEBoolean(),
				"goalkeepingInRange", 0, 1, IS_UNIQUE, IS_ORDERED);
		addEParameter(op, ecorePackage.getEDiagnosticChain(), "diagnostics", 0, 1, IS_UNIQUE, IS_ORDERED);
		g1 = createEGenericType(ecorePackage.getEMap());
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		g2 = createEGenericType(ecorePackage.getEJavaObject());
		g1.getETypeArguments().add(g2);
		addEParameter(op, g1, "context", 0, 1, IS_UNIQUE, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(positionEEnum, Position.class, "Position");
		addEEnumLiteral(positionEEnum, Position.DEFENDER);
		addEEnumLiteral(positionEEnum, Position.MIDFIELDER);
		addEEnumLiteral(positionEEnum, Position.ATTACKER);

		initEEnum(formationEEnum, Formation.class, "Formation");
		addEEnumLiteral(formationEEnum, Formation.F442);
		addEEnumLiteral(formationEEnum, Formation.F433);
		addEEnumLiteral(formationEEnum, Formation.F352);

		initEEnum(passingStyleEEnum, PassingStyle.class, "PassingStyle");
		addEEnumLiteral(passingStyleEEnum, PassingStyle.LONGBALLS);
		addEEnumLiteral(passingStyleEEnum, PassingStyle.ONE_TOUCH);
		addEEnumLiteral(passingStyleEEnum, PassingStyle.TARGET_MAN);

		// Create resource
		createResource(eNS_URI);

		// Create annotations
		// http://www.eclipse.org/emf/2002/Ecore
		createEcoreAnnotations();
		// http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot
		createPivotAnnotations();
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createEcoreAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore";
		addAnnotation(this, source, new String[] {});
		addAnnotation(teamEClass, source, new String[] { "constraints", "oneGoalkeeper" });
		addAnnotation(playerEClass, source, new String[] { "constraints", "passingInRange" });
		addAnnotation(leagueEClass, source, new String[] { "constraints", "validLegs" });
		addAnnotation(outfieldPlayerEClass, source, new String[] { "constraints", "ratingsInRange" });
		addAnnotation(goalKeeperEClass, source, new String[] { "constraints", "goalkeepingInRange" });
	}

	/**
	 * Initializes the annotations for <b>http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot</b>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void createPivotAnnotations() {
		String source = "http://www.eclipse.org/emf/2002/Ecore/OCL/Pivot";
		addAnnotation(getTeam__OneGoalkeeper__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tplayer->selectByKind(GoalKeeper)->size() = 1" });
		addAnnotation(getPlayer__PassingInRange__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tpassing >= 1 and passing <= 99" });
		addAnnotation(getLeague__PositiveRuns__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tnumOfRuns > 0" });
		addAnnotation(getLeague__UniqueTeamNames__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tteam->isUnique(name)" });
		addAnnotation(getLeague__EvenTeams__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tteam->size() >= 2 and team->size().mod(2) = 0" });
		addAnnotation(getLeague__ValidLegs__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tnumOfLegs = 1 or numOfLegs = 2" });
		addAnnotation(getOutfieldPlayer__RatingsInRange__DiagnosticChain_Map(), source, new String[] { "body",
				"\n        \tshooting >= 1 and shooting <= 99 and defending >= 1 and defending <= 99" });
		addAnnotation(getGoalKeeper__GoalkeepingInRange__DiagnosticChain_Map(), source,
				new String[] { "body", "\n\t\t\tgoalkeeping >= 1 and goalkeeping <= 99" });
	}

} //FootballMMPackageImpl
