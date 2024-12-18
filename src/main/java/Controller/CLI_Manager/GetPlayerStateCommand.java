package Controller.CLI_Manager;

import Model.Player.Player;

public class GetPlayerStateCommand implements Command {
    private Player player;

    public GetPlayerStateCommand(Player player) {
        this.player = player;
    }

    public void execute() {
        player.getState();
    }

    public String getDescription() {
        return player.getStateDescription();
    }
}
