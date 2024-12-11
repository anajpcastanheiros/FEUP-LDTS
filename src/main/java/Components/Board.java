package Components;

import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.TerminalPosition;
import java.io.IOException;
import java.util.List;

public class Board {
    private List<String> lines;

    public Board(List<String> lines) {
        this.lines = lines;
    }

    // Method to draw the board with color
    public void drawBoardWithColor(TextGraphics graphics) throws IOException {
        int y = 0;

        // Loop through each line in the board file
        for (String line : lines) {
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);

                // Set foreground color based on the character
                if (c == 'H') {
                    graphics.setForegroundColor(TextColor.ANSI.RED);  // Red color for 'H'
                } else if (c == 'O') {
                    graphics.setForegroundColor(TextColor.ANSI.GREEN);  // Green color for 'O'
                } else {
                    graphics.setForegroundColor(TextColor.ANSI.WHITE);  // Default color
                }

                // Draw the character with the current color
                graphics.putString(x, y, String.valueOf(c));
            }
            y++; // Move to the next line
        }
        //graphics.screen.refresh(); // Refresh the screen to apply the changes
    }

    // Method to update the board content based on user input
    /*
    public void editBoardContent(TextGraphics graphics) throws IOException, InterruptedException {
        int currentLine = 0;
        int currentChar = 0;

        graphics.setCursorPosition(new TerminalPosition(currentChar, currentLine));

        while (true) {
            KeyStroke key = graphics.getScreen().readInput();

            if (key.getKeyType() == KeyType.Enter) {
                currentLine++;
                currentChar = 0;
                if (currentLine >= lines.size()) {
                    break;
                }
            } else if (key.getKeyType() == KeyType.Backspace) {
                // Handle backspace: delete character
                if (currentChar > 0) {
                    String line = lines.get(currentLine);
                    lines.set(currentLine, line.substring(0, currentChar - 1) + line.substring(currentChar));
                    currentChar--;
                    graphics.setCursorPosition(new TerminalPosition(currentChar, currentLine));
                    graphics.setCharacter(new TerminalPosition(currentChar, currentLine), new TextCharacter(' '));
                }
            } else if (key.getCharacter() != null) {
                String line = lines.get(currentLine);
                lines.set(currentLine, line.substring(0, currentChar) + key.getCharacter() + line.substring(currentChar + 1));
                graphics.setCursorPosition(new TerminalPosition(currentChar, currentLine));
                graphics.setCharacter(new TerminalPosition(currentChar, currentLine), new TextCharacter(key.getCharacter()));
                currentChar++;
            }
            graphics.getScreen().refresh();
        }
    }

     */
}