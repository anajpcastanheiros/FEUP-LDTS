package Controller.Commands;

import Model.Cell;
import Model.Player;
import Model.Property;

public class BuyPropertyCommand implements Command {
    private Player player;
    private Cell cell;
    private boolean success;

    public BuyPropertyCommand(Player player, Cell cell) {
        this.player = player;
        this.cell = cell;
    }

    public void execute() {
        if (cell.getKey(player.position_index - 1) instanceof Property property){
            player.buyProperty(property);
            success = true;
        }
        else {
            success = false;
        }
    }

    public String getDescription() {
        return player.buyPropertyDescription(success);
    }
}