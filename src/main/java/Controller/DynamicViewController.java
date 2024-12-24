package Controller;

import Model.Cell_Manager.Cell;
import Model.Player.Player;
import View.DisplayView.Display;
import View.DisplayView.DynamicView;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class DynamicViewController {
    private final DynamicView view;

    private Cell cell;
    private Player owner;
    private Player player;


    public DynamicViewController(Display display, Screen screen) {
        this.view = new DynamicView(display, screen); // Pass the display instance to DynamicView
    }

     public void updatePlayer(Player player) throws IOException {
        if (player != null){
            this.player = player;
        }

        viewDisplayPlayer();
     }

    public void updateVariables(Player player, Cell cell, Player owner) throws IOException {
        if (player != null) {
            this.player = player;
        }
        if (cell != null) {
            this.cell = cell;
        }
        if (owner != null) {
            this.owner = owner;
        }

        viewDisplayCell();
    }


    public void viewDisplayCell() throws IOException {
        view.viewDisplayCell(player, cell, owner);
    }

    public void viewDisplayPlayer() throws IOException {
        view.viewDisplayPlayer(player);
    }
}
