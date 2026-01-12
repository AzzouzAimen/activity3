public class Context {
    private IStrategy strategy;

    // Constructor
    public Context(IStrategy strategy) {
        this.strategy = strategy;
    }

    // Setter to change strategy at runtime
    public void setStrategy(IStrategy strategy) {
        this.strategy = strategy;
    }

    public void execute() {
        // Delegate the work to the strategy
        strategy.executeAlgorithm();
    }
}
