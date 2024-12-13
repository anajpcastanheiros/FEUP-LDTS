package Model;

import Controller.PlayerController;

import java.util.List;

public class Player {
    private final String name;
    private boolean jail = false;
    public int position;
    private Dice dice;
    private List<Property> Properties;

    public Player(String name, Dice dice) {
        this.name = name;
        this.dice = dice;
    }

    public String getName() {
        return this.name;
    }

    public void setState(boolean jail) {
        this.jail = jail;
    }

    public void rollDice() throws InterruptedException {
        PlayerController.rollDice(this, dice);
    }

    public void buyProperty() {
        PlayerController.buyProperty(this, position);
    }

    public String buyPropertyDescription(){
        if (jail) return "You cannot buy a property because you are in Jail";
        else return "Bought Property";
    }

    public void buyHouse() {
        PlayerController.buyHouse(this);
    }

    public String buyHouseDescription(){
        if (jail) return "You cannot buy a house because you are in Jail";
        else return "Bought House";
    }

    public boolean getState() {
        return this.jail;
    }

    public String getStateDescription(){
        return PlayerController.getStateDescription();
    }
}