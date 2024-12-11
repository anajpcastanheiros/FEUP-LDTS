package Components.CLI;

import Components.Player.Player;

public class RollDiceCommand implements Command {
    private Player player;

    public RollDiceCommand(Player player) {
        this.player = player;
    }

    public void execute() {
        player.rollDice();
    }

    public String getDescription() {
        return player.getName() + " executed: RollDice";
    }
}