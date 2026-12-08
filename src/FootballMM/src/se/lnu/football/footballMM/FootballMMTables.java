/*******************************************************************************
 *************************************************************************
 * This code is 100% auto-generated
 * from:
 *   /FootballMM/model/footballMM.ecore
 * using:
 *   /FootballMM/model/footballMM.genmodel
 *   org.eclipse.ocl.examples.codegen.oclinecore.OCLinEcoreTables
 *
 * Do not edit it.
 *******************************************************************************/
package se.lnu.football.footballMM;

import org.eclipse.emf.ecore.EcorePackage;
import org.eclipse.ocl.pivot.ids.ClassId;
import org.eclipse.ocl.pivot.ids.CollectionTypeId;
import org.eclipse.ocl.pivot.ids.DataTypeId;
import org.eclipse.ocl.pivot.ids.EnumerationId;
import org.eclipse.ocl.pivot.ids.IdManager;
import org.eclipse.ocl.pivot.ids.NsURIPackageId;
import org.eclipse.ocl.pivot.ids.RootPackageId;
import org.eclipse.ocl.pivot.ids.TypeId;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumeration;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorEnumerationLiteral;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorPackage;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreExecutorType;
import org.eclipse.ocl.pivot.internal.library.ecore.EcoreLibraryOppositeProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorFragment;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorOperation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorProperty;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorPropertyWithImplementation;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorStandardLibrary;
import org.eclipse.ocl.pivot.internal.library.executor.ExecutorType;
import org.eclipse.ocl.pivot.oclstdlib.OCLstdlibTables;
import org.eclipse.ocl.pivot.utilities.AbstractTables;
import org.eclipse.ocl.pivot.utilities.ValueUtil;
import org.eclipse.ocl.pivot.values.IntegerValue;
// import se.lnu.football.footballMM.FootballMMPackage;
// import se.lnu.football.footballMM.FootballMMTables;

/**
 * FootballMMTables provides the dispatch tables for the footballMM for use by the OCL dispatcher.
 *
 * In order to ensure correct static initialization, a top level class element must be accessed
 * before any nested class element. Therefore an access to PACKAGE.getClass() is recommended.
 */
public class FootballMMTables extends AbstractTables
{
	static {
		Init.initStart();
	}

	/**
	 *	The package descriptor for the package.
	 */
	public static final EcoreExecutorPackage PACKAGE = new EcoreExecutorPackage(FootballMMPackage.eINSTANCE);

	/**
	 *	The library of all packages and types.
	 */
	public static final ExecutorStandardLibrary LIBRARY = OCLstdlibTables.LIBRARY;

