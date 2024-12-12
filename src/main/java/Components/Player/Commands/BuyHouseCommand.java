package Components.Player.Commands;

import Components.CLI.Command;
import Components.Player.Player;

public class BuyHouseCommand implements Command {
    private Player player;

    public BuyHouseCommand(Player player) {
        this.player = player;
    }

    public void execute() {
        player.buyHouse();
    }

    public String getDescription() {
        return player.getName() + " executed: BuyHouse";
    }
}