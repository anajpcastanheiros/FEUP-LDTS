package Model.Player;

import Controller.PlayerController;
import Model.Cell_Manager.Property;
import Model.Pawn;
import com.googlecode.lanterna.TextColor;

import java.io.IOException;
import java.util.List;

public class Player {
    private final String name;
    public int position_index = 0;
    public int ref;
    public TextColor color;
    public Pawn pawn;
    public int account_balance = 1500;


    private List<Property> Properties;

    private boolean bankrupt = false;
    private boolean jail = false;

    public Player(String name, int ref, TextColor color) {
        this.name = name;
        this.ref = ref;
        this.color = color;
        this.pawn = new Pawn(this, color);  // Initialize pawn after color is set
    }


    public void setPawnX(int x){
        pawn.setX(x);
    }

    public void setPawnY(int y){
        pawn.setY(y);
    }

    public int getPawnX(){
        return pawn.getX();
    }

    public int getPawnY(){
        return pawn.getY();
    }

    public void rollDice() throws IOException {
        PlayerController.rollDice(this, pawn);
    }

    public void buyProperty() {
        PlayerController.buyProperty(this, position_index);
    }

    public void showPawn() throws IOException {
        pawn.showSelf(this);
    }

    public TextColor getPawnColor(){
        return pawn.color;
    }

    public void buyHouse(Property property) {
        PlayerController.buyHouse(this, property);
    }

    public String buyHouseDescription(boolean success){
        if (success) return "Bought House";
        else return "The cell you are in is not a property";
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

    public boolean getBankrupt(){
        return this.bankrupt;
    }

    public void setBankrupt(boolean bankrupt){
        this.bankrupt = bankrupt;
    }

    public int getPosition_index() {
        return position_index;
    }

    public void setPosition_index(int position) {
        this.position_index = position;
    }
}