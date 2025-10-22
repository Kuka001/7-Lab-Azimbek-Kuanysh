package Command;

public class TelevisionOnCommand implements ICommand {
    private Television television;

    public TelevisionOnCommand(Television television) {
        this.television = television;
    }

    public void execute() {
        television.on();
    }

    public void undo() {
        television.off();
    }
}