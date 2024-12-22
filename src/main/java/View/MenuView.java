package View;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class MenuView {
    private final Screen screen;

    public MenuView(Screen screen) {
        this.screen = screen;
    }

    public void displayMenu(String[] options) throws IOException {
        TextGraphics tg = screen.newTextGraphics();
        tg.setForegroundColor(TextColor.ANSI.WHITE);

        // ASCII art for "MONOPOLY"
        tg.putString(0, 2, " /$$      /$$                                                   /$$          ");
        tg.putString(0, 3, "| $$$    /$$$                                                  | $$          ");
        tg.putString(0, 4, "| $$$$  /$$$$  /$$$$$$  /$$$$$$$   /$$$$$$   /$$$$$$   /$$$$$$ | $$ /$$   /$$");
        tg.putString(0, 5, "| $$ $$/$$ $$ /$$__  $$| $$__  $$ /$$__  $$ /$$__  $$ /$$__  $$| $$| $$  | $$");
        tg.putString(0, 6, "| $$  $$$| $$| $$  \\ $$| $$  \\ $$| $$  \\ $$| $$  \\ $$| $$  \\ $$| $$| $$  | $$");
        tg.putString(0, 7, "| $$\\  $ | $$| $$  | $$| $$  | $$| $$  | $$| $$  | $$| $$  | $$| $$| $$  | $$");
        tg.putString(0, 8, "| $$ \\/  | $$|  $$$$$$/| $$  | $$|  $$$$$$/| $$$$$$$/|  $$$$$$/| $$|  $$$$$$$");
        tg.putString(0, 9, "|__/     |__/ \\______/ |__/  |__/ \\______/ | $$____/  \\______/ |__/ \\____  $$");
        tg.putString(0, 10, "                                           | $$                     /$$  | $$");
        tg.putString(0, 11, "                                           | $$                    |  $$$$$$/ ");
        tg.putString(0, 12, "                                           |__/                     \\______/  ");

        // Dynamically display the menu options from the options array
        int yPosition = 15;
        for (String option : options) {
            tg.putString(10, yPosition, option);
            yPosition += 2;  // Move to the next line
        }

        screen.refresh();
    }




    public void clearScreen() throws IOException {
        screen.clear();
        screen.refresh();
    }
}
