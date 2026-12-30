package DeliveryRobotProject;
import java.util.ArrayList;

public class DeliveryManager {

    private DeliveryRobot robot;
    private ArrayList<String> commandHistory;

    public DeliveryManager() {
        robot = new DeliveryRobot();
        commandHistory = new ArrayList<>();
    }

    public void executeCommand(String command)
            throws InvalidCommandException {

        switch (command.toUpperCase()) {

            case "FORWARD":
                robot.moveForward();
                break;

            case "LEFT":
                robot.turnLeft();
                break;

            case "RIGHT":
                robot.turnRight();
                break;

            default:
                throw new InvalidCommandException(
                    "Invalid command: " + command);
        }

        commandHistory.add(command.toUpperCase());

        printRobotPosition(command);
    }

    private void printRobotPosition(String command) {

        System.out.println(
            "Command: " + command +
            " | Position: (" + robot.getX() +
            ", " + robot.getY() +
            ") | Direction: " + robot.getDirection()
        );
    }

    public ArrayList<String> getCommandHistory() {
        return new ArrayList<>(commandHistory);
    }
}
