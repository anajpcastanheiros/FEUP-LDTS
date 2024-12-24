package ControllerTest.CLI_Manager;

import Controller.CLI_Manager.Command;
import Controller.CLI_Manager.CommandLogger;
import View.DisplayView.Display;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CommandLoggerTest {

    private CommandLogger commandLogger;

    @BeforeEach
    void setUp() {
        commandLogger = new CommandLogger();
    }

    @Test
    void testDisplayLogEmptyLog() throws IOException {
        Display mockDisplay = mock(Display.class);

        commandLogger.displayLog(mockDisplay, 5, 10);

        verifyNoInteractions(mockDisplay);
    }
}