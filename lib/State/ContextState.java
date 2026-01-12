public class ContextState {
    private IState currentState;

    public ContextState() {
        // TODO: Set initial state
        this.currentState = new ConcreteStateA(this);
    }

    public void setState(IState newState) {
        this.currentState = newState;
    }

    public void request() {
        currentState.handleRequest();
    }
}
