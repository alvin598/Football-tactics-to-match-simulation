package se.lnu.football.json2football;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;


import se.lnu.football.footballMM.FootballMMFactory;
import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.Formation;
import se.lnu.football.footballMM.GoalKeeper;
import se.lnu.football.footballMM.League;
import se.lnu.football.footballMM.OutfieldPlayer;
import se.lnu.football.footballMM.PassingStyle;
import se.lnu.football.footballMM.Player;
import se.lnu.football.footballMM.Position;
import se.lnu.football.footballMM.Tactics;
import se.lnu.football.footballMM.Team;
import se.lnu.football.footballMM.TableEntry;
import se.lnu.football.footballMM.Match;

/**
 * T2M: input_data.json -> FootballMM model (league.xmi).
 *
 * Converts the league with its teams, their players (goalkeeper / outfield players)
 * and their tactics, using the classes generated from footballMM.ecore.
 * Matches and table entries are not part of the input; they are created later in the chain.
 */
public class Json2Football {

	public static final FootballMMFactory FACTORY = FootballMMFactory.eINSTANCE;

	public static void main(String[] args) throws IOException {
		Path input = Path.of(args.length > 0 ? args[0] : "in/input_data.json");
		Path output = Path.of(args.length > 1 ? args[1] : "out/league.xmi");
		if (output.getParent() != null) {
			Files.createDirectories(output.getParent());
		}

		JsonObject root = readJson(input);
		JsonObject leagueJson = root.has("league") ? root.getAsJsonObject("league") : root;
		League league = toLeague(leagueJson);
		addTableElements(league);
		createMatchOrder(league);

		save(createResourceSet(), league, output);
		System.out.println(input.getFileName() + " -> " + output.normalize()
				+ " (" + league.getTeam().size() + " teams)");
	}

	static League toLeague(JsonObject json) {
		League league = FACTORY.createLeague();
		league.setName(json.get("name").getAsString());
		league.setNumOfLegs(json.get("number_of_legs").getAsInt());
		league.setNumOfRuns(json.get("number_of_runs").getAsInt());
		for (JsonElement team : json.getAsJsonArray("teams")) {
			league.getTeam().add(toTeam(team.getAsJsonObject()));
		}
		return league;
	}

	static Team toTeam(JsonObject json) {
		Team team = FACTORY.createTeam();
		team.setName(json.get("name").getAsString());
		for (JsonElement player : json.getAsJsonArray("players")) {
			team.getPlayer().add(toPlayer(player.getAsJsonObject()));
		}
		team.setTactics(toTactics(json.getAsJsonObject("tactics")));
		checkTeam(team);
		return team;
	}

	/** A player with "goalkeeping" is a GoalKeeper, every other player is an OutfieldPlayer. */
	static Player toPlayer(JsonObject json) {
		Player player;
		if (json.has("goalkeeping")) {
			GoalKeeper keeper = FACTORY.createGoalKeeper();
			keeper.setGoalkeeping(json.get("goalkeeping").getAsInt());
			player = keeper;
		} else {
			OutfieldPlayer outfield = FACTORY.createOutfieldPlayer();
			outfield.setPosition(toPosition(json.get("position").getAsString()));
			outfield.setDefending(json.get("defending").getAsInt());
			outfield.setShooting(json.get("shooting").getAsInt());
			player = outfield;
		}
		player.setId(json.get("id").getAsInt());
		player.setPassing(json.get("passing").getAsInt());
		return player;
	}

	static Tactics toTactics(JsonObject json) {
		Tactics tactics = FACTORY.createTactics();
		tactics.setFormation(toFormation(json.get("formation").getAsString()));
		tactics.setDepth(json.get("depth").getAsInt());
		tactics.setPassingStyle(toPassingStyle(json.get("passing_style").getAsString()));
		return tactics;
	}

	// --- enum mapping: accept the literal ("One_Touch") or the name ("One_touch") ---

	static Position toPosition(String value) {
		Position position = Position.get(value);
		if (position == null) position = Position.getByName(value);
		return require(position, "position", value);
	}

