package Controller.CLI_Manager;

import Model.Cell_Manager.Cell;
import Model.Player.Player;
import Model.Cell_Manager.Property;

public class BuyHouseCommand implements Command {
    private final Player player;
    private final Cell cell;
    private boolean success;

    public BuyHouseCommand(Player player, Cell cell) {
        this.player = player;
        this.cell = cell;
    }

    public void execute() {
        if (cell.getKey(player.position_index - 1) instanceof Property property){
            if (property.getHouseNumber() < 5){
                property.setHouseNumber(property.getHouseNumber()+1);
            }
            player.buyHouse(property);
            success=true;
        } else {
            success = false;
        }
    }

    public String getDescription() {
        return player.buyHouseDescription(success);
    }
}