package Controller;
import Controller.Commands.*;
import Model.Player;
import View.Display;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static Controller.TurnController.diceRolled;

public class CLI {
    private final CommandLogger logger;
    private final Display display;
    private final Map<String, Command> commands;
    private final Screen screen;

    public CLI(Player player, CommandLogger logger, Display display, Screen screen) {
        this.logger = logger;
        this.display = display;
        this.screen = screen; // Initialize the screen field

        // Map commands to their actions
        this.commands = new HashMap<>();
        commands.put("buy -property", new BuyPropertyCommand(player));
        commands.put("roll", new RollDiceCommand(player));
        commands.put("buy -house", new BuyHouseCommand(player));
        commands.put("player -state", new GetPlayerStateCommand(player));
    }

    public void run() throws IOException {

        while (true) {
            String command = display.getInput(screen); // Use the screen instance

            if (command == null) continue;
            try {
                switch (command.toLowerCase()) {
                    case "quit":
                        display.showMessage("Exiting the game...", 1, 4);
                        return;

                    case "buy -property":
                        if (diceRolled) {
                            processInput("buy -property");
                            break;
                        }

                    case "roll":
                        processInput("roll");
                        diceRolled = true;
                        break;

                    case "buy -house":
                        if (diceRolled) {
                            processInput("buy -house");
                            break;
                        }

                    case "player -state":
                        processInput("player -state");
                        break;

                    case "commands":
                        display.showMessage("Commands:", 1, 4);
                        display.showMessage("buy -property              buys current ", 1, 5);
                        display.showMessage("                           property",1,6);
                        display.showMessage("roll                       rolls the dice", 1, 7);
                        display.showMessage("buy -house<n>, <name>      buys n houses", 1, 8);
                        display.showMessage("                           for the selected ",1,9);
                        display.showMessage("                           property", 1,10);
                        display.showMessage("quit                       quits game", 1, 11);
                        break;

                    default:
                        display.showMessage("Unknown command: " + command, 1, 4);
                        break;
                }
            } catch (Exception e) {
                display.showMessage("An error occurred: " + e.getMessage(), 1, 4);
            }


            screen.refresh(); // Refresh the screen
        }

    }


    private void processInput(String input) throws InterruptedException, IOException {
        Command command = commands.get(input);

        if (command != null) {
            command.execute();           // Execute the command
            logger.logCommand(command);
            display.showMessage(command.getDescription(), 1, 4);
        } else {
            display.showMessage("Invalid command. Try again.", 1, 4);
        }
    }
}
