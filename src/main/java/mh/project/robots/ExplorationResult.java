package mh.project.robots;

/**
 * Represents the result of an exploration, including the robot's final position,
 * direction, and whether it is lost.
 */
public class ExplorationResult {

	private final int x;
	private final int y;

	private final Direction direction;
	private final boolean isLost;

	public ExplorationResult(int x, int y, Direction direction) {
		this.x = x;
		this.y = y;
		this.direction = direction;
		this.isLost = false;
	}

	public ExplorationResult(int x, int y, Direction direction, boolean isLost) {
		this.x = x;
		this.y = y;
		this.direction = direction;
		this.isLost = isLost;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public Direction getDirection() {
		return direction;
	}

	public boolean isLost() {
		return isLost;
	}

	@Override
	public String toString() {

		if (isLost) {
			return String.format("%d %d %s LOST", x, y, direction.toChar()); 
		}
		else {
			return String.format("%d %d %s", x, y, direction.toChar(), isLost);
		}
	}

}
