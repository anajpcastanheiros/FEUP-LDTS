package Controller;
import Controller.Commands.*;
import Model.Player;
import View.Display;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;


public class CLI {
    private final CommandLogger logger = new CommandLogger();
    private final Display display;
    private final Map<String, Command> commands;
    private final Screen screen;
    private final Player player;

    private boolean diceRolled = false;

    public CLI(Player player, Display display, Screen screen, CellManager cellCTRL) {
        this.display = display;
        this.screen = screen;
        this.player = player;

        //Initialize all the commands
        this.commands = new HashMap<>();
        commands.put("buy -property", new BuyPropertyCommand(player));
        commands.put("roll", new RollDiceCommand(player));
        commands.put("buy -house", new BuyHouseCommand(player));
        commands.put("player -state", new GetPlayerStateCommand(player));
    }

    public void run() throws IOException {

        display.showMessage("Turn: "+ player.getName(), 1, 18);

        while (true) {
            String command = display.getInput(screen);

            if (command == null) continue;
            try {
                switch (command.toLowerCase()) {
                    case "quit":
                        display.showMessage("Exiting the game...", 1, 18);
                        return;

                    case "turn -end":
                        diceRolled = false;
                        display.showMessage("Turn ended", 1, 18);
                        return;

                    case "turn -check":
                        display.showMessage("Turn: "+ player.getName(), 1, 18);
                        break;

                    case "buy -property":
                        if (diceRolled) {
                            processInput("buy -property");
                        } else {
                            display.showMessage("You need to roll the dice before you can buy a property", 1, 18);
                        }
                        break;

                    case "roll":
                        if (!diceRolled){ processInput("roll"); diceRolled = true;}
                        else { display.showMessage("You already rolled the dice", 1, 18);}
                        break;

                    case "buy -house":
                        if (diceRolled) {
                            processInput("buy -house");
                        } else {
                            display.showMessage("You need to roll the dice before you can buy a property", 1, 18);
                        }
                        break;

                    case "player -state":
                        processInput("player -state");
                        break;

                    case "commands":
                        display.showMessage("Commands:", 1, 18);
                        display.showMessage("buy -property              buys current ", 1, 19);
                        display.showMessage("                           property",1,20);
                        display.showMessage("roll                       rolls the dice", 1, 21);
                        display.showMessage("buy -house<n>, <name>      buys n houses", 1, 22);
                        display.showMessage("                           for the selected ",1,23);
                        display.showMessage("                           property", 1,24);
                        display.showMessage("quit                       quits game", 1, 25);
                        break;

                    case "player -log":
                        logger.displayLog(display, 1, 18);
                        break;

                    default:
                        display.showMessage("Unknown command: " + command, 1, 18);
                        break;
                }
            } catch (Exception e) {
                display.showMessage("An error occurred: " + e.getMessage(), 1, 18);
            }
            screen.refresh();
        }

    }


    private void processInput(String input) throws InterruptedException, IOException {
        Command command = commands.get(input);

        if (command != null) {
            command.execute();
            logger.logCommand(command);
            display.showMessage(command.getDescription(), 1, 18);
        } else {
            display.showMessage("Invalid command. Try again.", 1, 18);
        }
    }
}
