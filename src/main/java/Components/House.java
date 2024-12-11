package Components;
import com.googlecode.lanterna.TextColor;
import java.util.List;

public class House extends Step{
    protected int x,y;
    protected float coeff;

    void drawHouse(int getPositionsPawnX, int getPositionsPawnY) {
        List<List<String>> drawingMatrix;
        //green
    }
    void removeHouse(int getPositionsPawn, int getPositionsPawnY) {
        List<List<String>> emptyMatrix;
    }

    void drawHotel(int getPositionsPawnX, int getPositionsPawnY) {
        List<List<String>> drawingMatrix;
        //red
    }
    void removeHotel(int getPositionsPawn, int getPositionsPawnY) {
        List<List<String>> emptyMatrix;
    }

    float calculateMortgage(float coeff){
        return mortgage*houses*coeff;
    }
}