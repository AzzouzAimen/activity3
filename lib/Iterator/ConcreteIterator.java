import java.util.List;

public class ConcreteIterator implements IIterator {
    private List<String> items;
    private int position = 0;

    public ConcreteIterator(List<String> items) {
        this.items = items;
    }

    @Override
    public void first() {
        position = 0;
    }

    @Override
    public Object next() {
        if (!isDone()) {
            return items.get(position++);
        }
        return null;
    }

    @Override
    public boolean isDone() {
        return position >= items.size();
    }

    @Override
    public Object currentItem() {
        if (!isDone()) {
            return items.get(position);
        }
        return null;
    }
}
