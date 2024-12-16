package Controller.Commands;

import Model.Player;
import Model.Position;

public class PawnController {
    private static final int cellWidth = 21;
    private static final int cellHeight = 10;
    private int x=0;
    private int y=0;

    public Position move(int steps, Player player){
        int boardWidth = 5;
        int boardHeight = 5;

        int pos = player.getPosition();

        int totalCells = 2 * (boardWidth + boardHeight - 2);

        for (int i = 0; i < steps + pos; i++){
            //move right
            if (y == 0 && x < (boardWidth - 1) * cellWidth){
                x += cellWidth;
            }
            //move down
            else if (x == (boardWidth - 1) * cellWidth && y < (boardHeight - 1) * cellHeight){
                y += cellHeight;
            }
            //move left
            else if (y == (boardHeight - 1) * cellHeight && x > 0){
                x -= cellWidth;
            }
            //move up
            else if (x == 0 && y > 0) {
                y -= cellHeight;
            }
        }

        Position position = new Position(x, y);

        int newPos = (pos + steps) % totalCells;

        player.setPosition(newPos);

        return position;
    }
}
