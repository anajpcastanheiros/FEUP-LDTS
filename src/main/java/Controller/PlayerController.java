package Controller;

import Model.Cell_Manager.Cell;
import Model.Pawn;
import Model.Player.Player;
import Model.Cell_Manager.Property;

import java.io.IOException;

public class PlayerController {
    private static int consecutiveRolls = 0;
    private static int consecutiveDoubles = 0;
    private static Cell cell;

    PlayerController(Cell cell){
        this.cell = cell;
    }

    public static void rollDice(Player player, Pawn pawn) throws IOException {

        if (player.getState()){
            if (consecutiveRolls != 3){
                DiceController.rollDices(true);
                if (DiceController.doubles) {
                    consecutiveDoubles++;
                    if (consecutiveDoubles == 3) {
                        player.setState(false);
                    }
                }
                consecutiveRolls++;
            }
        } else {
            int steps = DiceController.rollDices(false);
            pawn.move(steps);

        }

    }

    public static void withdraw(Player player, int price) {
        if (player.account_balance >= price) {
            player.account_balance -= price;
        }
        else {
            throw new IllegalStateException("You don't have enough money");
        }
    }

    public static void deposit(Player player, int price) {
        player.account_balance += price;
    }

    public static void buyProperty(Player player, Property property) {
        player.withdraw(property.getRent());
        player.getProperties().add(property);
    }

    public static void buyHouse(Player player, Property property) {
        int num;
        if (property.getHouseNumber()<5){
            num = property.getHouseNumber()+1;
        } else {
            num = property.getHouseNumber();
        }
        property.setHouseNumber(num);
    }

    public static String getStateDescription() {
        return "";
    }
}
