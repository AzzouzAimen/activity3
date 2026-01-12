public class View implements IObserver {
    private Controller controller;

    public void setController(Controller controller) {
        this.controller = controller;
    }

    @Override
    public void update(String message) {
        System.out.println("[VIEW] Model updated. New data: " + message);
    }

    public void simulateUserAction() {
        System.out.println("[VIEW] User clicked button.");
        // View delegates action to Controller
        controller.handleUserInput("New Data from User");
    }
}
