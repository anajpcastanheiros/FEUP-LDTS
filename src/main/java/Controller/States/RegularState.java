package Controller.States;

import Model.Dice;
import Model.Player;

public class RegularState implements PlayerState {

    @Override
    public void rollDice(Player player, Dice dice){
        int steps = dice.rollDices();
        //pawn.move(steps)
        player.position += steps;
    }

    @Override
    public void buyProperty(Player player, int position) {

    }

    @Override
    public void buyHouse(Player player) {

    }

    @Override
    public String getStateDescription() {
        return "Free";
    }
}