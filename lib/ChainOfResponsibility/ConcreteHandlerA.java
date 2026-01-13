public class ConcreteHandlerA extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.equals("A")) {
            System.out.println("Handler A processed request: " + request);
        } else if (successor != null) {
            successor.handleRequest(request);
        }
    }
}
