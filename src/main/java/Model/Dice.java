package Model;

import View.Display;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dice {
    private final Random random;
    private final Display display;
    public boolean doubles;

    public Dice(Display display) {
        this.random = new Random();
        this.display = display;
    }

    public int rollDices() {
        List<int[]> rolls = new ArrayList<>();
        int finalDice1;
        int finalDice2;

        display.showMessage("--------------------------------------------", 1, 28);
        display.showMessage("|                     |                    |", 1, 29);
        display.showMessage("|     Dice 1: 0       |     Dice 2: 0      |", 1, 30);
        display.showMessage("|                     |                    |", 1, 31);
        display.showMessage("--------------------------------------------", 1, 32);

        display.showMessage("Rolling now...", 1, 34);

        for (int i = 0; i < 20; i++) {
            int currentDice1 = random.nextInt(6) + 1;
            int currentDice2 = random.nextInt(6) + 1;

            rolls.add(new int[]{currentDice1, currentDice2});
        }

        for (int[] roll : rolls) {
            int roll1 = roll[0];
            int roll2 = roll[1];
            display.showMessage("|     Dice 1: " + roll1 + "       |     Dice 2: " + roll2 + "      |", 1, 30);
        }

        finalDice1 = rolls.getLast()[0];
        finalDice2 = rolls.getLast()[1];

        display.showMessage("--------------------------------------------", 1, 28);
        display.showMessage("|                     |                    |", 1, 29);
        display.showMessage("|     Dice 1: " + finalDice1 + "       |     Dice 2: " + finalDice2 + "      |", 1, 30);
        display.showMessage("|                     |                    |", 1, 31);
        display.showMessage("--------------------------------------------", 1, 32);

        this.doubles = (finalDice1 == finalDice2);

        return finalDice1 + finalDice2;
    }
}
