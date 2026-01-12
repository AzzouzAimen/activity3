public class ConcreteColleagueB extends Colleague {
    public ConcreteColleagueB(IMediator mediator) {
        super(mediator);
    }

    public void send(String message) {
        System.out.println("Colleague B sends: " + message);
        mediator.sendMessage(message, this);
    }

    @Override
    public void receive(String message) {
        System.out.println("Colleague B received: " + message);
    }
}
