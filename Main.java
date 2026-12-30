package DeliveryRobotProject;
public class Main {

    public static void main(String[] args) {
        try {
            DeliveryManager manager = new DeliveryManager();
            String[] commands = {"FORWARD", "FORWARD", "RIGHT", "FORWARD", "LEFT"};
            for (String command : commands) manager.executeCommand(command);
        } catch (InvalidCommandException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
