// The Model extends Subject so it can notify Views
public class Model extends ISubject {
    private String data;

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
        // CRITICAL: Notify view when data changes
        notifyObservers(data);
    }
}
