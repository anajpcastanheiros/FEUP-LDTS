package ControllerTest.CLI_Manager;

import Controller.CLI_Manager.GetStartMoneyCommand;
import Model.Cell_Manager.Start;
import Model.Player.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class GetStartMoneyCommandTest {

    private Player mockPlayer;
    private Start mockStart;
    private GetStartMoneyCommand command;

    @BeforeEach
    public void setUp() {
        mockPlayer = mock(Player.class);
        mockStart = mock(Start.class);

        // Set up a mock return value for start.getMoney()
        when(mockStart.getMoney()).thenReturn(200); // Assuming START gives 200 as money
        command = new GetStartMoneyCommand(mockPlayer, mockStart);
    }

    @Test
    public void testExecute() {
        // Act
        command.execute();

        // Assert
        verify(mockPlayer).deposit(200); // Ensure deposit is called with the correct amount
        verify(mockStart, times(1)).getMoney(); // Ensure start.getMoney() is called exactly once
    }

    @Test
    public void testGetDescription() {
        // Act
        String description = command.getDescription();

        // Assert
        assertEquals("You passed START and received: 200", description);
    }
}