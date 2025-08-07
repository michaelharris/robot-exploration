package mh.project.robots; 

public enum Direction {
    NORTH,
    SOUTH,
    EAST,
    WEST;

    public Direction turnLeft() {
        switch(this) {
            case NORTH: return Direction.WEST;
            case SOUTH: return Direction.EAST;
            case EAST: return Direction.NORTH;
            case WEST: return Direction.SOUTH;
            default: throw new IllegalStateException("Movement Error");
        }
    }
    
    public Direction turnRight() {
        switch(this) {
            case NORTH: return Direction.EAST;
            case SOUTH: return Direction.WEST;
            case EAST: return Direction.SOUTH;
            case WEST: return Direction.NORTH;
            default: throw new IllegalStateException("Movement Error");
        }
    }

    public char toChar() {
        switch(this) {
            case NORTH: return 'N';
            case SOUTH: return 'S';
            case EAST: return 'E';
            case WEST: return 'W';
            default: throw new IllegalStateException("Unknown direction");
        }
    }
}