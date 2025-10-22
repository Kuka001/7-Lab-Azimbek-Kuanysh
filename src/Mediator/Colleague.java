package Mediator;

public abstract class Colleague {
    protected IMediator mediator;

    public Colleague(IMediator mediator) {
        this.mediator = mediator;
    }

    public abstract void receiveMessage(String message);

    public void send(String message) {
        mediator.sendMessage(message, this);
    }
}