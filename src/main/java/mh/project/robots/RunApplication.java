package mh.project.robots;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

/**
 * Main application class to run the robot exploration program.
 * It parses the instructions from a file and executes the exploration.
 */
public class RunApplication {

	private static final Logger logger = LoggerFactory.getLogger(RunApplication.class);

	public static void main(String[] args) {
		if (args.length < 1) {
			logger.info("Usage: java mh.project.robots.Main <instructions-file>");
			System.err.println("Usage: java mh.project.robots.Main <instructions-file>");
			System.exit(1);
		}

		Path filePath = Paths.get(args[0]);
		try {
			PlanetExplorationInstructions instructions = InstructionParser.parseInstructions(filePath);
			logger.info(instructions.toString());

			ExplorationGrid explorationGrid = new ExplorationGrid(instructions.getWorldSizeX(),
					instructions.getWorldSizeY());
			logger.debug("Exploration Grid created with size: " + instructions.getWorldSizeX() + "x"
					+ instructions.getWorldSizeY());

			

			List<ExplorationResult> result = explorationGrid.runExplorations(instructions.getRobotInstructions());
			logger.info("Exploration completed. Results: ("+ result.size() + " robots explored)");

			// Print the results
			for (ExplorationResult res : result) {
				System.out.println(res);

			}

			logger.debug("Exploration completed.");


		} catch (Exception e) {
			System.err.println("Error parsing instructions: " + e.getMessage());
			System.exit(2);
		}
	}

}
