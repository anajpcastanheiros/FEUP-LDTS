package Components.Player.States;

import Components.Player.Player;

public class InJailState implements PlayerState {
    @Override
    public void rollDice(Player player) {
        System.out.println(player.getName() + " is in jail and cannot move unless they roll doubles or pay bail.");
        // Implement jail-specific dice rolling logic
    }

    @Override
    public void buyProperty(Player player) {
        System.out.println(player.getName() + " cannot buy properties while in jail.");
    }

    @Override
    public void buyHouse(Player player) {
        System.out.println(player.getName() + " cannot buy houses while in jail.");
    }
}