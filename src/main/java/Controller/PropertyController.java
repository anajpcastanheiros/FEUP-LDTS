package Controller;

import Model.Cell_Manager.Property;
import Model.House;

public class PropertyController {
    Property property;

    // calcRent()

    public static void acquireHouse(Property property) {
        int houses = property.getHouseNumber() +1;
        property.setHouseNumber(houses);
        House house = new House(property.x, property.y);
    }
}
