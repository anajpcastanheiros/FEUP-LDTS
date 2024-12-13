package Model;

import Controller.States.InJailState;
import Controller.States.PlayerState;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

public class Player {
    private final String name;
    private PlayerState state;
    public int position;
    private Dice dice;
    private List<Property> Properties;

    public Player(String name, Dice dice) {
        this.name = name;
        this.dice = dice;
        this.state = new InJailState(); // Default state is RegularState
    }

    public String getName() {
        return this.name;
    }

    public void setState(PlayerState state) {
        this.state = state;
    }

    public void rollDice() throws IOException, InterruptedException {
        state.rollDice(this, dice);
    }

    public void buyProperty() {
        state.buyProperty(this, position);
    }

    public String buyPropertyDescription(){
        if (Objects.equals(state, new InJailState())) return "You cannot buy a property because you are in Jail";
        else return "Bought Property";
    }

    public void buyHouse() {
        state.buyHouse(this);
    }

    public String buyHouseDescription(){
        if (Objects.equals(state, new InJailState())) return "You cannot buy a house because you are in Jail";
        else return "Bought House";
    }

    public void getState() {
    }

    public String getStateDescription(){
        return state.getStateDescription();
    }
}