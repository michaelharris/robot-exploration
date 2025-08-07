
package mh.project.robots;

import java.util.List;

/**
 * Represents the instructions for exploring a planet with robots.
 * Contains the world size and a list of robot instructions.
 */
public class PlanetExplorationInstructions {

    private int worldSizeX;
    private int worldSizeY;
    private List<RobotInstruction> robotInstructions;

    public PlanetExplorationInstructions(int worldSizeX, int worldSizeY, List<RobotInstruction> robotInstructions) {
        this.robotInstructions = robotInstructions;
        this.worldSizeX = worldSizeX;
        this.worldSizeY = worldSizeY;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("World Size: %d x %d\n", worldSizeX, worldSizeY));
        sb.append("Robot Instructions:\n");
        for (RobotInstruction instruction : robotInstructions) {
            sb.append(instruction.toString()).append("\n");
        }
        return sb.toString();
    }

    public List<RobotInstruction> getRobotInstructions() {
        return robotInstructions;
    }
    public int getWorldSizeX() {
        return worldSizeX;
    }

    public int getWorldSizeY() {
        return worldSizeY;
    }

}