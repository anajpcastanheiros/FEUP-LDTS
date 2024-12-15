package Controller;

import Model.Player;
import View.Display;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TurnController {
    private final Display display;
    private final DiceController diceController;
    private final Screen screen;

    List<Player> playerList = new ArrayList<>();
    Map<Player, CLI> playerCliMap = new HashMap<>();

    public boolean turn = true;
    public static boolean diceRolled = false;

    TurnController(Display display, DiceController diceController, Screen screen){
        this.display = display;
        this.diceController = diceController;
        this.screen = screen;
    }

    void initTurns(){
        for (int i = 1; i < 5; i++) {
            Player player = new Player("player" + i, diceController);
            CLI cli = new CLI(player, display, screen);
            playerList.add(player);
            playerCliMap.put(player, cli);
        }
    }

    void run() throws IOException {

        initTurns();

        boolean playing = true;

        while (playing){
            for (int i = 0; i < playerList.size(); i++){
                Player player = playerList.get(i);
                CLI cli = playerCliMap.get(player);

                diceRolled = false;

                cli.run();

                if (!turn){
                    continue; // Skip to the next player
                }

                System.out.println(player.getName() + "'s turn is completed.");

                /*
                if (some condition){
                    playing = false; // End game loop
                    break;
                }
                 */

            }
        }
    }
}