	static Formation toFormation(String value) {
		Formation formation = Formation.get(value);
		if (formation == null) formation = Formation.getByName(value);
		return require(formation, "formation", value);
	}

	static PassingStyle toPassingStyle(String value) {
		PassingStyle style = PassingStyle.get(value);
		if (style == null) style = PassingStyle.getByName(value);
		return require(style, "passing_style", value);
	}

	private static <T> T require(T value, String field, String json) {
		if (value == null) {
			throw new IllegalArgumentException("Unknown " + field + " '" + json + "'");
		}
		return value;
	}

	/** Same rules as the metamodel (11 players, exactly one goalkeeper), checked early with a clear message. */
	private static void checkTeam(Team team) {
		long keepers = team.getPlayer().stream().filter(GoalKeeper.class::isInstance).count();
		if (team.getPlayer().size() != 11 || keepers != 1) {
			throw new IllegalArgumentException("Team '" + team.getName() + "' must have 11 players and 1 goalkeeper, has "
					+ team.getPlayer().size() + " players and " + keepers + " goalkeeper(s)");
		}
	}

	private static JsonObject readJson(Path file) throws IOException {
		try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
			return JsonParser.parseReader(reader).getAsJsonObject();
		}
	}

	/** Standalone EMF setup: register the generated package and the XMI serializer. */
	private static ResourceSet createResourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getPackageRegistry().put(FootballMMPackage.eNS_URI, FootballMMPackage.eINSTANCE);
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap()
				.put("xmi", new XMIResourceFactoryImpl());
		// Point the generated package at footballMM.ecore, so the saved XMI gets
		// xsi:schemaLocation="... ../model/footballMM.ecore" and opens in Eclipse
		Path ecore = Path.of("model/footballMM.ecore").toAbsolutePath().normalize();
		if (Files.exists(ecore)) {
			FootballMMPackage.eINSTANCE.eResource().setURI(URI.createFileURI(ecore.toString()));
		}
		return resourceSet;
	}

	private static void save(ResourceSet resourceSet, League league, Path file) throws IOException {
		URI uri = URI.createFileURI(file.toAbsolutePath().normalize().toString());
		Resource existing = resourceSet.getResource(uri, false);
		if (existing != null) {
			existing.unload();
			resourceSet.getResources().remove(existing);
		}
		Resource resource = resourceSet.createResource(uri);
		resource.getContents().add(league);
		resource.save(Map.of(XMLResource.OPTION_ENCODING, "UTF-8",
				XMLResource.OPTION_SCHEMA_LOCATION, Boolean.TRUE));
	}
	
	private static void addTableElements(League league) {
		for (Team team: league.getTeam()) {
			TableEntry entry = FACTORY.createTableEntry();
			entry.setTeam(team);
			league.getTable().add(entry);
		}
	}
	
	/**
	 * Create the matches using a round robin approach with a rotating list
	 * @param league
	 */
	private static void createMatchOrder(League league) {
		List<Team> teams = new ArrayList<Team>(league.getTeam());
		int numOfTeams = teams.size();
		int rounds = numOfTeams - 1;
		int legs = league.getNumOfLegs();
		int matchId = 1;
		
		for (int leg = 0; leg < legs ; leg++) {
			List<Team> rotationLst = new ArrayList<Team>(teams);
			for (int round = 0; round < rounds; round++) {
				for (int i = 0; i < numOfTeams / 2; i++) {
					Team a = rotationLst.get(i);
					Team b = rotationLst.get(numOfTeams - 1 - i);
					boolean swap = (leg % 2 == 1);
					Match match = FACTORY.createMatch();
					match.setMatchId(matchId);
					match.setRound(leg * rounds + round + 1);
					match.setHomeTeam(swap ? b : a);
					match.setAwayTeam(swap ? a : b);
					match.setIsPlayed(false);
					league.getMatch().add(match);
					matchId++;
				}
				rotationLst.add(1, rotationLst.remove(numOfTeams - 1));
			}
		}
	}
}
