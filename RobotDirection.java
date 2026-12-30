package DeliveryRobotProject;
public enum RobotDirection {

    NORTH, EAST, SOUTH, WEST;

    public RobotDirection turnLeft() {
        return values()[(ordinal() + 3) % 4];
    }

    public RobotDirection turnRight() {
        return values()[(ordinal() + 1) % 4];
    }
}
