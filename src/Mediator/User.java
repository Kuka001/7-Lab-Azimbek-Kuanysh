package Mediator;

public class User extends Colleague {
    private String name;

    public User(IMediator mediator, String name) {
        super(mediator);
        this.name = name;
    }

    @Override
    public void receiveMessage(String message) {
        System.out.println(this.name + " получил сообщение: " + message);
    }

    @Override
    public void send(String message) {
        System.out.println(this.name + " отправляет сообщение: " + message);
        mediator.sendMessage(message, this);
    }
}