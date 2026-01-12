import java.util.ArrayList;
import java.util.List;

public class ConcreteSubject implements ISubject {
    private String subjectState;
    private List<IObserver> observers = new ArrayList<>();

    @Override
    public void attach(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notify() {
        for (IObserver observer : observers) {
            observer.update();
        }
    }

    @Override
    public String getState() {
        return subjectState;
    }

    @Override
    public void setState(String state) {
        this.subjectState = state;
        notify();
    }
}
