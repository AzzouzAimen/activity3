public class ConcreteStateB implements IState {
    private Context context;

    public ConcreteStateB(Context context) {
        this.context = context;
    }

    @Override
    public void handleRequest() {
        System.out.println("Handling request in State B.");
        // Transition back to A or end
        context.setState(new ConcreteStateA(context));
    }
}
