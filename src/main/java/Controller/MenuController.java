package Controller;

import Model.MenuModel;
import View.MenuView;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class MenuController {
    private final MenuModel model;
    private final MenuView view;
    private final Screen screen;

    public MenuController(MenuModel model, MenuView view, Screen screen) {
        this.model = model;
        this.view = view;
        this.screen = screen;
    }

    public void runMenu() {
        try {
            view.displayMenu(model.getOptions().toArray(new String[0]));
            boolean running = true;

            while (running) {
                KeyStroke key = screen.readInput();
                if (key.getKeyType() == KeyType.Character) {
                    char ch = Character.toLowerCase(key.getCharacter());
                    switch (ch) {
                        case '1': // Start Game
                            running = false;
                            break;
                        case '2': // View Rules
                            view.clearScreen();
                            view.displayMenu(new String[]{
                                    "Rules:",
                                    "1. Roll two dice and move your token clockwise.",
                                    "2. If you land on an unowned property, you can buy it.",
                                    "3. If owned, pay the owner rent as per the property card.",
                                    "4. If you roll doubles three times, go to Jail.",
                                    "5. Develop properties by building houses and hotels.",
                                    "6. Goal: Bankrupt all other players to win!",
                                    "Press any key to return"
                            });
                            screen.readInput();
                            view.clearScreen();
                            view.displayMenu(model.getOptions().toArray(new String[0]));
                            break;
                        case 'q': // Quit
                            running = false;
                            screen.stopScreen();
                            break;
                        default:
                            break;
                    }
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
