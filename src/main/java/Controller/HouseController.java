package Controller;

import Model.House;
import Model.Position;
import View.BoardView.Board;
import View.BoardView.HouseView;

import java.io.IOException;

public class HouseController {
    private static Board board;
    static HouseView view;


    HouseController(Board board){
        HouseController.board = board;
    }

    public static void showHouse(int num, House house, int x) throws IOException {
        System.out.println("num: " + num);
        view = new HouseView(board);
        if (num < 5){
            if (num == 1) {house.setX(x - 9);}
            else if (num == 2) {house.setX(x - 5);}
            else if (num == 3) {house.setX(x - 1);}
            else if (num == 4) {house.setX(x + 3);}
            Position pos = new Position(house.getX(), house.getY());
            HouseView.showHouse(pos);
        } else {
            house.setX(x + 7);
            System.out.println("Drawed house at position: " + house.getX() + " " +house.getY());
            Position pos = new Position(house.getX(), house.getY());
            HouseView.showHotel(pos);
        }
    }

}