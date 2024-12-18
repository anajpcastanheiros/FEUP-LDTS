package Controller.Cell_Manager;

import Model.Cell_Manager.Cell;
import Model.Cell_Manager.CellFactory;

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
        cell.addCell(factory.createCell("Start", "start", 0, 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Asprela", 100, 10, 50, 30), null);
        cell.addCell(factory.createCell("Property", "Antas", 120, 12, 60, 40), null);
        cell.addCell(factory.createCell("Property", "Sra. da Hora", 140, 14, 70, 50), null);
        cell.addCell(factory.createCell("Jail", "jail", 0, 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Massarelos", 160, 16, 80, 60), null);
        cell.addCell(factory.createCell("Property", "Campanhã", 180, 18, 90, 70), null);
        cell.addCell(factory.createCell("Property", "Cedofeita", 200, 20, 100, 80), null);
        cell.addCell(factory.createCell("ParkingSpot", "parking", 0, 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Cordoaria", 220, 22, 110, 90), null);
        cell.addCell(factory.createCell("Property", "Clérigos", 240, 24, 120, 100), null);
        cell.addCell(factory.createCell("Property", "Boavista", 260, 26, 130, 110), null);
        cell.addCell(factory.createCell("GoToJail", "gojail", 0, 0, 0, 0), null);
        cell.addCell(factory.createCell("Property", "Leça da Palmeira", 280, 28, 140, 120), null);
        cell.addCell(factory.createCell("Property", "Viana do Castelo", 300, 30, 150, 130), null);
    }

}