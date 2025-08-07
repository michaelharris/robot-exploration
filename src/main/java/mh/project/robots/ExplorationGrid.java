package mh.project.robots;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Represents the exploration grid where robots operate.
 * It maintains a 2D array to track explored positions and boundaries.
 */
public class ExplorationGrid {

	private static final Logger logger = LoggerFactory.getLogger(ExplorationGrid.class);

	private int[][] twoDArray;

	private int colSize;
	private int rowSize;

	static final int ACTIVE_EXPLORATION = 0;
	static final int EXPLORED = 1;
	static final int BOUNDARY_MARKED = 2;

	// 0 = active exploration
	// 1 = boundary
	// 2 = boundary marked by prev. robot
	public ExplorationGrid(int upperX, int upperY) {

		// Representing the number of addressable spaces for the robot
		this.colSize = upperX + 1;
		this.rowSize = upperY + 1;
		twoDArray = new int[rowSize][colSize];
	}

	public void print2D() {
		// Loop through all rows
		for (int i = twoDArray.length; i > 0; i--) {
			int[] row = twoDArray[i - 1];
			logger.trace(Arrays.toString(row));
		}
	}

	public String toString() {

		return String.format("Grid %d / % d", colSize, rowSize);// + Arrays.deepToString(this.twoDArray);

	}

	public int getValueAtGridPosition(int x, int y) {
		// This includes boundary.
		if (x < 0 || x >= colSize || y < 0 || y >= rowSize) {
			throw new IndexOutOfBoundsException("Coordinates out of bounds: (" + x + ", " + y + ")");
		}
		return twoDArray[y][x];

	}

	public boolean isOverBoundary(int x, int y) {

		// translate back into array postions
		if (x < 0 || x >= colSize || y < 0 || y >= rowSize) {
			return true;
		} else {
			return false;
		}
	}

	public boolean isEdgeMarked(int x, int y) {

		// translate back into array postions
		if (getValueAtGridPosition(x, y) == BOUNDARY_MARKED) {
			return true;
		} else {
			return false;
		}
	}

	public void markPostionExplored(int x, int y) {

		if (isOverBoundary(x, y)) {
			throw new IndexOutOfBoundsException("Cannot mark position at out of bounds: (" + x + ", " + y + ")");
		}

		if (getValueAtGridPosition(x, y) != BOUNDARY_MARKED) {
			twoDArray[y][x] = EXPLORED;
		} else {

			logger.debug("boundry already marked at: (" + x + ", " + y + ")");
		}
	}

	public void markBoundary(int x, int y) {

		twoDArray[y][x] = BOUNDARY_MARKED;

	}

	public ExplorationResult runExploration(int xPos, int yPos, Direction direction, String movementInstructions) {

		logger.debug("Starting exploration at: (" + xPos + ", " + yPos + ")");
		logger.debug("starting value at position: " + getValueAtGridPosition(xPos, yPos));

		if (isOverBoundary(xPos, yPos)) {

			throw new IllegalArgumentException(
					"Starting position is not an active exploration point." + "(" + xPos + ", " + yPos + ")");
		}

		for (char instruction : movementInstructions.toCharArray()) {
			int loopX = xPos;
			int loopY = yPos;

			logger.debug("Processing instruction: " + instruction + " at position: (" + xPos + ", " + yPos
					+ ") facing " + direction);

			switch (instruction) {
				case 'F':
					// Move forward in the current direction
					switch (direction) {
						case NORTH:
							loopY++;
							break;
						case SOUTH:
							loopY--;
							break;
						case EAST:
							loopX++;
							break;
						case WEST:
							loopX--;
							break;
					}
					logger.debug("Moving to position: (" + loopX + ", " + loopY + ")");
					break;
				case 'L':
					// Turn left
					direction = direction.turnLeft();
					break;
				case 'R':
					// Turn right
					direction = direction.turnRight();
					break;
				default:
					throw new IllegalArgumentException("Invalid instruction: " + instruction);
			}

			if (isOverBoundary(loopX, loopY) && isEdgeMarked(xPos, yPos)) {
				// If we are over a boundary, we cannot explore further in this direction.
				logger.debug("Cannot move to position: (" + loopX + ", " + loopY
						+ ") - out of bounds.. Ignoring instruction.");
				continue;

			} else if (isOverBoundary(loopX, loopY) && !isEdgeMarked(xPos, yPos)) {
				// If we are over a boundary, we cannot explore further in this direction.
				logger.debug("Cannot move to position: (" + loopX + ", " + loopY
						+ ") - out of bounds.. Marking boundary. LOST");
				markBoundary(xPos, yPos);

				logger.debug("LOST at  at: (" + xPos + ", " + yPos + ")");

				return new ExplorationResult(xPos, yPos, direction, true);

			} else {

				// Update position on move instruction
				xPos = loopX;
				yPos = loopY;
				logger.debug("Exploring position: (" + xPos + ", " + yPos + ")");
				markPostionExplored(xPos, yPos);
			}

			print2D();
		}

		return new ExplorationResult(xPos, yPos, direction);

	}

	public List<ExplorationResult> runExplorations(List<RobotInstruction> robotInstructions) {

		ArrayList<ExplorationResult> resultList = new java.util.ArrayList<>();

		for (RobotInstruction instruction : robotInstructions) {

			resultList.add(runExploration(instruction.getPosX(), instruction.getPosY(),
					instruction.getDirection(), instruction.getInstructions()));

		}

		return resultList;
	}

}
