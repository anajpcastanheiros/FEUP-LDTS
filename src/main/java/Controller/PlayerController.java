package Controller;

import Model.Dice;
import Model.Player;

public class PlayerController {
    private static int consecutiveRolls = 0;
    private static int consecutiveDoubles = 0;

    public static void rollDice(Player player, Dice dice) throws InterruptedException {
        if (player.getState()){
            if (consecutiveRolls != 3){
                dice.rollDices();
                if (dice.doubles) {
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
            int steps = dice.rollDices();
            //pawn.move(steps)
            player.position += steps;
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
