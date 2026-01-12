public interface IIterator {
    void first();

    Object next();

    boolean isDone();

    Object currentItem();
}
