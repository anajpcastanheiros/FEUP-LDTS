package Components.Player.Commands;

import Components.CLI.Command;
import Components.Player.Player;

public class BuyPropertyCommand implements Command {
    private Player player;

    public BuyPropertyCommand(Player player) {
        this.player = player;
    }

    public void execute() {
        player.buyProperty();
    }

    public String getDescription() {
        return player.getName() + " executed: BuyProperty";
    }
}