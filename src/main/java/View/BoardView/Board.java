package View.BoardView;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;

import java.io.IOException;
import java.util.List;

public class Board {
    private List<String> lines;
    private Screen screen;

    private final int width;
    private final int height;
    public Board(List<String> lines, Screen screen, int width, int height) {
        this.lines = lines;
        this.screen = screen;
        this.width = width;
        this.height = height;
    }

    // Method to draw the board with color
    public void drawBoardWithColor(TextGraphics graphics) {
        int y = 0;

        for (String line : lines) {
            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);

                if (c == 'H') {
                    graphics.setForegroundColor(TextColor.ANSI.RED);
                } else if (c == 'O') {
                    graphics.setForegroundColor(TextColor.ANSI.GREEN);
                } else {
                    graphics.setForegroundColor(TextColor.ANSI.WHITE);
                }

                graphics.putString(x, y, String.valueOf(c));
            }
            y++;
        }
    }

    public void showMessage(String message, int relativeX, int relativeY) throws IOException {
        showMessage(message, relativeX, relativeY, TextColor.ANSI.WHITE);
    }

    public void showMessage(String message, int relativeX, int relativeY, TextColor color) throws IOException {
        TextGraphics textGraphics = screen.newTextGraphics();
        textGraphics.setForegroundColor(color); // Set text color

        if (relativeX >= 0 && relativeX < width - 2 && relativeY >= 0 && relativeY < height - 2) {
            int maxMessageLength = Math.min(width - 2 - relativeX, message.length());
            String trimmedMessage = message.substring(0, maxMessageLength);
            textGraphics.putString(1 + relativeX, 1 + relativeY, trimmedMessage);
        }
        screen.refresh();
    }
}