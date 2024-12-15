package Model;

import Controller.DiceController;
import Controller.PlayerController;

import java.util.List;

public class Player {
    private final String name;
    private boolean jail = false;
    public int position;
    private final DiceController diceCTRL;
    private List<Property> Properties;

    public Player(String name, DiceController diceCTRL) {
        this.name = name;
        this.diceCTRL = diceCTRL;
    }



    public void rollDice() {
        PlayerController.rollDice(this, diceCTRL);
    }

    public void buyProperty() {
        PlayerController.buyProperty(this, position);
    }



    public void buyHouse() {
        PlayerController.buyHouse(this);
    }

    public String buyHouseDescription(){
        if (jail) return "You cannot buy a house because you are in Jail";
        else return "Bought House";
    }

    public String buyPropertyDescription(){
        if (jail) return "You cannot buy a property because you are in Jail";
        else return "Bought Property";
    }

    public String getStateDescription(){
        return PlayerController.getStateDescription();
    }



    public String getName() {
        return this.name;
    }

    public boolean getState() {
        return this.jail;
    }

    public void setState(boolean jail) {
        this.jail = jail;
    }
}