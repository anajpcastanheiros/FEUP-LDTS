package Controller.States;

import Model.Dice;
import Model.Player;

import java.io.IOException;

public interface PlayerState {

    void rollDice(Player player, Dice dice) throws IOException, InterruptedException;
    void buyProperty(Player player, int position);
    void buyHouse(Player player);

    String getStateDescription();
}