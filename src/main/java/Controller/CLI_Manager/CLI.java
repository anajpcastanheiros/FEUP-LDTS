package Controller.CLI_Manager;
import Controller.Cell_Manager.CellManager;
import Model.Cell_Manager.Cell;
import Model.Cell_Manager.GoToJail;
import Model.Cell_Manager.Property;
import Model.Player.Player;
import View.DisplayView.Display;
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
    private int consecutiveRolls = 0;
    private boolean canBuy;

    private CellManager cellCTRL;

    public CLI(Player player, Display display, Screen screen, CellManager cellCTRL) {
        this.display = display;
        this.screen = screen;
        this.player = player;

        this.cellCTRL = cellCTRL;

        //Initialize all the commands
        this.commands = new HashMap<>();
        commands.put("buy -property", new BuyPropertyCommand(player, cellCTRL.getCell()));
        commands.put("roll", new RollDiceCommand(player));
        commands.put("buy -house", new BuyHouseCommand(player, cellCTRL.getCell()));
        commands.put("player -state", new GetPlayerStateCommand(player));
        commands.put("GoJail", new GoJailCommand(player, cellCTRL.getCell()));
    }

    void handleOnCell() throws IOException, InterruptedException {
        Cell cell = cellCTRL.getCell();
        int index = player.position_index;
        Cell key = cell.getKey(index);
        if (cell.getCells().get(key) != null){
            //call command pay rent on current player
            //cell.getCells().get(key).deposit <--- isto é chamado dentro desse command
        }
        if (cell.getKey(player.position_index - 1) instanceof GoToJail) {
            processInput("GoJail");
        } else {
            canBuy = true;
        }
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
                        /*if (diceRolled && canBuy) {
                            processInput("buy -property");
                        } else {
                            display.showMessage("You need to roll the dice before you can buy a property", 1, 18);
                        }

                         */
                        processInput("buy -property");
                        break;

                    case "roll":
                        if (/*!diceRolled*/true){ processInput("roll"); diceRolled = true;}
                        else if (consecutiveRolls < 3 && player.getState()){processInput("roll"); consecutiveRolls++;}
                        else if (consecutiveRolls == 3) {display.showMessage("You already rolled the dice 3 times", 1, 18);}
                        else { display.showMessage("You already rolled the dice", 1, 18);}
                        handleOnCell();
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
