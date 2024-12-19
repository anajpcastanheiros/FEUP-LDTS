package Controller;

import Controller.CLI_Manager.CLI;
import Controller.Cell_Manager.CellManager;
import Model.Player.Player;
import View.DisplayView.Display;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TurnController {
    private final Display display;
    private final Screen screen;

    private final CellManager cellCTRL;

    List<Player> playerList = new ArrayList<>();
    Map<Player, CLI> playerCliMap = new HashMap<>();

    public boolean turn = true;

    TurnController(Display display, Screen screen, CellManager cellController){
        this.display = display;
        this.screen = screen;

        this.cellCTRL = cellController;
    }

    void initTurns() throws IOException {
        List<TextColor> colors = List.of(TextColor.ANSI.RED, TextColor.ANSI.YELLOW, TextColor.ANSI.GREEN, TextColor.ANSI.BLUE);
        for (int i = 1; i < 5; i++) {
            System.out.println("initTurns: "+i);
            Player player = new Player("player" + i, i, colors.get(i-1));
            System.out.println(colors.get(i-1));
            CLI cli = new CLI(player, display, screen, cellCTRL);
            playerList.add(player);
            playerCliMap.put(player, cli);
            player.showPawn();
        }
    }

    void run() throws IOException {

        initTurns();

        boolean playing = true;

        while (playing){
            for (int i = 0; i < playerList.size(); i++){
                Player player = playerList.get(i);
                CLI cli = playerCliMap.get(player);

                cli.run();

                if (!turn){
                    continue; // Skip to the next player
                }

                System.out.println(player.getName() + "'s turn is completed.");


                if (player.account_balance < 0){
                    playing = false; // End game loop
                    playerList.remove(i);
                    playerCliMap.remove(player);
                    break;
                }

            }
            if (playerList.size()==1){
                display.showMessage("Player: " + playerList.getFirst().getName(), 1, 18);
                break;
            }
        }
    }
}

