package Controller;

import Model.Player;

//Todo: End turn in line 32

public class PlayerController {
    private static int consecutiveRolls = 0;
    private static int consecutiveDoubles = 0;

    public static void rollDice(Player player, DiceController dice) {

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
            int steps = DiceController.rollDices();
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
