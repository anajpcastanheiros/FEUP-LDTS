package Controller;

import Model.Cell;
import Model.Pawn;
import Model.Player;

import java.io.IOException;

public class PlayerController {
    private static int consecutiveRolls = 0;
    private static int consecutiveDoubles = 0;
    private static Cell cell;

    PlayerController(Cell cell){
        this.cell = cell;
    }

    public static void rollDice(Player player, Pawn pawn) throws IOException {

        if (player.getState()){
            if (consecutiveRolls != 3){
                DiceController.rollDices(true);
                if (DiceController.doubles) {
                    consecutiveDoubles++;
                    if (consecutiveDoubles == 3) {
                        player.setState(false);
                    }
                }
                consecutiveRolls++;
            }
        } else {
            int steps = DiceController.rollDices(false);
            pawn.move(steps);


        }

    }

    public static void buyProperty(Player player, int position) {
    }

    public static void buyHouse(Player player) {
    }

    public static String getStateDescription() {
        return "";
    }
}
