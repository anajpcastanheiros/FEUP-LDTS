package Model.Cell_Manager;

public class CellFactory {
    public Cell createCell(String type, String name, int price, int rent, int housePrice, int hotelPrice, int x, int y) {
        return switch (type) {
            case "Start" -> new Start();
            case "Jail" -> new Jail();
            case "GoToJail" -> new GoToJail();
            case "ParkingSpot" -> new ParkingSpot();
            case "Property" -> new Property(name, price, rent, housePrice, hotelPrice, x, y);
            default -> throw new IllegalArgumentException("Unknown cell type: " + type);
        };
    }
}
