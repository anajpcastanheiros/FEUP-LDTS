package ModelTest;

import Model.Cell_Manager.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CellFactoryTest {

    @Test
    public void testCreateStartCell() {
        CellFactory cellFactory = new CellFactory();
        Cell cell = cellFactory.createCell("Start", null, 0, 0, 0, 0, 0, 0);

        assertNotNull(cell, "Cell should not be null");
        assertTrue(cell instanceof Start, "Cell should be an instance of Start");
    }

    @Test
    public void testCreateJailCell() {
        CellFactory cellFactory = new CellFactory();
        Cell cell = cellFactory.createCell("Jail", null, 0, 0, 0, 0, 0, 0);

        assertNotNull(cell, "Cell should not be null");
        assertTrue(cell instanceof Jail, "Cell should be an instance of Jail");
    }

    @Test
    public void testCreateGoToJailCell() {
        CellFactory cellFactory = new CellFactory();
        Cell cell = cellFactory.createCell("GoToJail", null, 0, 0, 0, 0, 0, 0);

        assertNotNull(cell, "Cell should not be null");
        assertTrue(cell instanceof GoToJail, "Cell should be an instance of GoToJail");
    }

    @Test
    public void testCreateParkingSpotCell() {
        CellFactory cellFactory = new CellFactory();
        Cell cell = cellFactory.createCell("ParkingSpot", null, 0, 0, 0, 0, 0, 0);

        assertNotNull(cell, "Cell should not be null");
        assertTrue(cell instanceof ParkingSpot, "Cell should be an instance of ParkingSpot");
    }

    @Test
    public void testCreatePropertyCell() {
        CellFactory cellFactory = new CellFactory();
        String propertyName = "Boardwalk";
        int price = 400;
        int rent = 50;
        int housePrice = 100;
        int hotelPrice = 200;
        int x = 10;
        int y = 20;

        Cell cell = cellFactory.createCell("Property", propertyName, price, rent, housePrice, hotelPrice, x, y);

        assertNotNull(cell, "Cell should not be null");
        assertTrue(cell instanceof Property, "Cell should be an instance of Property");

        Property property = (Property) cell;
        assertEquals(propertyName, property.getName(), "Property name should match");
        assertEquals(price, property.getPrice(), "Property price should match");
        assertEquals(rent, property.getRent(), "Property rent should match");
        assertEquals(housePrice, property.getHousePrice(), "Property house price should match");
        assertEquals(hotelPrice, property.getHotelPrice(), "Property hotel price should match");
        assertEquals(x, property.getX(), "Property x-coordinate should match");
        assertEquals(y, property.getY(), "Property y-coordinate should match");
    }

    @Test
    public void testCreateUnknownCellType() {
        CellFactory cellFactory = new CellFactory();

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            cellFactory.createCell("Unknown", null, 0, 0, 0, 0, 0, 0);
        });

        assertEquals("Unknown cell type: Unknown", exception.getMessage());
    }
}