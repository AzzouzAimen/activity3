public class Controller {
    private Model model;
    private View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;

        // Wire them up
        this.view.setController(this);
        this.model.attach(view);
    }

    public void handleUserInput(String input) {
        // Business logic goes here
        System.out.println("[CONTROLLER] Processing input...");
        model.setData(input);
    }
}
