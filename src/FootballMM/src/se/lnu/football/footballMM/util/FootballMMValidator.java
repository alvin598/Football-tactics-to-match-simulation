/**
 */
package se.lnu.football.footballMM.util;

import java.util.Map;

import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.EObjectValidator;

import se.lnu.football.footballMM.*;

/**
 * <!-- begin-user-doc -->
 * The <b>Validator</b> for the model.
 * <!-- end-user-doc -->
 * @see se.lnu.football.footballMM.FootballMMPackage
 * @generated
 */
public class FootballMMValidator extends EObjectValidator {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final FootballMMValidator INSTANCE = new FootballMMValidator();

	/**
	 * A constant for the {@link org.eclipse.emf.common.util.Diagnostic#getSource() source} of diagnostic {@link org.eclipse.emf.common.util.Diagnostic#getCode() codes} from this package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.common.util.Diagnostic#getSource()
	 * @see org.eclipse.emf.common.util.Diagnostic#getCode()
	 * @generated
	 */
	public static final String DIAGNOSTIC_SOURCE = "se.lnu.football.footballMM";

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'One Goalkeeper' of 'Team'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int TEAM__ONE_GOALKEEPER = 1;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Passing In Range' of 'Player'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int PLAYER__PASSING_IN_RANGE = 2;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Positive Runs' of 'League'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LEAGUE__POSITIVE_RUNS = 3;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Unique Team Names' of 'League'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LEAGUE__UNIQUE_TEAM_NAMES = 4;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Even Teams' of 'League'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LEAGUE__EVEN_TEAMS = 5;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Valid Legs' of 'League'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int LEAGUE__VALID_LEGS = 6;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Ratings In Range' of 'Outfield Player'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int OUTFIELD_PLAYER__RATINGS_IN_RANGE = 7;

	/**
	 * The {@link org.eclipse.emf.common.util.Diagnostic#getCode() code} for constraint 'Goalkeeping In Range' of 'Goal Keeper'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final int GOAL_KEEPER__GOALKEEPING_IN_RANGE = 8;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final int GENERATED_DIAGNOSTIC_CODE_COUNT = 8;

	/**
	 * A constant with a fixed name that can be used as the base value for additional hand written constants in a derived class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static final int DIAGNOSTIC_CODE_COUNT = GENERATED_DIAGNOSTIC_CODE_COUNT;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public FootballMMValidator() {
		super();
	}

	/**
	 * Returns the package of this validator switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EPackage getEPackage() {
		return FootballMMPackage.eINSTANCE;
	}

	/**
	 * Calls <code>validateXXX</code> for the corresponding classifier of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected boolean validate(int classifierID, Object value, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		switch (classifierID) {
		case FootballMMPackage.TEAM:
			return validateTeam((Team) value, diagnostics, context);
		case FootballMMPackage.PLAYER:
			return validatePlayer((Player) value, diagnostics, context);
		case FootballMMPackage.TACTICS:
			return validateTactics((Tactics) value, diagnostics, context);
		case FootballMMPackage.LEAGUE:
			return validateLeague((League) value, diagnostics, context);
		case FootballMMPackage.MATCH:
			return validateMatch((Match) value, diagnostics, context);
		case FootballMMPackage.TABLE_ENTRY:
			return validateTableEntry((TableEntry) value, diagnostics, context);
		case FootballMMPackage.OUTFIELD_PLAYER:
			return validateOutfieldPlayer((OutfieldPlayer) value, diagnostics, context);
		case FootballMMPackage.GOAL_KEEPER:
			return validateGoalKeeper((GoalKeeper) value, diagnostics, context);
		case FootballMMPackage.POSITION:
			return validatePosition((Position) value, diagnostics, context);
		case FootballMMPackage.FORMATION:
			return validateFormation((Formation) value, diagnostics, context);
		case FootballMMPackage.PASSING_STYLE:
			return validatePassingStyle((PassingStyle) value, diagnostics, context);
		default:
			return true;
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTeam(Team team, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(team, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(team, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateTeam_oneGoalkeeper(team, diagnostics, context);
		return result;
	}

	/**
	 * Validates the oneGoalkeeper constraint of '<em>Team</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTeam_oneGoalkeeper(Team team, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return team.oneGoalkeeper(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePlayer(Player player, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(player, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(player, diagnostics, context);
		if (result || diagnostics != null)
			result &= validatePlayer_passingInRange(player, diagnostics, context);
		return result;
	}

	/**
	 * Validates the passingInRange constraint of '<em>Player</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePlayer_passingInRange(Player player, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return player.passingInRange(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTactics(Tactics tactics, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(tactics, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLeague(League league, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(league, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateLeague_validLegs(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateLeague_positiveRuns(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateLeague_uniqueTeamNames(league, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateLeague_evenTeams(league, diagnostics, context);
		return result;
	}

	/**
	 * Validates the validLegs constraint of '<em>League</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLeague_validLegs(League league, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return league.validLegs(diagnostics, context);
	}

	/**
	 * Validates the positiveRuns constraint of '<em>League</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLeague_positiveRuns(League league, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return league.positiveRuns(diagnostics, context);
	}

	/**
	 * Validates the uniqueTeamNames constraint of '<em>League</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLeague_uniqueTeamNames(League league, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return league.uniqueTeamNames(diagnostics, context);
	}

	/**
	 * Validates the evenTeams constraint of '<em>League</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateLeague_evenTeams(League league, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return league.evenTeams(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateMatch(Match match, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(match, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateTableEntry(TableEntry tableEntry, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return validate_EveryDefaultConstraint(tableEntry, diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutfieldPlayer(OutfieldPlayer outfieldPlayer, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		if (!validate_NoCircularContainment(outfieldPlayer, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validatePlayer_passingInRange(outfieldPlayer, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateOutfieldPlayer_ratingsInRange(outfieldPlayer, diagnostics, context);
		return result;
	}

	/**
	 * Validates the ratingsInRange constraint of '<em>Outfield Player</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateOutfieldPlayer_ratingsInRange(OutfieldPlayer outfieldPlayer, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return outfieldPlayer.ratingsInRange(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateGoalKeeper(GoalKeeper goalKeeper, DiagnosticChain diagnostics, Map<Object, Object> context) {
		if (!validate_NoCircularContainment(goalKeeper, diagnostics, context))
			return false;
		boolean result = validate_EveryMultiplicityConforms(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryDataValueConforms(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryReferenceIsContained(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryBidirectionalReferenceIsPaired(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryProxyResolves(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_UniqueID(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryKeyUnique(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validate_EveryMapEntryUnique(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validatePlayer_passingInRange(goalKeeper, diagnostics, context);
		if (result || diagnostics != null)
			result &= validateGoalKeeper_goalkeepingInRange(goalKeeper, diagnostics, context);
		return result;
	}

	/**
	 * Validates the goalkeepingInRange constraint of '<em>Goal Keeper</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateGoalKeeper_goalkeepingInRange(GoalKeeper goalKeeper, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return goalKeeper.goalkeepingInRange(diagnostics, context);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePosition(Position position, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validateFormation(Formation formation, DiagnosticChain diagnostics, Map<Object, Object> context) {
		return true;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public boolean validatePassingStyle(PassingStyle passingStyle, DiagnosticChain diagnostics,
			Map<Object, Object> context) {
		return true;
	}

	/**
	 * Returns the resource locator that will be used to fetch messages for this validator's diagnostics.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		// TODO
		// Specialize this to return a resource locator for messages specific to this validator.
		// Ensure that you remove @generated or mark it @generated NOT
		return super.getResourceLocator();
	}

} //FootballMMValidator
