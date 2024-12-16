package Controller;

import Model.Pawn;
import Model.Player;

import java.io.IOException;

//Todo: End turn in line 32

public class PlayerController {
    private static int consecutiveRolls = 0;
    private static int consecutiveDoubles = 0;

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
            } else {
                //end turn
            }
        } else {
            int steps = DiceController.rollDices(false);
            System.out.println(steps);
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
