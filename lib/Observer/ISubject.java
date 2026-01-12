public interface ISubject {
    void attach(IObserver observer);
    
    void detach(IObserver observer);
    
    void notify();
    
    // TODO: Change return type and arguments based on the problem (e.g., String getState())
    String getState();
    
    // TODO: Change arguments based on the problem (e.g., void setState(String state))
    void setState(String state);
}
