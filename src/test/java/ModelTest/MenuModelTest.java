package ModelTest;

import Model.MenuModel;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MenuModelTest {

    @Test
    public void testMenuOptionsInitialization() {
        // Arrange
        MenuModel menuModel = new MenuModel();

        // Act
        List<String> options = menuModel.getOptions();

        // Assert
        assertNotNull(options, "Options list should not be null");
        assertEquals(3, options.size(), "Options list should contain 3 items");

        assertEquals("1. Start Game", options.get(0), "First option should be '1. Start Game'");
        assertEquals("2. View Rules", options.get(1), "Second option should be '2. View Rules'");
        assertEquals("Press Q to Quit", options.get(2), "Third option should be 'Press Q to Quit'");
    }
}