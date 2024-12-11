package Components.CLI;
import Components.*;
import Components.Player.BuyHouseCommand;
import Components.Player.BuyPropertyCommand;
import Components.Player.Player;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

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
    }

    public void run() throws IOException {
        //Podemos dar display no display ou aqui
        //display.showMessage("Commands: buy property, (r)oll dice, (h)uy house, (q)uit", 0, 0);

        while (true) {
            String command = display.getInput(screen); // Use the screen instance

            if (command == null) continue;
            try {
                switch (command.toLowerCase()) {
                    case "quit":
                        display.showMessage("Exiting the game...", 1, 4);
                        return; // Exit the game

                    case "buy -property":
                        display.showMessage("Buying property...", 1, 4);
                        // Call the relevant method for buying property
                        processInput("buy -property");
                        break;

                    case "roll":
                        display.showMessage("Rolling the dice...", 1, 4);
                        // Call the relevant method for rolling dice
                        processInput("roll");
                        break;

                    case "buy -house":
                        display.showMessage("Buying house...", 1, 4);
                        // Call the relevant method for buying a house
                        processInput("buy -house");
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
                e.printStackTrace(); // Log the stack trace to the console
                display.showMessage("An error occurred: " + e.getMessage(), 1, 4);
            }


            screen.refresh(); // Refresh the screen
        }

    }


    private void processInput(String input) throws IOException {
        Command command = commands.get(input);

        if (command != null) {
            command.execute();           // Execute the command
            logger.logCommand(command);
        } else {
            display.showMessage("Invalid command. Try again.", 0, 2);
        }
    }
}

