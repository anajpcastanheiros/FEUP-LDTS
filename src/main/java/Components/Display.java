package Components;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;

public class Display {
    private final Screen screen;
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public Display(Screen screen, int x, int y, int width, int height) {
        this.screen = screen;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public void drawBorder() throws IOException {
        TextGraphics textGraphics = screen.newTextGraphics();

        // Draw horizontal borders
        for (int i = x; i < x + width; i++) {
            textGraphics.putString(i, y, "_");
            textGraphics.putString(i, y + height - 1, "-");
        }

        // Draw vertical borders
        for (int i = y; i < y + height; i++) {
            textGraphics.putString(x, i, "|");
            textGraphics.putString(x + width - 1, i, "|");
        }

        // Draw corners
        textGraphics.putString(x, y, " ");
        textGraphics.putString(x + width - 1, y, " ");
        textGraphics.putString(x, y + height - 1, " ");
        textGraphics.putString(x + width - 1, y + height - 1, " ");
    }

    public void showMessage(String message, int relativeX, int relativeY) throws IOException {
        TextGraphics textGraphics = screen.newTextGraphics();

        // Ensure the message fits within the display region
        if (relativeX >= 0 && relativeX < width - 2 && relativeY >= 0 && relativeY < height - 2) {
            int maxMessageLength = Math.min(width - 2 - relativeX, message.length());
            String trimmedMessage = message.substring(0, maxMessageLength);
            textGraphics.putString(x + 1 + relativeX, y + 1 + relativeY, trimmedMessage);
        }
    }

    public String getInput(Screen screen) throws IOException {
        StringBuilder inputBuffer = new StringBuilder(); // Holds the user's input
        String commandsMessage = "Run 'commands' to list available commands";
        showMessage(commandsMessage, 1, 1); // Display commands immediately

        int inputRow = 2; // Row where input is displayed
        int inputColumnStart = 1; // Column where input starts
        int maxInputWidth = 50; // Assume maximum width for clearing input line

        while (true) {
            KeyStroke keyStroke = screen.readInput(); // Read key input

            if (keyStroke.getKeyType() == KeyType.Character) {
                // Append typed character to the buffer
                inputBuffer.append(keyStroke.getCharacter());
                showMessage("Input: " + inputBuffer.toString(), inputColumnStart, inputRow);
            } else if (keyStroke.getKeyType() == KeyType.Backspace) {
                // Remove the last character from the buffer and update display
                if (!inputBuffer.isEmpty()) {
                    inputBuffer.deleteCharAt(inputBuffer.length() - 1);
                    showMessage("Input: " + inputBuffer.toString() + " ", 1, 2);
                }
            } else if (keyStroke.getKeyType() == KeyType.Enter) {
                // Process the command
                String command = inputBuffer.toString().trim();
                inputBuffer.setLength(0); // Clear the buffer

                // Overwrite the input line to clear previous input
                showMessage(" ".repeat(maxInputWidth), inputColumnStart, inputRow);

                // Clear the execution message line (two rows below the input)
                for (int i = 0; i<15; i++){
                    showMessage(" ".repeat(maxInputWidth), inputColumnStart, inputRow + 2 + i);
                }

                // Redisplay the cleared input line
                showMessage("Input: ", inputColumnStart, inputRow);

                return command; // Pass the command back to the Game class
            }

        screen.refresh(); // Refresh the screen to update the display
        }
    }
}
