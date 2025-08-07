package mh.project.robots;

import static org.junit.Assert.*;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.junit.Test;

public class InstructionParserTests {

	@Test
	public void test() throws IOException {
		Path path = Paths.get("src/test/resources/instructions.txt");

		PlanetExplorationInstructions instructions = InstructionParser.parseInstructions(path);
		assertNotNull(instructions);

		System.out.println("Parsed Instructions: " + instructions);

	}

	@Test
	public void testGridTooLarge() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_grid_too_large.txt");

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

	@Test
	public void testTooManyInstructions() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_too_many.txt");

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

	@Test
	public void testWrongInstructionsFile() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_wrong_file.txt");

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

	@Test
	public void testEarlyEOFInstructionsFile() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_early_eof.txt");
		// InstructionParser.parseInstructions(path);

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

	@Test
	public void testInvalidInstructionsFile() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_invalid.txt");
		// InstructionParser.parseInstructions(path);

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

	@Test
	public void testInvalidCoordInstructionsFile() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_invalidcoord.txt");


		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

		@Test
	public void testInvalidCoordInstructionsFile2() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_invalidcoord2.txt");

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

	@Test
	public void testInvalidCoordInstructionsGridFile() throws IOException {
		Path path = Paths.get("src/test/resources/instructions_coord_bigger_than_grid.txt");
		 //InstructionParser.parseInstructions(path);

		assertThrows(IllegalArgumentException.class, () -> {
			InstructionParser.parseInstructions(path);
		});

	}

}
