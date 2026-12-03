package json2result;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import resultMM.Match;
import resultMM.ResultMMFactory;
import resultMM.ResultMMPackage;
import resultMM.Score;
import resultMM.TeamStats;

/**
 * T2M: match_<id>_results.json (written by the generated Python) -> ResultMM model (.xmi).
 *
 * The model is built with the classes generated from resultMM.ecore (ResultMMFactory).
 *
 * Usage: Json2Result [inputDir] [outputDir]
 *   default inputDir  = ../Simulation2Python/output/results
 *   default outputDir = out
 * (paths relative to the ResultMM project, which is the working directory when run from Eclipse)
 */
public class Json2Result {

	private static final ResultMMFactory FACTORY = ResultMMFactory.eINSTANCE;

	public static void main(String[] args) throws IOException {
		Path inputDir = Path.of(args.length > 0 ? args[0] : "../Simulation2Python/output/results");
		Path outputDir = Path.of(args.length > 1 ? args[1] : "out");
		Files.createDirectories(outputDir);

		ResourceSet resourceSet = createResourceSet();

		try (DirectoryStream<Path> files = Files.newDirectoryStream(inputDir, "match_*_results.json")) {
			for (Path json : files) {
				Match match = toMatch(readJson(json));
				Path xmi = outputDir.resolve("match_" + match.getMatchId() + "_result.xmi");
				save(resourceSet, match, xmi);
				System.out.println(json.getFileName() + " -> " + xmi.normalize());
			}
		}
	}

	// ---------------------------------------------------------------- mapping rules

	/** JSON root object -> Match */
	static Match toMatch(JsonObject json) {
		Match match = FACTORY.createMatch();
		match.setMatchId(json.get("matchId").getAsInt());
		match.setNumOfRuns(json.get("numOfRuns").getAsInt());
		match.setHomeWinRate(json.get("homeWinRate").getAsDouble());
		match.setDrawRate(json.get("drawRate").getAsDouble());
		match.setAwayWinRate(json.get("awayWinRate").getAsDouble());
		match.setAvgGoals(json.get("avgGoals").getAsDouble());
		match.setAvgShots(json.get("avgShots").getAsDouble());
		match.setAvgPasses(json.get("avgPasses").getAsDouble());
		match.setHome(toTeamStats(json.getAsJsonObject("home")));
		match.setAway(toTeamStats(json.getAsJsonObject("away")));
		match.setPredictedScore(toScore(json.getAsJsonObject("predictedScore")));
		return match;
	}

	/** "home" / "away" object -> TeamStats */
	static TeamStats toTeamStats(JsonObject json) {
		TeamStats team = FACTORY.createTeamStats();
		team.setTeamName(json.get("name").getAsString());
		team.setAvgGoals(json.get("avgGoals").getAsDouble());
		team.setAvgShots(json.get("avgShots").getAsDouble());
		team.setAvgPasses(json.get("avgPasses").getAsDouble());
		team.setPossession(json.get("possession").getAsDouble());
		return team;
	}

	/** "predictedScore" object -> Score */
	static Score toScore(JsonObject json) {
		Score score = FACTORY.createScore();
		score.setHomeGoals(json.get("homeGoals").getAsInt());
		score.setAwayGoals(json.get("awayGoals").getAsInt());
		score.setFrequency(json.get("frequency").getAsDouble());
		return score;
	}

	// ---------------------------------------------------------------- EMF / IO helpers

	private static JsonObject readJson(Path file) throws IOException {
		try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
			return JsonParser.parseReader(reader).getAsJsonObject();
		}
	}

	/** Standalone EMF setup: register the generated package and the XMI serializer. */
	private static ResourceSet createResourceSet() {
		ResourceSet resourceSet = new ResourceSetImpl();
		resourceSet.getPackageRegistry().put(ResultMMPackage.eNS_URI, ResultMMPackage.eINSTANCE);
		resourceSet.getResourceFactoryRegistry().getExtensionToFactoryMap()
				.put("xmi", new XMIResourceFactoryImpl());
		// Point the generated package at resultMM.ecore, so the saved XMI gets
		// xsi:schemaLocation="... ../model/resultMM.ecore" and opens in Eclipse like the QVTo output
		Path ecore = Path.of("model/resultMM.ecore").toAbsolutePath().normalize();
		if (Files.exists(ecore)) {
			ResultMMPackage.eINSTANCE.eResource().setURI(URI.createFileURI(ecore.toString()));
		}
		return resourceSet;
	}

	private static void save(ResourceSet resourceSet, Match match, Path file) throws IOException {
		URI uri = URI.createFileURI(file.toAbsolutePath().normalize().toString());
		Resource existing = resourceSet.getResource(uri, false);
		if (existing != null) {
			existing.unload();
			resourceSet.getResources().remove(existing);
		}
		Resource resource = resourceSet.createResource(uri);
		resource.getContents().add(match);
		resource.save(Map.of(XMLResource.OPTION_ENCODING, "UTF-8",
				XMLResource.OPTION_SCHEMA_LOCATION, Boolean.TRUE));
	}
}
