package Controller;

import Controller.Cell_Manager.CellManager;
import Model.MenuModel;
import View.BoardView.Board;
import View.DisplayView.Display;
import View.InitializerView;
import View.MenuView;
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

    private final Screen screen;
    private final InitializerView view;

    private final TurnController turnCTRL;
    private final CellManager cellCTRL;

    public Game() throws IOException {
        // Initialize the screen
        DefaultTerminalFactory terminalFactory = new DefaultTerminalFactory();
        terminalFactory.setInitialTerminalSize(new TerminalSize(BOARD_WIDTH + CLI_WIDTH, HEIGHT)); // Adjust size
        Terminal terminal = terminalFactory.createTerminal();
        screen = new TerminalScreen(terminal);
        screen.startScreen();

        // Initialize Board
        List<String> lines = Files.readAllLines(Paths.get(FILE_PATH));
        Board board = new Board(lines, screen, BOARD_WIDTH, HEIGHT);

        // Initialize Display
        Display display = new Display(screen, BOARD_WIDTH + 1, 0, CLI_WIDTH - 2, HEIGHT - 2);

        // Initialize View
        view = new InitializerView(display, board, screen);

        // Initialize the singleton classes
        cellCTRL = new CellManager();
        DiceController diceCTRL = new DiceController(display);
        PropertyController propCTRL = new PropertyController();
        PawnController pawnCTRL = new PawnController(board, HEIGHT, BOARD_WIDTH);
        HouseController houseCTRL = new HouseController(board);
        DynamicViewController dynaCTRL = new DynamicViewController(display, screen);

        turnCTRL = new TurnController(display, screen, cellCTRL, dynaCTRL);
    }



    public void run() {
        try {
            // Run the menu
            MenuModel menuModel = new MenuModel();
            MenuView menuView = new MenuView(screen);
            MenuController menuController = new MenuController(menuModel, menuView, screen);
            menuController.runMenu();

            // Start the game after the menu
            view.draw();
            cellCTRL.initCells();
            turnCTRL.run();
            screen.refresh();
        } catch (IOException e) {
            System.out.println(e.getMessage());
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
            System.out.println(e.getMessage());
        }
    }
}
