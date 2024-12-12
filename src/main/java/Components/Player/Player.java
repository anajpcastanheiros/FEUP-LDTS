package Components.Player;

import Components.Player.States.PlayerState;
import Components.Player.States.RegularState;

public class Player {
    private final String name;
    private PlayerState state;

    public Player(String name) {
        this.name = name;
        this.state = new RegularState(); // Default state is RegularState
    }

    public String getName() {
        return this.name;
    }

    public void setState(PlayerState state) {
        this.state = state;
    }

    public void rollDice() {
        state.rollDice(this);
    }

    public void buyProperty() {
        state.buyProperty(this);
    }

    public void buyHouse() {
        state.buyHouse(this);
    }

    public PlayerState getState() {
        return state;
    }
}