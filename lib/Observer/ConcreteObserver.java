public class ConcreteObserver implements IObserver {
    private String observerState;
    private ISubject subject;

    public ConcreteObserver(ISubject subject) {
        this.subject = subject;
    }

    @Override
    public void update() {
        // TODO: Get state from subject and perform observer-specific logic
        observerState = subject.getState();
    }

    public String getObserverState() {
        return observerState;
    }

    public void setSubject(ISubject subject) {
        this.subject = subject;
    }
}