	/**
	 *	Constants used by auto-generated code.
	 */
	public static final /*@NonInvalid*/ RootPackageId PACKid_$metamodel$ = IdManager.getRootPackageId("$metamodel$");
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_lnu_se_s_4dt903_s_football = IdManager.getNsURIPackageId("http://lnu.se/4dt903/football", null, FootballMMPackage.eINSTANCE);
	public static final /*@NonInvalid*/ NsURIPackageId PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore = IdManager.getNsURIPackageId("http://www.eclipse.org/emf/2002/Ecore", null, EcorePackage.eINSTANCE);
	public static final /*@NonInvalid*/ ClassId CLSSid_Class = FootballMMTables.PACKid_$metamodel$.getClassId("Class", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_GoalKeeper = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("GoalKeeper", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_League = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("League", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Match = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("Match", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_OutfieldPlayer = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("OutfieldPlayer", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Player = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("Player", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_TableEntry = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("TableEntry", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Tactics = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("Tactics", 0);
	public static final /*@NonInvalid*/ ClassId CLSSid_Team = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getClassId("Team", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EDouble = FootballMMTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EDouble", 0);
	public static final /*@NonInvalid*/ DataTypeId DATAid_EInt = FootballMMTables.PACKid_http_c_s_s_www_eclipse_org_s_emf_s_2002_s_Ecore.getDataTypeId("EInt", 0);
	public static final /*@NonInvalid*/ EnumerationId ENUMid_Formation = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getEnumerationId("Formation");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_PassingStyle = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getEnumerationId("PassingStyle");
	public static final /*@NonInvalid*/ EnumerationId ENUMid_Position = FootballMMTables.PACKid_http_c_s_s_lnu_se_s_4dt903_s_football.getEnumerationId("Position");
	public static final /*@NonInvalid*/ IntegerValue INT_0 = ValueUtil.integerValueOf("0");
	public static final /*@NonInvalid*/ IntegerValue INT_1 = ValueUtil.integerValueOf("1");
	public static final /*@NonInvalid*/ IntegerValue INT_2 = ValueUtil.integerValueOf("2");
	public static final /*@NonInvalid*/ IntegerValue INT_99 = ValueUtil.integerValueOf("99");
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_Match = TypeId.BAG.getSpecializedId(FootballMMTables.CLSSid_Match, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId BAG_CLSSid_TableEntry = TypeId.BAG.getSpecializedId(FootballMMTables.CLSSid_TableEntry, false, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_GoalKeeper = TypeId.ORDERED_SET.getSpecializedId(FootballMMTables.CLSSid_GoalKeeper, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Match = TypeId.ORDERED_SET.getSpecializedId(FootballMMTables.CLSSid_Match, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Player = TypeId.ORDERED_SET.getSpecializedId(FootballMMTables.CLSSid_Player, true, ValueUtil.integerValueOf(11), ValueUtil.integerValueOf(11));
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_TableEntry = TypeId.ORDERED_SET.getSpecializedId(FootballMMTables.CLSSid_TableEntry, true, ValueUtil.ZERO_VALUE, ValueUtil.UNLIMITED_VALUE);
	public static final /*@NonInvalid*/ CollectionTypeId ORD_CLSSid_Team = TypeId.ORDERED_SET.getSpecializedId(FootballMMTables.CLSSid_Team, true, ValueUtil.integerValueOf(2), ValueUtil.UNLIMITED_VALUE);

	/**
	 *	The type parameters for templated types and operations.
	 */
	public static class TypeParameters {
		static {
			Init.initStart();
			FootballMMTables.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::TypeParameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The type descriptors for each type.
	 */
	public static class Types {
		static {
			Init.initStart();
			TypeParameters.init();
		}

		public static final EcoreExecutorEnumeration _Formation = new EcoreExecutorEnumeration(FootballMMPackage.Literals.FORMATION, PACKAGE, 0);
		public static final EcoreExecutorType _GoalKeeper = new EcoreExecutorType(FootballMMPackage.Literals.GOAL_KEEPER, PACKAGE, 0);
		public static final EcoreExecutorType _League = new EcoreExecutorType(FootballMMPackage.Literals.LEAGUE, PACKAGE, 0);
		public static final EcoreExecutorType _Match = new EcoreExecutorType(FootballMMPackage.Literals.MATCH, PACKAGE, 0);
		public static final EcoreExecutorType _OutfieldPlayer = new EcoreExecutorType(FootballMMPackage.Literals.OUTFIELD_PLAYER, PACKAGE, 0);
		public static final EcoreExecutorEnumeration _PassingStyle = new EcoreExecutorEnumeration(FootballMMPackage.Literals.PASSING_STYLE, PACKAGE, 0);
		public static final EcoreExecutorType _Player = new EcoreExecutorType(FootballMMPackage.Literals.PLAYER, PACKAGE, 0 | ExecutorType.ABSTRACT);
		public static final EcoreExecutorEnumeration _Position = new EcoreExecutorEnumeration(FootballMMPackage.Literals.POSITION, PACKAGE, 0);
		public static final EcoreExecutorType _TableEntry = new EcoreExecutorType(FootballMMPackage.Literals.TABLE_ENTRY, PACKAGE, 0);
		public static final EcoreExecutorType _Tactics = new EcoreExecutorType(FootballMMPackage.Literals.TACTICS, PACKAGE, 0);
		public static final EcoreExecutorType _Team = new EcoreExecutorType(FootballMMPackage.Literals.TEAM, PACKAGE, 0);

		private static final EcoreExecutorType /*@NonNull*/ [] types = {
			_Formation,
			_GoalKeeper,
			_League,
			_Match,
			_OutfieldPlayer,
			_PassingStyle,
			_Player,
			_Position,
			_TableEntry,
			_Tactics,
			_Team
		};

		/*
		 *	Install the type descriptors in the package descriptor.
		 */
		static {
			PACKAGE.init(LIBRARY, types);
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::Types and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragment descriptors for the local elements of each type and its supertypes.
	 */
	public static class Fragments {
		static {
			Init.initStart();
			Types.init();
		}

		private static final ExecutorFragment _Formation__Formation = new ExecutorFragment(Types._Formation, FootballMMTables.Types._Formation);
		private static final ExecutorFragment _Formation__OclAny = new ExecutorFragment(Types._Formation, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Formation__OclElement = new ExecutorFragment(Types._Formation, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Formation__OclEnumeration = new ExecutorFragment(Types._Formation, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _Formation__OclType = new ExecutorFragment(Types._Formation, OCLstdlibTables.Types._OclType);

		private static final ExecutorFragment _GoalKeeper__GoalKeeper = new ExecutorFragment(Types._GoalKeeper, FootballMMTables.Types._GoalKeeper);
		private static final ExecutorFragment _GoalKeeper__OclAny = new ExecutorFragment(Types._GoalKeeper, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _GoalKeeper__OclElement = new ExecutorFragment(Types._GoalKeeper, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _GoalKeeper__Player = new ExecutorFragment(Types._GoalKeeper, FootballMMTables.Types._Player);

		private static final ExecutorFragment _League__League = new ExecutorFragment(Types._League, FootballMMTables.Types._League);
		private static final ExecutorFragment _League__OclAny = new ExecutorFragment(Types._League, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _League__OclElement = new ExecutorFragment(Types._League, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _Match__Match = new ExecutorFragment(Types._Match, FootballMMTables.Types._Match);
		private static final ExecutorFragment _Match__OclAny = new ExecutorFragment(Types._Match, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Match__OclElement = new ExecutorFragment(Types._Match, OCLstdlibTables.Types._OclElement);

		private static final ExecutorFragment _OutfieldPlayer__OclAny = new ExecutorFragment(Types._OutfieldPlayer, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _OutfieldPlayer__OclElement = new ExecutorFragment(Types._OutfieldPlayer, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _OutfieldPlayer__OutfieldPlayer = new ExecutorFragment(Types._OutfieldPlayer, FootballMMTables.Types._OutfieldPlayer);
		private static final ExecutorFragment _OutfieldPlayer__Player = new ExecutorFragment(Types._OutfieldPlayer, FootballMMTables.Types._Player);

		private static final ExecutorFragment _PassingStyle__OclAny = new ExecutorFragment(Types._PassingStyle, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _PassingStyle__OclElement = new ExecutorFragment(Types._PassingStyle, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _PassingStyle__OclEnumeration = new ExecutorFragment(Types._PassingStyle, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _PassingStyle__OclType = new ExecutorFragment(Types._PassingStyle, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _PassingStyle__PassingStyle = new ExecutorFragment(Types._PassingStyle, FootballMMTables.Types._PassingStyle);

		private static final ExecutorFragment _Player__OclAny = new ExecutorFragment(Types._Player, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Player__OclElement = new ExecutorFragment(Types._Player, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Player__Player = new ExecutorFragment(Types._Player, FootballMMTables.Types._Player);

		private static final ExecutorFragment _Position__OclAny = new ExecutorFragment(Types._Position, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Position__OclElement = new ExecutorFragment(Types._Position, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Position__OclEnumeration = new ExecutorFragment(Types._Position, OCLstdlibTables.Types._OclEnumeration);
		private static final ExecutorFragment _Position__OclType = new ExecutorFragment(Types._Position, OCLstdlibTables.Types._OclType);
		private static final ExecutorFragment _Position__Position = new ExecutorFragment(Types._Position, FootballMMTables.Types._Position);

		private static final ExecutorFragment _TableEntry__OclAny = new ExecutorFragment(Types._TableEntry, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _TableEntry__OclElement = new ExecutorFragment(Types._TableEntry, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _TableEntry__TableEntry = new ExecutorFragment(Types._TableEntry, FootballMMTables.Types._TableEntry);

		private static final ExecutorFragment _Tactics__OclAny = new ExecutorFragment(Types._Tactics, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Tactics__OclElement = new ExecutorFragment(Types._Tactics, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Tactics__Tactics = new ExecutorFragment(Types._Tactics, FootballMMTables.Types._Tactics);

		private static final ExecutorFragment _Team__OclAny = new ExecutorFragment(Types._Team, OCLstdlibTables.Types._OclAny);
		private static final ExecutorFragment _Team__OclElement = new ExecutorFragment(Types._Team, OCLstdlibTables.Types._OclElement);
		private static final ExecutorFragment _Team__Team = new ExecutorFragment(Types._Team, FootballMMTables.Types._Team);

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::Fragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The parameter lists shared by operations.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Parameters {
		static {
			Init.initStart();
			Fragments.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::Parameters and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The operation descriptors for each operation of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Operations {
		static {
			Init.initStart();
			Parameters.init();
		}

		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::Operations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The property descriptors for each property of each type.
	 *
	 * @noextend This class is not intended to be subclassed by clients.
	 * @noinstantiate This class is not intended to be instantiated by clients.
	 * @noreference This class is not intended to be referenced by clients.
	 */
	public static class Properties {
		static {
			Init.initStart();
			Operations.init();
		}


		public static final ExecutorProperty _GoalKeeper__goalkeeping = new EcoreExecutorProperty(FootballMMPackage.Literals.GOAL_KEEPER__GOALKEEPING, Types._GoalKeeper, 0);

		public static final ExecutorProperty _League__match = new EcoreExecutorProperty(FootballMMPackage.Literals.LEAGUE__MATCH, Types._League, 0);
		public static final ExecutorProperty _League__name = new EcoreExecutorProperty(FootballMMPackage.Literals.LEAGUE__NAME, Types._League, 1);
		public static final ExecutorProperty _League__numOfLegs = new EcoreExecutorProperty(FootballMMPackage.Literals.LEAGUE__NUM_OF_LEGS, Types._League, 2);
		public static final ExecutorProperty _League__numOfRuns = new EcoreExecutorProperty(FootballMMPackage.Literals.LEAGUE__NUM_OF_RUNS, Types._League, 3);
		public static final ExecutorProperty _League__table = new EcoreExecutorProperty(FootballMMPackage.Literals.LEAGUE__TABLE, Types._League, 4);
		public static final ExecutorProperty _League__team = new EcoreExecutorProperty(FootballMMPackage.Literals.LEAGUE__TEAM, Types._League, 5);

		public static final ExecutorProperty _Match__avgGoals = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AVG_GOALS, Types._Match, 0);
		public static final ExecutorProperty _Match__avgPasses = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AVG_PASSES, Types._Match, 1);
		public static final ExecutorProperty _Match__avgShots = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AVG_SHOTS, Types._Match, 2);
		public static final ExecutorProperty _Match__awayAvgGoals = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_AVG_GOALS, Types._Match, 3);
		public static final ExecutorProperty _Match__awayAvgPasses = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_AVG_PASSES, Types._Match, 4);
		public static final ExecutorProperty _Match__awayAvgShots = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_AVG_SHOTS, Types._Match, 5);
		public static final ExecutorProperty _Match__awayGoals = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_GOALS, Types._Match, 6);
		public static final ExecutorProperty _Match__awayPossession = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_POSSESSION, Types._Match, 7);
		public static final ExecutorProperty _Match__awayTeam = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_TEAM, Types._Match, 8);
		public static final ExecutorProperty _Match__awayWinRate = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__AWAY_WIN_RATE, Types._Match, 9);
		public static final ExecutorProperty _Match__drawRate = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__DRAW_RATE, Types._Match, 10);
		public static final ExecutorProperty _Match__homeAvgGoals = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_AVG_GOALS, Types._Match, 11);
		public static final ExecutorProperty _Match__homeAvgPasses = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_AVG_PASSES, Types._Match, 12);
		public static final ExecutorProperty _Match__homeAvgShots = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_AVG_SHOTS, Types._Match, 13);
		public static final ExecutorProperty _Match__homeGoals = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_GOALS, Types._Match, 14);
		public static final ExecutorProperty _Match__homePossession = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_POSSESSION, Types._Match, 15);
		public static final ExecutorProperty _Match__homeTeam = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_TEAM, Types._Match, 16);
		public static final ExecutorProperty _Match__homeWinRate = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__HOME_WIN_RATE, Types._Match, 17);
		public static final ExecutorProperty _Match__isPlayed = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__IS_PLAYED, Types._Match, 18);
		public static final ExecutorProperty _Match__matchId = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__MATCH_ID, Types._Match, 19);
		public static final ExecutorProperty _Match__round = new EcoreExecutorProperty(FootballMMPackage.Literals.MATCH__ROUND, Types._Match, 20);
		public static final ExecutorProperty _Match__League__match = new ExecutorPropertyWithImplementation("League", Types._Match, 21, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.LEAGUE__MATCH));

		public static final ExecutorProperty _OutfieldPlayer__defending = new EcoreExecutorProperty(FootballMMPackage.Literals.OUTFIELD_PLAYER__DEFENDING, Types._OutfieldPlayer, 0);
		public static final ExecutorProperty _OutfieldPlayer__position = new EcoreExecutorProperty(FootballMMPackage.Literals.OUTFIELD_PLAYER__POSITION, Types._OutfieldPlayer, 1);
		public static final ExecutorProperty _OutfieldPlayer__shooting = new EcoreExecutorProperty(FootballMMPackage.Literals.OUTFIELD_PLAYER__SHOOTING, Types._OutfieldPlayer, 2);

		public static final ExecutorProperty _Player__id = new EcoreExecutorProperty(FootballMMPackage.Literals.PLAYER__ID, Types._Player, 0);
		public static final ExecutorProperty _Player__passing = new EcoreExecutorProperty(FootballMMPackage.Literals.PLAYER__PASSING, Types._Player, 1);
		public static final ExecutorProperty _Player__Team__player = new ExecutorPropertyWithImplementation("Team", Types._Player, 2, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.TEAM__PLAYER));

		public static final ExecutorProperty _TableEntry__drawn = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__DRAWN, Types._TableEntry, 0);
		public static final ExecutorProperty _TableEntry__goalsAgainst = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__GOALS_AGAINST, Types._TableEntry, 1);
		public static final ExecutorProperty _TableEntry__goalsFor = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__GOALS_FOR, Types._TableEntry, 2);
		public static final ExecutorProperty _TableEntry__lost = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__LOST, Types._TableEntry, 3);
		public static final ExecutorProperty _TableEntry__played = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__PLAYED, Types._TableEntry, 4);
		public static final ExecutorProperty _TableEntry__points = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__POINTS, Types._TableEntry, 5);
		public static final ExecutorProperty _TableEntry__team = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__TEAM, Types._TableEntry, 6);
		public static final ExecutorProperty _TableEntry__won = new EcoreExecutorProperty(FootballMMPackage.Literals.TABLE_ENTRY__WON, Types._TableEntry, 7);
		public static final ExecutorProperty _TableEntry__League__table = new ExecutorPropertyWithImplementation("League", Types._TableEntry, 8, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.LEAGUE__TABLE));

		public static final ExecutorProperty _Tactics__depth = new EcoreExecutorProperty(FootballMMPackage.Literals.TACTICS__DEPTH, Types._Tactics, 0);
		public static final ExecutorProperty _Tactics__formation = new EcoreExecutorProperty(FootballMMPackage.Literals.TACTICS__FORMATION, Types._Tactics, 1);
		public static final ExecutorProperty _Tactics__passingStyle = new EcoreExecutorProperty(FootballMMPackage.Literals.TACTICS__PASSING_STYLE, Types._Tactics, 2);
		public static final ExecutorProperty _Tactics__Team__tactics = new ExecutorPropertyWithImplementation("Team", Types._Tactics, 3, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.TEAM__TACTICS));

		public static final ExecutorProperty _Team__name = new EcoreExecutorProperty(FootballMMPackage.Literals.TEAM__NAME, Types._Team, 0);
		public static final ExecutorProperty _Team__player = new EcoreExecutorProperty(FootballMMPackage.Literals.TEAM__PLAYER, Types._Team, 1);
		public static final ExecutorProperty _Team__tactics = new EcoreExecutorProperty(FootballMMPackage.Literals.TEAM__TACTICS, Types._Team, 2);
		public static final ExecutorProperty _Team__League__team = new ExecutorPropertyWithImplementation("League", Types._Team, 3, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.LEAGUE__TEAM));
		public static final ExecutorProperty _Team__Match__awayTeam = new ExecutorPropertyWithImplementation("Match", Types._Team, 4, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.MATCH__AWAY_TEAM));
		public static final ExecutorProperty _Team__Match__homeTeam = new ExecutorPropertyWithImplementation("Match", Types._Team, 5, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.MATCH__HOME_TEAM));
		public static final ExecutorProperty _Team__TableEntry__team = new ExecutorPropertyWithImplementation("TableEntry", Types._Team, 6, new EcoreLibraryOppositeProperty(FootballMMPackage.Literals.TABLE_ENTRY__TEAM));
		static {
			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::Properties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The fragments for all base types in depth order: OclAny first, OclSelf last.
	 */
	public static class TypeFragments {
		static {
			Init.initStart();
			Properties.init();
		}

		private static final ExecutorFragment /*@NonNull*/ [] _Formation =
			{
				Fragments._Formation__OclAny /* 0 */,
				Fragments._Formation__OclElement /* 1 */,
				Fragments._Formation__OclType /* 2 */,
				Fragments._Formation__OclEnumeration /* 3 */,
				Fragments._Formation__Formation /* 4 */
			};
		private static final int /*@NonNull*/ [] __Formation = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _GoalKeeper =
			{
				Fragments._GoalKeeper__OclAny /* 0 */,
				Fragments._GoalKeeper__OclElement /* 1 */,
				Fragments._GoalKeeper__Player /* 2 */,
				Fragments._GoalKeeper__GoalKeeper /* 3 */
			};
		private static final int /*@NonNull*/ [] __GoalKeeper = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _League =
			{
				Fragments._League__OclAny /* 0 */,
				Fragments._League__OclElement /* 1 */,
				Fragments._League__League /* 2 */
			};
		private static final int /*@NonNull*/ [] __League = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Match =
			{
				Fragments._Match__OclAny /* 0 */,
				Fragments._Match__OclElement /* 1 */,
				Fragments._Match__Match /* 2 */
			};
		private static final int /*@NonNull*/ [] __Match = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _OutfieldPlayer =
			{
				Fragments._OutfieldPlayer__OclAny /* 0 */,
				Fragments._OutfieldPlayer__OclElement /* 1 */,
				Fragments._OutfieldPlayer__Player /* 2 */,
				Fragments._OutfieldPlayer__OutfieldPlayer /* 3 */
			};
		private static final int /*@NonNull*/ [] __OutfieldPlayer = { 1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _PassingStyle =
			{
				Fragments._PassingStyle__OclAny /* 0 */,
				Fragments._PassingStyle__OclElement /* 1 */,
				Fragments._PassingStyle__OclType /* 2 */,
				Fragments._PassingStyle__OclEnumeration /* 3 */,
				Fragments._PassingStyle__PassingStyle /* 4 */
			};
		private static final int /*@NonNull*/ [] __PassingStyle = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Player =
			{
				Fragments._Player__OclAny /* 0 */,
				Fragments._Player__OclElement /* 1 */,
				Fragments._Player__Player /* 2 */
			};
		private static final int /*@NonNull*/ [] __Player = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Position =
			{
				Fragments._Position__OclAny /* 0 */,
				Fragments._Position__OclElement /* 1 */,
				Fragments._Position__OclType /* 2 */,
				Fragments._Position__OclEnumeration /* 3 */,
				Fragments._Position__Position /* 4 */
			};
		private static final int /*@NonNull*/ [] __Position = { 1,1,1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _TableEntry =
			{
				Fragments._TableEntry__OclAny /* 0 */,
				Fragments._TableEntry__OclElement /* 1 */,
				Fragments._TableEntry__TableEntry /* 2 */
			};
		private static final int /*@NonNull*/ [] __TableEntry = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Tactics =
			{
				Fragments._Tactics__OclAny /* 0 */,
				Fragments._Tactics__OclElement /* 1 */,
				Fragments._Tactics__Tactics /* 2 */
			};
		private static final int /*@NonNull*/ [] __Tactics = { 1,1,1 };

		private static final ExecutorFragment /*@NonNull*/ [] _Team =
			{
				Fragments._Team__OclAny /* 0 */,
				Fragments._Team__OclElement /* 1 */,
				Fragments._Team__Team /* 2 */
			};
		private static final int /*@NonNull*/ [] __Team = { 1,1,1 };

		/**
		 *	Install the fragment descriptors in the class descriptors.
		 */
		static {
			Types._Formation.initFragments(_Formation, __Formation);
			Types._GoalKeeper.initFragments(_GoalKeeper, __GoalKeeper);
			Types._League.initFragments(_League, __League);
			Types._Match.initFragments(_Match, __Match);
			Types._OutfieldPlayer.initFragments(_OutfieldPlayer, __OutfieldPlayer);
			Types._PassingStyle.initFragments(_PassingStyle, __PassingStyle);
			Types._Player.initFragments(_Player, __Player);
			Types._Position.initFragments(_Position, __Position);
			Types._TableEntry.initFragments(_TableEntry, __TableEntry);
			Types._Tactics.initFragments(_Tactics, __Tactics);
			Types._Team.initFragments(_Team, __Team);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::TypeFragments and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local operations or local operation overrides for each fragment of each type.
	 */
	public static class FragmentOperations {
		static {
			Init.initStart();
			TypeFragments.init();
		}

		private static final ExecutorOperation /*@NonNull*/ [] _Formation__Formation = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Formation__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Formation__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Formation__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Formation__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _GoalKeeper__GoalKeeper = {};
		private static final ExecutorOperation /*@NonNull*/ [] _GoalKeeper__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _GoalKeeper__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _GoalKeeper__Player = {};

		private static final ExecutorOperation /*@NonNull*/ [] _League__League = {};
		private static final ExecutorOperation /*@NonNull*/ [] _League__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _League__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Match__Match = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Match__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Match__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _OutfieldPlayer__OutfieldPlayer = {};
		private static final ExecutorOperation /*@NonNull*/ [] _OutfieldPlayer__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OutfieldPlayer__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _OutfieldPlayer__Player = {};

		private static final ExecutorOperation /*@NonNull*/ [] _PassingStyle__PassingStyle = {};
		private static final ExecutorOperation /*@NonNull*/ [] _PassingStyle__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PassingStyle__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PassingStyle__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _PassingStyle__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Player__Player = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Player__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Player__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Position__Position = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Position__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Position__OclElement = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Position__OclEnumeration = {
			OCLstdlibTables.Operations._OclEnumeration__allInstances /* allInstances(Integer[1]) */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Position__OclType = {
			OCLstdlibTables.Operations._OclType__conformsTo /* conformsTo(OclType[?]) */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _TableEntry__TableEntry = {};
		private static final ExecutorOperation /*@NonNull*/ [] _TableEntry__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _TableEntry__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Tactics__Tactics = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Tactics__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Tactics__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		private static final ExecutorOperation /*@NonNull*/ [] _Team__Team = {};
		private static final ExecutorOperation /*@NonNull*/ [] _Team__OclAny = {
			OCLstdlibTables.Operations._OclAny___lt__gt_ /* _'<>'(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny___eq_ /* _'='(OclSelf[?]) */,
			OCLstdlibTables.Operations._OclAny__oclAsSet /* oclAsSet() */,
			OCLstdlibTables.Operations._OclAny__oclAsType /* oclAsType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInState /* oclIsInState(OclState[?]) */,
			OCLstdlibTables.Operations._OclAny__oclIsInvalid /* oclIsInvalid() */,
			OCLstdlibTables.Operations._OclAny__oclIsKindOf /* oclIsKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsNew /* oclIsNew() */,
			OCLstdlibTables.Operations._OclAny__oclIsTypeOf /* oclIsTypeOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclAny__oclIsUndefined /* oclIsUndefined() */,
			OCLstdlibTables.Operations._OclAny__0_oclLog /* oclLog() */,
			OCLstdlibTables.Operations._OclAny__1_oclLog /* oclLog(String[1]) */,
			OCLstdlibTables.Operations._OclAny__oclType /* oclType() */,
			OCLstdlibTables.Operations._OclAny__oclTypes /* oclTypes() */,
			OCLstdlibTables.Operations._OclAny__toString /* toString() */
		};
		private static final ExecutorOperation /*@NonNull*/ [] _Team__OclElement = {
			OCLstdlibTables.Operations._OclElement__allInstances /* allInstances(Integer[1]) */,
			OCLstdlibTables.Operations._OclElement__oclAsModelType /* oclAsModelType(TT)(TT[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclBase /* oclBase() */,
			OCLstdlibTables.Operations._OclElement__1_oclBase /* oclBase(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclContainer /* oclContainer() */,
			OCLstdlibTables.Operations._OclElement__oclContents /* oclContents() */,
			OCLstdlibTables.Operations._OclElement__oclExtension /* oclExtension(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__0_oclExtensions /* oclExtensions() */,
			OCLstdlibTables.Operations._OclElement__1_oclExtensions /* oclExtensions(OclStereotype[1]) */,
			OCLstdlibTables.Operations._OclElement__oclIsModelKindOf /* oclIsModelKindOf(OclType[1]) */,
			OCLstdlibTables.Operations._OclElement__oclModelType /* oclModelType() */,
			OCLstdlibTables.Operations._OclElement__oclModelTypes /* oclModelTypes() */
		};

		/*
		 *	Install the operation descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Formation__Formation.initOperations(_Formation__Formation);
			Fragments._Formation__OclAny.initOperations(_Formation__OclAny);
			Fragments._Formation__OclElement.initOperations(_Formation__OclElement);
			Fragments._Formation__OclEnumeration.initOperations(_Formation__OclEnumeration);
			Fragments._Formation__OclType.initOperations(_Formation__OclType);

			Fragments._GoalKeeper__GoalKeeper.initOperations(_GoalKeeper__GoalKeeper);
			Fragments._GoalKeeper__OclAny.initOperations(_GoalKeeper__OclAny);
			Fragments._GoalKeeper__OclElement.initOperations(_GoalKeeper__OclElement);
			Fragments._GoalKeeper__Player.initOperations(_GoalKeeper__Player);

			Fragments._League__League.initOperations(_League__League);
			Fragments._League__OclAny.initOperations(_League__OclAny);
			Fragments._League__OclElement.initOperations(_League__OclElement);

			Fragments._Match__Match.initOperations(_Match__Match);
			Fragments._Match__OclAny.initOperations(_Match__OclAny);
			Fragments._Match__OclElement.initOperations(_Match__OclElement);

			Fragments._OutfieldPlayer__OclAny.initOperations(_OutfieldPlayer__OclAny);
			Fragments._OutfieldPlayer__OclElement.initOperations(_OutfieldPlayer__OclElement);
			Fragments._OutfieldPlayer__OutfieldPlayer.initOperations(_OutfieldPlayer__OutfieldPlayer);
			Fragments._OutfieldPlayer__Player.initOperations(_OutfieldPlayer__Player);

			Fragments._PassingStyle__OclAny.initOperations(_PassingStyle__OclAny);
			Fragments._PassingStyle__OclElement.initOperations(_PassingStyle__OclElement);
			Fragments._PassingStyle__OclEnumeration.initOperations(_PassingStyle__OclEnumeration);
			Fragments._PassingStyle__OclType.initOperations(_PassingStyle__OclType);
			Fragments._PassingStyle__PassingStyle.initOperations(_PassingStyle__PassingStyle);

			Fragments._Player__OclAny.initOperations(_Player__OclAny);
			Fragments._Player__OclElement.initOperations(_Player__OclElement);
			Fragments._Player__Player.initOperations(_Player__Player);

			Fragments._Position__OclAny.initOperations(_Position__OclAny);
			Fragments._Position__OclElement.initOperations(_Position__OclElement);
			Fragments._Position__OclEnumeration.initOperations(_Position__OclEnumeration);
			Fragments._Position__OclType.initOperations(_Position__OclType);
			Fragments._Position__Position.initOperations(_Position__Position);

			Fragments._TableEntry__OclAny.initOperations(_TableEntry__OclAny);
			Fragments._TableEntry__OclElement.initOperations(_TableEntry__OclElement);
			Fragments._TableEntry__TableEntry.initOperations(_TableEntry__TableEntry);

			Fragments._Tactics__OclAny.initOperations(_Tactics__OclAny);
			Fragments._Tactics__OclElement.initOperations(_Tactics__OclElement);
			Fragments._Tactics__Tactics.initOperations(_Tactics__Tactics);

			Fragments._Team__OclAny.initOperations(_Team__OclAny);
			Fragments._Team__OclElement.initOperations(_Team__OclElement);
			Fragments._Team__Team.initOperations(_Team__Team);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::FragmentOperations and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of local properties for the local fragment of each type.
	 */
	public static class FragmentProperties {
		static {
			Init.initStart();
			FragmentOperations.init();
		}

		private static final ExecutorProperty /*@NonNull*/ [] _Formation = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _GoalKeeper = {
			FootballMMTables.Properties._GoalKeeper__goalkeeping,
			FootballMMTables.Properties._Player__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._Player__passing
		};

		private static final ExecutorProperty /*@NonNull*/ [] _League = {
			FootballMMTables.Properties._League__match,
			FootballMMTables.Properties._League__name,
			FootballMMTables.Properties._League__numOfLegs,
			FootballMMTables.Properties._League__numOfRuns,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._League__table,
			FootballMMTables.Properties._League__team
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Match = {
			FootballMMTables.Properties._Match__avgGoals,
			FootballMMTables.Properties._Match__avgPasses,
			FootballMMTables.Properties._Match__avgShots,
			FootballMMTables.Properties._Match__awayAvgGoals,
			FootballMMTables.Properties._Match__awayAvgPasses,
			FootballMMTables.Properties._Match__awayAvgShots,
			FootballMMTables.Properties._Match__awayGoals,
			FootballMMTables.Properties._Match__awayPossession,
			FootballMMTables.Properties._Match__awayTeam,
			FootballMMTables.Properties._Match__awayWinRate,
			FootballMMTables.Properties._Match__drawRate,
			FootballMMTables.Properties._Match__homeAvgGoals,
			FootballMMTables.Properties._Match__homeAvgPasses,
			FootballMMTables.Properties._Match__homeAvgShots,
			FootballMMTables.Properties._Match__homeGoals,
			FootballMMTables.Properties._Match__homePossession,
			FootballMMTables.Properties._Match__homeTeam,
			FootballMMTables.Properties._Match__homeWinRate,
			FootballMMTables.Properties._Match__isPlayed,
			FootballMMTables.Properties._Match__matchId,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._Match__round
		};

		private static final ExecutorProperty /*@NonNull*/ [] _OutfieldPlayer = {
			FootballMMTables.Properties._OutfieldPlayer__defending,
			FootballMMTables.Properties._Player__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._Player__passing,
			FootballMMTables.Properties._OutfieldPlayer__position,
			FootballMMTables.Properties._OutfieldPlayer__shooting
		};

		private static final ExecutorProperty /*@NonNull*/ [] _PassingStyle = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Player = {
			FootballMMTables.Properties._Player__id,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._Player__passing
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Position = {
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents
		};

		private static final ExecutorProperty /*@NonNull*/ [] _TableEntry = {
			FootballMMTables.Properties._TableEntry__drawn,
			FootballMMTables.Properties._TableEntry__goalsAgainst,
			FootballMMTables.Properties._TableEntry__goalsFor,
			FootballMMTables.Properties._TableEntry__lost,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._TableEntry__played,
			FootballMMTables.Properties._TableEntry__points,
			FootballMMTables.Properties._TableEntry__team,
			FootballMMTables.Properties._TableEntry__won
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Tactics = {
			FootballMMTables.Properties._Tactics__depth,
			FootballMMTables.Properties._Tactics__formation,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._Tactics__passingStyle
		};

		private static final ExecutorProperty /*@NonNull*/ [] _Team = {
			FootballMMTables.Properties._Team__name,
			OCLstdlibTables.Properties._OclElement__oclContainer,
			OCLstdlibTables.Properties._OclElement__oclContents,
			FootballMMTables.Properties._Team__player,
			FootballMMTables.Properties._Team__tactics
		};

		/**
		 *	Install the property descriptors in the fragment descriptors.
		 */
		static {
			Fragments._Formation__Formation.initProperties(_Formation);
			Fragments._GoalKeeper__GoalKeeper.initProperties(_GoalKeeper);
			Fragments._League__League.initProperties(_League);
			Fragments._Match__Match.initProperties(_Match);
			Fragments._OutfieldPlayer__OutfieldPlayer.initProperties(_OutfieldPlayer);
			Fragments._PassingStyle__PassingStyle.initProperties(_PassingStyle);
			Fragments._Player__Player.initProperties(_Player);
			Fragments._Position__Position.initProperties(_Position);
			Fragments._TableEntry__TableEntry.initProperties(_TableEntry);
			Fragments._Tactics__Tactics.initProperties(_Tactics);
			Fragments._Team__Team.initProperties(_Team);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::FragmentProperties and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 *	The lists of enumeration literals for each enumeration.
	 */
	public static class EnumerationLiterals {
		static {
			Init.initStart();
			FragmentProperties.init();
		}

		public static final EcoreExecutorEnumerationLiteral _Formation__F442 = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.FORMATION.getEEnumLiteral("F442"), Types._Formation, 0);
		public static final EcoreExecutorEnumerationLiteral _Formation__F433 = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.FORMATION.getEEnumLiteral("F433"), Types._Formation, 1);
		public static final EcoreExecutorEnumerationLiteral _Formation__F352 = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.FORMATION.getEEnumLiteral("F352"), Types._Formation, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _Formation = {
			_Formation__F442,
			_Formation__F433,
			_Formation__F352
		};

		public static final EcoreExecutorEnumerationLiteral _PassingStyle__Longballs = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.PASSING_STYLE.getEEnumLiteral("Longballs"), Types._PassingStyle, 0);
		public static final EcoreExecutorEnumerationLiteral _PassingStyle__One_touch = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.PASSING_STYLE.getEEnumLiteral("One_touch"), Types._PassingStyle, 1);
		public static final EcoreExecutorEnumerationLiteral _PassingStyle__Target_man = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.PASSING_STYLE.getEEnumLiteral("Target_man"), Types._PassingStyle, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _PassingStyle = {
			_PassingStyle__Longballs,
			_PassingStyle__One_touch,
			_PassingStyle__Target_man
		};

		public static final EcoreExecutorEnumerationLiteral _Position__Defender = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.POSITION.getEEnumLiteral("Defender"), Types._Position, 0);
		public static final EcoreExecutorEnumerationLiteral _Position__Midfielder = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.POSITION.getEEnumLiteral("Midfielder"), Types._Position, 1);
		public static final EcoreExecutorEnumerationLiteral _Position__Attacker = new EcoreExecutorEnumerationLiteral(FootballMMPackage.Literals.POSITION.getEEnumLiteral("Attacker"), Types._Position, 2);
		private static final EcoreExecutorEnumerationLiteral /*@NonNull*/ [] _Position = {
			_Position__Defender,
			_Position__Midfielder,
			_Position__Attacker
		};

		/**
		 *	Install the enumeration literals in the enumerations.
		 */
		static {
			Types._Formation.initLiterals(_Formation);
			Types._PassingStyle.initLiterals(_PassingStyle);
			Types._Position.initLiterals(_Position);

			Init.initEnd();
		}

		/**
		 * Force initialization of the fields of FootballMMTables::EnumerationLiterals and all preceding sub-packages.
		 */
		public static void init() {}
	}

	/**
	 * The multiple packages above avoid problems with the Java 65536 byte limit but introduce a difficulty in ensuring that
	 * static construction occurs in the disciplined order of the packages when construction may start in any of the packages.
	 * The problem is resolved by ensuring that the static construction of each package first initializes its immediate predecessor.
	 * On completion of predecessor initialization, the residual packages are initialized by starting an initialization in the last package.
	 * This class maintains a count so that the various predecessors can distinguish whether they are the starting point and so
	 * ensure that residual construction occurs just once after all predecessors.
	 */
	private static class Init {
		/**
		 * Counter of nested static constructions. On return to zero residual construction starts. -ve once residual construction started.
		 */
		private static int initCount = 0;

		/**
		 * Invoked at the start of a static construction to defer residual construction until primary constructions complete.
		 */
		private static void initStart() {
			if (initCount >= 0) {
				initCount++;
			}
		}

		/**
		 * Invoked at the end of a static construction to activate residual construction once primary constructions complete.
		 */
		private static void initEnd() {
			if (initCount > 0) {
				if (--initCount == 0) {
					initCount = -1;
					EnumerationLiterals.init();
				}
			}
		}
	}

	static {
		Init.initEnd();
	}

	/*
	 * Force initialization of outer fields. Inner fields are lazily initialized.
	 */
	public static void init() {
		new FootballMMTables();
	}

	private FootballMMTables() {
		super(FootballMMPackage.eNS_URI);
	}
}
