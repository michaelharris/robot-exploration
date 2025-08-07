package mh.project.robots;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class InstructionParser {

    private static final Logger logger = LoggerFactory.getLogger(InstructionParser.class);

    private static final Pattern COORDINATE_PATTERN = Pattern.compile("^(\\d+) (\\d+)$");
    private static final Pattern POSITION_PATTERN = Pattern.compile("^(\\d+) (\\d+) ([NESW])$");
    private static final Pattern INSTRUCTION_PATTERN = Pattern.compile("^[LRF]{1,99}$");

    public static PlanetExplorationInstructions parseInstructions(Path filePath) throws IOException {
        List<String> lines = Files.readAllLines(filePath);
        List<RobotInstruction> robots = new ArrayList<>();

        if (lines.isEmpty()) {
            throw new IllegalArgumentException("Instruction file is empty");
        }

        // First line should contain the grid size
        lines.get(0).trim();
        Matcher gridMatcher = COORDINATE_PATTERN.matcher(lines.get(0));
        if (!gridMatcher.matches()) {
            throw new IllegalArgumentException("Invalid grid coordinates: " + lines.get(0));
        }
        int gridX = Integer.parseInt(gridMatcher.group(1));
        int gridY = Integer.parseInt(gridMatcher.group(2));

        if (gridX < 0 || gridY < 0) {
            throw new IllegalArgumentException("Grid coordinates must be non-negative: " + lines.get(0));
        }
        if (gridX > 50 || gridY > 50) {
            throw new IllegalArgumentException("Grid coordinates must not be gt 50: " + lines.get(0));
        }

        logger.debug("Start Grid coordinates: " + gridX + ", " + gridY);

        int i = 1;
        while (i < lines.size()) {
            // Skip empty lines
            while (i < lines.size() && lines.get(i).trim().isEmpty())
                i++;
            if (i >= lines.size())
                break;

            // Parse robot position
            logger.debug("Parsing robot position at line " + (i) + ": " + lines.get(i));
            Matcher posMatcher = POSITION_PATTERN.matcher(lines.get(i).trim());
            if (!posMatcher.matches())
                throw new IllegalArgumentException("Invalid robot position: " + lines.get(i));
            int posX = Integer.parseInt(posMatcher.group(1));
            int posY = Integer.parseInt(posMatcher.group(2));
            char orientation = posMatcher.group(3).charAt(0);
            Direction direction = getDirectionFromChar(orientation);

            if(posX > gridX || posY > gridY) {
                throw new IllegalArgumentException("Robot start position out of bounds: (" + posX + ", " + posY + ")");
            }

            i++; // DOne with starting position

            // Parse instructions
            if (i >= lines.size())
                throw new IllegalArgumentException("Missing instructions");
            String instructions = lines.get(i).trim();

            if (!INSTRUCTION_PATTERN.matcher(instructions).matches())
                throw new IllegalArgumentException("Invalid instructions: " + instructions);
            i++;

            robots.add(new RobotInstruction(posX, posY, direction, instructions));
        }

        return new PlanetExplorationInstructions(gridX, gridY, robots);
    }

    private static Direction getDirectionFromChar(char orientation) {
        switch (orientation) {
            case 'N':
                return Direction.NORTH;
            case 'E':
                return Direction.EAST;
            case 'S':
                return Direction.SOUTH;
            case 'W':
                return Direction.WEST;
            default:
                throw new IllegalArgumentException("Invalid orientation character: " + orientation);
        }
    }

}