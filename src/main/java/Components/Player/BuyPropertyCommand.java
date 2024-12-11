package Components.Player;

import Components.CLI.Command;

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