package ControllerTest;

import Controller.PropertyController;
import Model.Cell_Manager.Property;
import Model.House;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.mockito.Mockito.*;

class PropertyControllerTest {

    @Test
    void testAcquireHouse() throws IOException {
        Property mockProperty = mock(Property.class);
        House mockHouse = mock(House.class);

        when(mockProperty.getHouseNumber()).thenReturn(3);
        when(mockProperty.getRent()).thenReturn(1000);
        when(mockProperty.getHouseRent()).thenReturn(200);

        PropertyController.acquireHouse(mockProperty);

        verify(mockProperty).getHouseNumber();
        verify(mockProperty).setHouseNumber(4);
        verify(mockHouse).showHouse(4);

        verify(mockProperty).getRent();
        verify(mockProperty).getHouseRent();
        verify(mockProperty).setRent(1800);
    }

    @Test
    void testAcquireHouseWithMaxHouses() throws IOException {
        Property mockProperty = mock(Property.class);
        House mockHouse = mock(House.class);

        when(mockProperty.getHouseNumber()).thenReturn(4);
        when(mockProperty.getRent()).thenReturn(1200);
        when(mockProperty.getHouseRent()).thenReturn(300);

        PropertyController.acquireHouse(mockProperty);

        verify(mockProperty).getHouseNumber();
        verify(mockProperty).setHouseNumber(5);
        verify(mockHouse).showHouse(5);

        verify(mockProperty).getRent();
        verify(mockProperty).getHouseRent();
        verify(mockProperty).setRent(3000);
    }
}