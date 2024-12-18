package Controller.CLI_Manager;

import Model.Cell_Manager.Cell;
import Model.Cell_Manager.Property;
import Model.Player.Player;

import java.io.IOException;

public class PayRentCommand implements Command {
    Player player;
    Property cell;

    PayRentCommand(Player player, Property cell){
        this.player = player;
        this.cell = cell;
    }

    public void execute() {
        player.withdraw(cell.getRent());
    }

    public String getDescription() {
        return "You payed: " + ((Property) cell).getRent();
    }
}
