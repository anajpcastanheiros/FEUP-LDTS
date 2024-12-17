package Controller;

import Model.Cell;
import Model.CellFactory;

public class CellManager {
    Cell cell = new Cell() {
        @Override
        public String getDescription() {
            return "";
        }
    };

    public Cell getCell() {
        return cell;
    }

    public void initCells (){
        CellFactory factory = new CellFactory();
        cell.addCell(factory.createCell("Start", "start", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Asprela", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Antas", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Sra. da Hora", 0, 0, 0), null);
        cell.addCell(factory.createCell("Jail", "jail", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Massarelos", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Campanhã", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Cedofeita", 0, 0, 0), null);
        cell.addCell(factory.createCell("ParkingSpot", "parking", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Cordoaria", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Clérigos", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Boavista", 0, 0, 0), null);
        cell.addCell(factory.createCell("GoToJail", "gojail", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Boavista", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Leça da Palmeira", 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Viana do Castelo", 0, 0, 0), null);

    }
}
