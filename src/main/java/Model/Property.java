package Model;

public class Property extends Cell{
    public Player owner = null;
    public final String name;
    public final int price;
    private final int rent;
    private final int housePrice;
    private int houseNumber;

    Property(String name, int price, int rent, int housePrice){
        super();
        this.name = name;
        this.price = price;
        this.rent = rent;
        this.housePrice = housePrice;
    }

    public int getRent() {
        return rent;
    }

    public int getHouseNumber() {
        return houseNumber;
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

    @Override
    public String getDescription() {
        return "";
    }
}
