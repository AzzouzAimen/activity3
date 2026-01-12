import java.util.List;
import java.util.ArrayList;

public class ConcreteAggregate implements IAggregate {
    private List<String> items = new ArrayList<>();

    public void addItem(String item) {
        items.add(item);
    }

    @Override
    public IIterator createIterator() {
        return new ConcreteIterator(items);
    }
}
