package Controller.States;

import Model.Dice;
import Model.Player;

public class InJailState implements PlayerState {
    private int consecutiveRolls = 0;
    private int consecutiveDoubles = 0;

    @Override
    public void rollDice(Player player, Dice dice) throws InterruptedException {
        if (consecutiveRolls != 3){
            dice.rollDices();
            if (dice.doubles) {
                consecutiveDoubles++;
                if (consecutiveDoubles == 3) {
                    player.setState(new RegularState());
                }
            }
            consecutiveRolls++;
        } else {
            player.setState(new RegularState());
        }
    }

    @Override
    public void buyProperty(Player player, int position) {
    }

    @Override
    public void buyHouse(Player player) {
    }

    @Override
    public String getStateDescription() {
        return "In Jail";
    }

    public void setConsecutiveRolls(int consecutiveRolls) {
        this.consecutiveRolls = consecutiveRolls;
    }
}