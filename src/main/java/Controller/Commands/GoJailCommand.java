package Controller.Commands;

import Model.Cell;
import Model.GoToJail;
import Model.Player;

import java.io.IOException;

public class GoJailCommand implements Command{
    Player player;
    GoToJail cell;

    public GoJailCommand(Player player, GoToJail cell) {
        this.player = player;
        this.cell = cell;
    }

    public void execute() throws IOException, InterruptedException {
        cell.goToJail(player);
    }

    public String getDescription() {
        return "You went to jail";
    }
}
