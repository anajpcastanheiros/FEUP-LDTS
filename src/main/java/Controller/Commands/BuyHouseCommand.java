package Controller.Commands;

import Model.Player;

public class BuyHouseCommand implements Command {
    private Player player;

    public BuyHouseCommand(Player player) {
        this.player = player;
    }

    public void execute() {
        player.buyHouse();
    }

    public String getDescription() {
        return player.buyHouseDescription();
    }
}