package mh.project.robots;

import static org.junit.Assert.*;

import org.junit.Test;

public class ExplorationGridTests {

	static final String EXAMPLE_INSTRUCTION_1 = "RFRFRFRF";
	static final String EXAMPLE_INSTRUCTION_2 = "FRRFLLFFRRFLL";
	static final String EXAMPLE_INSTRUCTION_3 = "LLFFFLFLFL";

	@Test
	public void gridShapeTest() {
		ExplorationGrid explorationGrid = new ExplorationGrid(4, 4);

		System.out.println(explorationGrid.toString());

		explorationGrid.print2D();

		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(-1, -1);
		});

		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(5, 5);
		});

		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(4, 5);
		});

		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(5, 4);
		});

		assertEquals(ExplorationGrid.ACTIVE_EXPLORATION, explorationGrid.getValueAtGridPosition(0, 0));

		assertEquals(ExplorationGrid.ACTIVE_EXPLORATION, explorationGrid.getValueAtGridPosition(3, 3));
		assertEquals(ExplorationGrid.ACTIVE_EXPLORATION, explorationGrid.getValueAtGridPosition(4, 4));

	}

	@Test
	public void gridShapeTest2() {
		ExplorationGrid explorationGrid = new ExplorationGrid(1, 4);

		System.out.println(explorationGrid.toString());

		explorationGrid.print2D();

		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(-1, -1);
		});
		assertEquals(ExplorationGrid.ACTIVE_EXPLORATION, explorationGrid.getValueAtGridPosition(0, 4));
		assertEquals(ExplorationGrid.ACTIVE_EXPLORATION, explorationGrid.getValueAtGridPosition(0, 3));
		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(1, 5);
		});
		assertThrows(IndexOutOfBoundsException.class, () -> {
			explorationGrid.getValueAtGridPosition(0, 5);
		});
		assertEquals(ExplorationGrid.ACTIVE_EXPLORATION, explorationGrid.getValueAtGridPosition(1, 4));

	}

	@Test
	public void explorationTest() {
		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		explorationGrid.print2D();

		String movementInstructions = "FF";

		ExplorationResult result = explorationGrid.runExploration(1, 1, Direction.WEST, movementInstructions);

		assertEquals(true, result.isLost());
		assertEquals(0, result.getX());
		assertEquals(1, result.getY());

		explorationGrid.print2D();
		assertEquals(ExplorationGrid.BOUNDARY_MARKED,
				explorationGrid.getValueAtGridPosition(0, 1));

		// Second run - this will not be lost as it follows the same path
		result = explorationGrid.runExploration(1, 1, Direction.EAST, movementInstructions);

		assertEquals(false, result.isLost());
		assertEquals(ExplorationGrid.BOUNDARY_MARKED,
				explorationGrid.getValueAtGridPosition(0, 1));

	}

	@Test
	public void explorationTest2() {
		// Example three but running in isolation so the result is different.
		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		explorationGrid.print2D();
		ExplorationResult result = explorationGrid.runExploration(0, 0,
				Direction.EAST, "FLFFRFLFRFFFF");

		// True because this test is independent of the previous.
		assertEquals(true, result.isLost());
		// The robot also falls off sooner in this one.
		assertEquals(5, result.getX());
		assertEquals(3, result.getY());
		assertEquals(Direction.EAST, result.getDirection());

		System.out.println(result.toString());
		assertEquals("5 3 E LOST",
				result.toString());
	}

	@Test
	public void explorationTest3() {
		// Example three but running in isolation so the result is different.
		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		explorationGrid.print2D();
		ExplorationResult result = explorationGrid.runExploration(0, 3,
				Direction.WEST, EXAMPLE_INSTRUCTION_3);

		// True because this test is independent of the previous.
		assertEquals(true, result.isLost());
		// The robot also falls off sooner in this one.
		assertEquals(3, result.getX());
		assertEquals(3, result.getY());
		assertEquals(Direction.NORTH, result.getDirection());

		System.out.println(result.toString());
		assertEquals("3 3 N LOST",
				result.toString());
	}

	@Test
	public void providedExplorationTest1() {
		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		// ExplorationPath explorationPath = new ExplorationPath(instruction1)

		ExplorationResult result = explorationGrid.runExploration(1, 1,
				Direction.EAST, EXAMPLE_INSTRUCTION_1);

		explorationGrid.print2D();

		assertEquals(false, result.isLost());
		assertEquals(1, result.getX());
		assertEquals(1, result.getY());
		assertEquals(Direction.EAST, result.getDirection());
	}

	@Test
	public void providedExplorationTest2() {
		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		ExplorationResult result = explorationGrid.runExploration(3, 2,
				Direction.NORTH, EXAMPLE_INSTRUCTION_2);

		explorationGrid.print2D();

		assertEquals(true, result.isLost());
		assertEquals(3, result.getX());
		assertEquals(3, result.getY());
		assertEquals(Direction.NORTH, result.getDirection());

		System.out.println(result.toString());
		assertEquals("3 3 N LOST",
				result.toString());
	}

	@Test
	public void providedExplorationTest3() {
		// Example three but running in isolation so the result is different.
		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		explorationGrid.print2D();
		ExplorationResult result = explorationGrid.runExploration(0, 3,
				Direction.WEST, EXAMPLE_INSTRUCTION_3);

		// True because this test is independent of the previous.
		assertEquals(true, result.isLost());
		// The robot also falls off sooner in this one.
		assertEquals(3, result.getX());
		assertEquals(3, result.getY());
		assertEquals(Direction.NORTH, result.getDirection());

		System.out.println(result.toString());
		assertEquals("3 3 N LOST",
				result.toString());
	}

	/* As provided in the specification. */
	@Test
	public void providedExplorationPointAllThreeInstructionsTest() {

		ExplorationGrid explorationGrid = new ExplorationGrid(5, 3);

		ExplorationResult result1 = explorationGrid.runExploration(1, 1,
				Direction.EAST, EXAMPLE_INSTRUCTION_1);

		assertEquals(false, result1.isLost());
		assertEquals(1, result1.getX());
		assertEquals(1, result1.getY());
		assertEquals(Direction.EAST, result1.getDirection());

		ExplorationResult result2 = explorationGrid.runExploration(3, 2,
				Direction.NORTH, EXAMPLE_INSTRUCTION_2);

		assertEquals(true, result2.isLost());
		assertEquals(3, result2.getX());
		assertEquals(3, result2.getY());
		assertEquals(Direction.NORTH, result2.getDirection());

		ExplorationResult result3 = explorationGrid.runExploration(0, 3,
				Direction.WEST, EXAMPLE_INSTRUCTION_3);

		assertEquals(false, result3.isLost());
		assertEquals(2, result3.getX());
		assertEquals(3, result3.getY());
		assertEquals(Direction.SOUTH, result3.getDirection());

	}

}
