package Model;

// Factory class
class CellFactory {
    public static Cell createCell(String type) {
        switch (type) {
            case "Start":
                return new Start();
            case "Jail":
                return new Jail();
            case "GoToJail":
                return new GoToJail();
            case "ParkingSpot":
                return new ParkingSpot();
            default:
                throw new IllegalArgumentException("Unknown cell type: " + type);
        }
    }
}
