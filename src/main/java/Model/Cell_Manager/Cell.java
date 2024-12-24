package Model.Cell_Manager;

import Model.Player.Player;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public abstract class Cell {
    LinkedHashMap<Cell, Player> cells;

    // Constructor to initialize the Map
    public Cell() {
        cells = new LinkedHashMap<>();
    }

    // Add a cell with an associated player
    public void addCell(Cell cell, Player player) {
        cells.put(cell, player);
    }

    // Getter for cells
    public Map<Cell, Player> getCells() {
        return cells;
    }

    public Cell getKey(int index) {
        return new ArrayList<>(cells.keySet()).get(index);
    }

    // Abstract method for description
    public abstract String getDescription();
}
