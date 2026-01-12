public class ConcreteColleagueA extends Colleague {
    public ConcreteColleagueA(IMediator mediator) {
        super(mediator);
    }

    public void send(String message) {
        System.out.println("Colleague A sends: " + message);
        mediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println("Colleague A received: " + message);
    }
}
