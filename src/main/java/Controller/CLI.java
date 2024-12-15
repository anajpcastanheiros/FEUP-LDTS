package Controller;
import Controller.Commands.*;
import Model.Player;
import View.Display;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class CLI {
    private final CommandLogger logger; // = new CommandLogger()
    //CommandLogger logger"[i]" = new CommandLogger();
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
                        display.showMessage("Exiting the game...", 1, 17);
                        return;

                    case "buy -property":
                        //if (rolledDice)
                        processInput("buy -property");
                        break;

                    case "roll":
                        processInput("roll");
                        //Turncontroller.diceRolled = True;
                        break;

                    case "buy -house":
                        processInput("buy -house");
                        break;

                    case "player -state":
                        processInput("player -state");
                        break;

                    case "commands":
                        display.showMessage("Commands:", 1, 17);
                        display.showMessage("buy -property              buys current ", 1, 18);
                        display.showMessage("                           property",1,19);
                        display.showMessage("roll                       rolls the dice", 1, 20);
                        display.showMessage("buy -house<n>, <name>      buys n houses", 1, 21);
                        display.showMessage("                           for the selected ",1,22);
                        display.showMessage("                           property", 1,23);
                        display.showMessage("quit                       quits game", 1, 24);
                        break;

                    default:
                        display.showMessage("Unknown command: " + command, 1, 17);
                        break;
                }
            } catch (Exception e) {
                display.showMessage("An error occurred: " + e.getMessage(), 1, 17);
            }


            screen.refresh(); // Refresh the screen
        }

    }


    private void processInput(String input) throws InterruptedException, IOException {
        Command command = commands.get(input);

        if (command != null) {
            command.execute();           // Execute the command
            logger.logCommand(command);
            display.showMessage(command.getDescription(), 1, 17);
        } else {
            display.showMessage("Invalid command. Try again.", 1, 17);
        }
    }
}
