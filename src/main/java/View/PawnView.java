package View;

import Controller.Commands.PawnController;
import Model.Position;
import com.googlecode.lanterna.TextColor;
import java.util.List;

public class PawnView {
    protected TextColor.RGB color;
    protected int x,y;

    void drawPawn(int getPositionsPawnX, int getPositionsPawnY, TextColor.RGB color) {
        List<List<String>> drawingMatrix;
        //Position position = pawnController.move(steps, player);
    }
    void removePawn(int getPositionsPawn, int getPositionsPawnY) {
        List<List<String>> emptyMatrix;
    }


    void draw(PawnController pawnController, Position position){

    }
}
