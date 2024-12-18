package Model;

import Controller.PlayerController;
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
    public int price;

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

    public List<Property> getProperties() {
        return Properties;
    }

    public void rollDice() throws IOException {
        PlayerController.rollDice(this, pawn);
    }

    public void withdraw(){
        PlayerController.withdraw(price, account_balance);
    }

    public void deposit(int price){
        PlayerController.deposit(price, account_balance);
    }

    public void buyProperty(Property property) {
        PlayerController.buyProperty(this, property);
    }

    public void showPawn() throws IOException {
        pawn.showSelf(this);
    }

    public TextColor getPawnColor(){
        return pawn.color;
    }

    public void buyHouse() {
        PlayerController.buyHouse(this);
    }

    public String buyHouseDescription(){
        if (jail) return "You cannot buy a house because you are in Jail";
        else return "Bought House";
    }

    public String buyPropertyDescription(boolean success){
        if (success) return "You cannot buy a property because you are in Jail";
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