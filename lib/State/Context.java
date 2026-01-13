public class ContextState {
    private IState currentState;

    public Context() {
        // set initial state
        this.currentState = new ConcreteStateA(this);
    }

    public void setState(IState newState) {
        this.currentState = newState;
    }

    public void request() {
        currentState.handleRequest();
    }
}
