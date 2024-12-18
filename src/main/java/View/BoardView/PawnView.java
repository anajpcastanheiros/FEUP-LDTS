package View.BoardView;

import Model.Position;
import com.googlecode.lanterna.TextColor;

import java.io.IOException;
import java.util.List;

public class PawnView {
    protected TextColor color;
    private final Board board;

    public PawnView(Board board, TextColor color) {
        this.board = board;
        this.color = color;
    }

    public void removePawn(Position position) throws IOException {
        List<String> emptyMatrix = List.of("HHH", "HHH", "HHH");
        for (int i=0; i<emptyMatrix.size(); i++){
            board.showMessage(emptyMatrix.get(i), position.getX(), position.getY() + i, TextColor.ANSI.RED);
            //System.out.println("Showed Pawn");
        }
    }

    public void draw(Position position) throws IOException {
        List<String> drawingMatrix = List.of(" O ", "/|\\", "/ \\");

        for (int i=0; i<drawingMatrix.size(); i++){
            board.showMessage(drawingMatrix.get(i), position.getX(), position.getY()+i, color);
        }
        System.out.println("Drawing pawn at: (" + position.getX() + ", " + position.getY() + "color:"+ color+")");
    }
}
