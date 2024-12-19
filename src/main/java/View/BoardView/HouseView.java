package View.BoardView;

import Model.Position;

import java.io.IOException;
import java.util.List;

public class HouseView {

    public static void showHouse(Position position) throws IOException {
        List<String> emptyMatrix = List.of("/^\\", "|_|");
    }

    public static void showHotel(Position position) throws IOException {
        List<String> emptyMatrix = List.of("/H\\", "|_|");
    }

    public static void removeHouse(Position position) throws IOException {
        List<String> emptyMatrix = List.of("HHH", "HHH");
    }
}
