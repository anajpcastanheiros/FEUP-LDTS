package Controller.Commands;

import java.io.IOException;

public interface Command {
    void execute() throws IOException, InterruptedException;
    String getDescription();
}
