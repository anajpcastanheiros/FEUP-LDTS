package Model;

// Concrete subclasses
class Start extends Cell {
    private int moneyStart=200;
    private Player player;

    public Start() {
        super();
    }

    public int getMoneyStart(){
        return moneyStart;
    }

    /*
    public void giveMoney(){
        player.deposit(moneyStart);
    }

     */

    @Override
    public String getDescription() {
        return "This is the Start cell. Collect $200!";
    }
}
