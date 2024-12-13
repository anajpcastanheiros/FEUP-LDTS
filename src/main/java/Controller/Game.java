package Controller;

import Controller.Commands.CommandLogger;
import Model.Player;
import Model.Dice;
import View.Board;
import View.Display;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Game {
    private static final String FILE_PATH = "src/main/java/Assets/board.txt"; // Path to the board text file
    private static final int BOARD_WIDTH = 110; // Width of the board display
    private static final int CLI_WIDTH = 50; // Width of the CLI display
    private static final int HEIGHT = 53; // Height of the terminal

    private Screen screen;
    private Board board;
    private Display display;
    private CLI cli;
    private Dice dice;

    public Game() {
        try {
            // Initialize the screen
            DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
            terminalFactory.setInitialTerminalSize(new TerminalSize(BOARD_WIDTH + CLI_WIDTH, HEIGHT)); // Adjust size
            Terminal terminal = terminalFactory.createTerminal();
            screen = new TerminalScreen(terminal);
            screen.startScreen();

            // Load board content
            List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
            board = new Board(lines);

            // Initialize Display for CLI
            display = new Display(screen, BOARD_WIDTH + 1, 0, CLI_WIDTH - 2, HEIGHT - 2);
            dice = new Dice(display);
            // Initialize the CLI with relevant components
            Player player = new Player("Joe", dice); // Replace with your actual player initialization
            CommandLogger logger = new CommandLogger(); // Replace with your actual logger initialization
            cli = new CLI(player, logger, display, screen); // Pass the screen to the CLI

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void draw() throws IOException {
        screen.clear();
        board.drawBoardWithColor(screen.newTextGraphics());
        display.drawBorder(); // Draw the CLI border
        screen.refresh();
    }

    public void run() {
        try {
            draw(); // Initial board and CLI drawing
            // Delegate game logic to the CLI
            cli.run();
            screen.refresh();

        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            stopScreen();
        }
    }

    private void stopScreen() {
        try {
            if (screen != null) {
                screen.stopScreen();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
