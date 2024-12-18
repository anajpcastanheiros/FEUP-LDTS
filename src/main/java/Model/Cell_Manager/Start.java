package Model.Cell_Manager;

import Model.Player.Player;

// Concrete subclasses
class Start extends Cell {
    private int moneyStart=200;

    public Start() {
        super();
    }

    public int getMoneyStart(){return moneyStart;}


    public void giveMoney(Player player){
        player.deposit(moneyStart);
    }



    @Override
    public String getDescription() {
        return "This is the Start cell. Collect $200!";
    }
}
