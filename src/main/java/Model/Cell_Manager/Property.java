package Model.Cell_Manager;

import Controller.PropertyController;
import Model.Player.Player;

public class Property extends Cell {
    public Player owner = null;
    public final String name;
    public final int price;
    private final int rent;
    private final int housePrice;
    private final int houseRent;
    private int houseNumber;
    public int x, y;

    Property(String name, int price, int rent, int housePrice, int houseRent, int x, int y){
        super();
        this.name = name;
        this.price = price;
        this.rent = rent;
        this.housePrice = housePrice;
        this.houseRent = houseRent;
        this.x = x;
        this.y = y;
    }

    public int getRent() {

        if(houseNumber > 0 && houseNumber != 5){
            return rent + houseRent * houseNumber;
        }
        else if(houseNumber == 5){
            return rent + houseRent * 6;
        }
        return rent;
    }

    public int getHouseNumber() {
        return houseNumber;
    }

    public void acquireHouse() {
        PropertyController.acquireHouse(this);
    }

    public int getHousePrice() {
        return housePrice;
    }

    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public void setHouseNumber(int houseNumber) {
        this.houseNumber = houseNumber;
    }

    public String getName(){
        return name;
    }

    @Override
    public String getDescription() {
        return "";
    }
}

