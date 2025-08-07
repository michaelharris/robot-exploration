package mh.project.robots;

/**
 * Represents a robot's instruction set including its position, direction, and movement instructions.
 */
public class RobotInstruction {
	private final int posX, posY;
	private final Direction direction;

	private final String instructions;

	public RobotInstruction(int posX, int posY, Direction direction, String instructions) {
		this.posX = posX;
		this.posY = posY;
		this.direction = direction;
		this.instructions = instructions;
	}

	public int getPosX() {
		return posX;
	}

	public int getPosY() {
		return posY;
	}

	public Direction getDirection() {
		return direction;
	}

	public String getInstructions() {
		return instructions;
	}

	@Override
	public String toString() {
		return String.format("Position: (%d,%d,%s), Instructions: %s",
				posX, posY, direction, instructions);
	}
}
