package Components.Player.States;

import Components.Player.Player;

public interface PlayerState {
    void rollDice(Player player);
    void buyProperty(Player player);
    void buyHouse(Player player);
}