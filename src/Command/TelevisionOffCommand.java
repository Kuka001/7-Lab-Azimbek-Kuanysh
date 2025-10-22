package Command;

public class TelevisionOffCommand implements ICommand {
    private Television television;

    public TelevisionOffCommand(Television television) {
        this.television = television;
    }

    public void execute() {
        television.off();
    }

    public void undo() {
        television.on();
    }
}