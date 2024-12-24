package ControllerTest.Cell_Manager;

import Controller.Cell_Manager.CellManager;
import Model.Cell_Manager.Cell;
import Model.Cell_Manager.CellFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CellManagerTest {

    @Mock
    private Cell mockCell;

    @Mock
    private CellFactory mockCellFactory;

    private CellManager cellManager;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cellManager = new CellManager();
        mockCell = mock(Cell.class);
        mockCellFactory = mock(CellFactory.class);
    }

    @Test
    void testGetCellReturnsDefaultCell() {
        // Act
        Cell result = cellManager.getCell();

        // Assert
        assertNotNull(result, "The default cell should not be null");
        assertEquals("", result.getDescription(), "The default cell description should be empty");
    }

    @Test
    void testInitCellsAddsCellsToDefaultCell() {
        // Arrange
        when(mockCellFactory.createCell(anyString(), anyString(), anyInt(), anyInt(), anyInt(), anyInt(), anyInt(), anyInt()))
                .thenReturn(mockCell);

        // Act
        cellManager.initCells();

        // Assert
        verify(mockCell, times(16)).addCell(any(Cell.class), isNull());
    }

    @Test
    void testInitCellsWithSpecificProperties() {
        // Arrange
        Cell startCell = mock(Cell.class);
        Cell propertyCell = mock(Cell.class);

        when(mockCellFactory.createCell(eq("Start"), eq("start"), eq(0), eq(0), eq(0), eq(0), eq(97), eq(44)))
                .thenReturn(startCell);
        when(mockCellFactory.createCell(eq("Property"), eq("Asprela"), eq(100), eq(10), eq(50), eq(30), eq(76), eq(41)))
                .thenReturn(propertyCell);

        cellManager.initCells();

        // Act & Assert
        verify(mockCell).addCell(eq(startCell), isNull());
        verify(mockCell).addCell(eq(propertyCell), isNull());
    }

    @Test
    void testInitCellsCreatesCorrectNumberOfCells() {
        // Arrange
        when(mockCellFactory.createCell(anyString(), anyString(), anyInt(), anyInt(), anyInt(), anyInt(), anyInt(), anyInt()))
                .thenReturn(mockCell);

        // Act
        cellManager.initCells();

        // Assert
        verify(mockCellFactory, times(16)).createCell(anyString(), anyString(), anyInt(), anyInt(), anyInt(), anyInt(), anyInt(), anyInt());
    }
}
