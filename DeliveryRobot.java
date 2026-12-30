package DeliveryRobotProject;
public class DeliveryRobot {

    private int x;
    private int y;
    private RobotDirection direction;

    public DeliveryRobot() {
        this.x = 0;
        this.y = 0;
        this.direction = RobotDirection.NORTH;
    }

    public void moveForward() {

        switch (direction) {

            case NORTH:
                if (y < 9) {
                    y++;
                }
                break;

            case SOUTH:
                if (y > 0) {
                    y--;
                }
                break;

            case EAST:
                if (x < 9) {
                    x++;
                }
                break;

            case WEST:
                if (x > 0) {
                    x--;
                }
                break;
        }
    }

    public void turnLeft() {
        direction = direction.turnLeft();
    }

    public void turnRight() {
        direction = direction.turnRight();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public RobotDirection getDirection() {
        return direction;
    }
}
