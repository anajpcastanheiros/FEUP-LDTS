package ModelTest;

import Controller.HouseController;
import Model.House;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class HouseTest {
    private House house;

    @BeforeEach
    public void setUp() {
        house = new House(10, 20); // Initialize a House object before each test
    }

    @Test
    public void testGetX() {
        assertEquals(10, house.getX(), "X coordinate should be 10");
    }

    @Test
    public void testGetY() {
        assertEquals(20, house.getY(), "Y coordinate should be 20");
    }

    @Test
    public void testSetX() {
        house.setX(15);
        assertEquals(15, house.getX(), "X coordinate should be updated to 15");
    }

    @Test
    public void testSetY() {
        house.setY(25);
        assertEquals(25, house.getY(), "Y coordinate should be updated to 25");
    }

    @Test
    public void testShowHouse() throws IOException {
        // Mock the static method in HouseController
        HouseController mockController = mock(HouseController.class);

        // Use the showHouse method
        house.showHouse(3);

        // Verify the static method was called correctly
        verify(mockController).showHouse(3, house, 10);
    }
}