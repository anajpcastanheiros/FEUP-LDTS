package View;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

import java.io.IOException;
import java.util.List;

public class Board {
    private List<String> lines;

    public Board(List<String> lines) {
        this.lines = lines;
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
}