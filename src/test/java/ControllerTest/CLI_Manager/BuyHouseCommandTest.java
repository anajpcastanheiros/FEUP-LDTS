package ControllerTest.CLI_Manager;

import Controller.CLI_Manager.BuyHouseCommand;
import Model.Cell_Manager.Cell;
import Model.Cell_Manager.Property;
import Model.Player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class BuyHouseCommandTest {

    @Mock
    private Player playerMock;

    @Mock
    private Cell cellMock;

    @Mock
    private Property propertyMock;

    private BuyHouseCommand buyHouseCommand;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        buyHouseCommand = new BuyHouseCommand(playerMock, cellMock);
    }

    @Test
    void testExecuteSuccess() throws IOException {
        // Arrange
        when(cellMock.getKey(anyInt())).thenReturn(propertyMock);
        when(propertyMock.getHouseNumber()).thenReturn(4);

        // Act
        buyHouseCommand.execute();

        // Assert
        verify(playerMock).buyHouse(propertyMock);
        assertEquals("House purchased successfully!", buyHouseCommand.getDescription());
    }

    @Test
    void testExecuteFailureMaxHouses() throws IOException {
        // Arrange
        when(cellMock.getKey(anyInt())).thenReturn(propertyMock);
        when(propertyMock.getHouseNumber()).thenReturn(5);

        // Act
        buyHouseCommand.execute();

        // Assert
        verify(playerMock, never()).buyHouse(propertyMock);
        assertEquals("Failed to purchase house.", buyHouseCommand.getDescription());
    }

    @Test
    void testExecuteFailureNotProperty() throws IOException {
        // Arrange
        when(cellMock.getKey(anyInt())).thenReturn(null);

        // Act
        buyHouseCommand.execute();

        // Assert
        verify(playerMock, never()).buyHouse(any(Property.class));
        assertEquals("Failed to purchase house.", buyHouseCommand.getDescription());
    }
}
