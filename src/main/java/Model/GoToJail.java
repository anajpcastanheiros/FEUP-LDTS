package Model;

import java.io.IOException;

public class GoToJail extends Cell {
    private boolean jail;

    public GoToJail() {
        super();
    }
    
    public void goToJail(Player player) throws IOException {
        player.setState(jail);
        player.pawn.showJail();
    }


    @Override
    public String getDescription() {
        return "Go directly to Jail. Do not pass Start!";
    }
}
