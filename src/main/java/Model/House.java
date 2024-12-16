package Model;

class House extends Cell {
    private final String name;
    private final int housePrice;
    private final int houseRent;
    private int level; // The level of the house (1-4, or 0 if no houses)
    private Player owner;


    public House(String name, int housePrice, int houseRent) {
        super();
        this.name = name;
        this.housePrice = housePrice;
        this.houseRent = houseRent;
        this.level = 0; // Initially no houses
    }


    public String getName() {
        return name;
    }

    public int getHousePrice() {
        return housePrice;
    }

    public int getRent() {
        return houseRent * level;
    }

    public int getLevel() {
        return level;
    }

    public Player getOwner() {
        return owner;
    }

    // Setters
    public void setOwner(Player owner) {
        this.owner = owner;
    }

    public void upgradeHouse() {
        if (level < 5) {
            level++;
        } else {
            throw new IllegalStateException("Hotel has already been bought here.");
        }
    }

    public void downgradeHouse() {
        if (level > 0) {
            level--;
        } else {
            throw new IllegalStateException("House level cannot go below 0.");
        }
    }

    // Description
    @Override
    public String getDescription() {
        return "House: " + name + ", House Price: $" + housePrice + ", Rent: $" + getRent() + ", House Level: " + level;
    }
}