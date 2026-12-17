package runner;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import org.eclipse.m2m.qvt.oml.BasicModelExtent;
import org.eclipse.m2m.qvt.oml.ExecutionContextImpl;
import org.eclipse.m2m.qvt.oml.ExecutionDiagnostic;
import org.eclipse.m2m.qvt.oml.ModelExtent;
import org.eclipse.m2m.qvt.oml.TransformationExecutor;

import resultMM.ResultMMPackage;
import se.lnu.football.footballMM.FootballMMPackage;
import se.lnu.football.footballMM.League;
import simulationMM.SimulationMMPackage;

/** Runs the whole chain. Program argument (optional): the folder holding the projects. */
public class RunPipeline {

	/** Change with -Dpython=... if needed. */
	private static final String PYTHON = System.getProperty("python",
			System.getProperty("os.name").startsWith("Windows") ? "python" : "python3");

	private static Path root;

	public static void main(String[] args) throws Exception {
		root = Path.of(args.length > 0 ? args[0] : "..").toAbsolutePath().normalize();
		registerMetamodels();

		Path league = root.resolve("FootballMM/out/league.xmi");
		Path simulation = root.resolve("SimulationMM/out/simulation.xmi");
		Path results = root.resolve("Simulation2Python/out/results/match_results.json");
		Path match = root.resolve("ResultMM/out/match.xmi");

		java("FootballMM", "se.lnu.football.json2football.Json2Football");

		int unplayed = countUnplayed(league);
		while (unplayed > 0) {
			System.out.println("Matches left: " + unplayed);
			football2Simulation(league, simulation);
			Path script = root.resolve("Simulation2Python/out/match.py");
			Files.deleteIfExists(script); // never run an old script
			simulation2python.GenerateGenerator.main(acceleoArgs(simulation, "Simulation2Python"));
			if (!Files.exists(script)) {
				throw new IllegalStateException("Acceleo did not write " + script);
			}
			Files.deleteIfExists(results); // never reuse an old result
			run(root.resolve("Simulation2Python/out"), PYTHON, "match.py");
			java("ResultMM", "json2result.Json2Result");
			result2Football(match, league);

			int left = countUnplayed(league);
			if (left >= unplayed) {
				throw new IllegalStateException("No match was marked as played, stopping");
			}
			unplayed = left;
		}

		football2html.GenerateGenerator.main(acceleoArgs(league, "Football2Html"));
		System.out.println("Done: " + root.resolve("Football2Html/out/index.html"));
	}

	// ---------- QVTo ----------

	private static void football2Simulation(Path league, Path simulation) throws IOException {
		ModelExtent in = new BasicModelExtent(load(league).getContents());
		ModelExtent out = new BasicModelExtent();
		qvto("Football2Simulation", in, out);
		save(out.getContents(), simulation);
	}

	private static void result2Football(Path match, Path league) throws IOException {
		ModelExtent in = new BasicModelExtent(load(match).getContents());
		ModelExtent inout = new BasicModelExtent(load(league).getContents());
		qvto("Result2Football", in, inout);
		save(inout.getContents(), league);
	}

	private static void qvto(String name, ModelExtent... extents) {
		Path script = root.resolve(name + "/transforms/" + name + ".qvto");
		TransformationExecutor executor = new TransformationExecutor(URI.createFileURI(script.toString()));
		ExecutionDiagnostic result = executor.execute(new ExecutionContextImpl(), extents);
		if (result.getSeverity() != ExecutionDiagnostic.OK) {
			result.printStackTrace(new java.io.PrintWriter(System.err, true));
			throw new IllegalStateException(name + " failed: " + result);
		}
	}

	// ---------- Acceleo ----------

	/** Arguments for the generated launchers: the model URI and the target folder. */
	private static String[] acceleoArgs(Path model, String project) {
		return new String[] { URI.createFileURI(model.toString()).toString(),
				root.resolve(project + "/out").toString() };
	}

	// ---------- Models ----------

	private static void registerMetamodels() {
		register(FootballMMPackage.eINSTANCE, "FootballMM/model/footballMM.ecore");
		register(SimulationMMPackage.eINSTANCE, "SimulationMM/model/simulationMM.ecore");
		register(ResultMMPackage.eINSTANCE, "ResultMM/model/resultMM.ecore");
		Resource.Factory.Registry.INSTANCE.getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
	}

	private static void register(EPackage ePackage, String ecore) {
		EPackage.Registry.INSTANCE.put(ePackage.getNsURI(), ePackage);
		// lets saved XMI files point to the .ecore, so they still open in Eclipse
		ePackage.eResource().setURI(URI.createFileURI(root.resolve(ecore).toString()));
	}

	private static Resource load(Path file) {
		return new ResourceSetImpl().getResource(URI.createFileURI(file.toString()), true);
	}

	private static void save(List<EObject> contents, Path file) throws IOException {
		Files.createDirectories(file.getParent());
		Resource resource = new ResourceSetImpl().createResource(URI.createFileURI(file.toString()));
		resource.getContents().addAll(new ArrayList<>(contents));
		resource.save(Map.of(XMLResource.OPTION_ENCODING, "UTF-8",
				XMLResource.OPTION_SCHEMA_LOCATION, Boolean.TRUE));
	}

	private static int countUnplayed(Path leagueFile) {
		League league = (League) load(leagueFile).getContents().get(0);
		return (int) league.getMatch().stream().filter(m -> !m.isIsPlayed()).count();
	}

	// ---------- Processes ----------

	/** Runs another main class with our classpath, inside its project folder (they use relative paths). */
	private static void java(String project, String mainClass) throws Exception {
		run(root.resolve(project), Path.of(System.getProperty("java.home"), "bin", "java").toString(),
				"-cp", System.getProperty("java.class.path"), mainClass);
	}

	private static void run(Path folder, String... command) throws Exception {
		int exit = new ProcessBuilder(command).directory(folder.toFile()).inheritIO().start().waitFor();
		if (exit != 0) {
			throw new IllegalStateException(String.join(" ", command[0], command[command.length - 1])
					+ " failed with exit code " + exit);
		}
	}
}
