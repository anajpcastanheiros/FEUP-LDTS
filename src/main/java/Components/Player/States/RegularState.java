package Components.Player.States;

import Components.Player.Player;

public class RegularState implements PlayerState {
    @Override
    public void rollDice(Player player) {
        System.out.println(player.getName() + " rolled the dice and moved.");
    }

    @Override
    public void buyProperty(Player player) {
        System.out.println(player.getName() + " bought a property.");
    }

    @Override
    public void buyHouse(Player player) {
        System.out.println(player.getName() + " bought a house.");
    }
}