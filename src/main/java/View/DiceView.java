package View;

import java.io.IOException;

public class DiceView {

    private final Display display;

    public DiceView(Display display){
        this.display = display;
    }

    public void displayRoll(int i1, int i2) throws IOException {
        //display.showMessage("--------------------------------------------", 1, 5);
        //display.showMessage("|                     |                    |", 1, 6);
        display.showMessage("      Dice 1: " + i1 + "       |     Dice 2: " + i2 + "       ", 1, 6);
        //display.showMessage("|                     |                    |", 1, 8);
        //display.showMessage("--------------------------------------------", 1, 9);
    }

}
