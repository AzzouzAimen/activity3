public abstract class Handler {
    protected Handler successor;

    public void setNext(Handler successor) {
        this.successor = successor;
    }

    public abstract void handleRequest(String request);
}
