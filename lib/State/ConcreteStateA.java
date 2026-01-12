public class ConcreteStateA implements IState {
    private ContextState context;

    public ConcreteStateA(ContextState context) {
        this.context = context;
    }

    @Override
    public void handleRequest() {
        System.out.println("Handling request in State A.");
        // Transition to next state
        context.setState(new ConcreteStateB(context));
    }
}
