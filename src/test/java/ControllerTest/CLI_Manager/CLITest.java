package ControllerTest.CLI_Manager;

import Controller.CLI_Manager.CLI;
import Controller.CLI_Manager.Command;
import Controller.Cell_Manager.CellManager;
import Controller.DynamicViewController;
import Model.Cell_Manager.*;
import Model.Player.Player;
import View.DisplayView.Display;
import com.googlecode.lanterna.screen.Screen;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.IOException;
import java.util.Map;

import static org.mockito.Mockito.*;

class CLITest {

    @Mock
    private Display displayMock;

    @Mock
    private Screen screenMock;

    @Mock
    private CellManager cellManagerMock;

    @Mock
    private DynamicViewController dynamicViewControllerMock;

    @Mock
    private Player playerMock;

    @Mock
    private Cell cellMock;

    private CLI cli;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        cli = new CLI(playerMock, displayMock, screenMock, cellManagerMock, dynamicViewControllerMock);
    }


    @Test
    void testRunWithInvalidCommand() throws IOException {
        // Arrange
        when(displayMock.getInput(screenMock)).thenReturn("invalid-command");

        // Act
        cli.run();

        // Assert
        verify(displayMock).showMessage(contains("Unknown command"), eq(1), eq(18));
    }

    @Test
    void testTurnEndWithoutDiceRoll() throws IOException {
        // Arrange
        when(displayMock.getInput(screenMock)).thenReturn("turn -end");

        // Act
        cli.run();

        // Assert
        verify(displayMock).showMessage(contains("You need to roll dice first"), eq(1), eq(18));
    }


}
