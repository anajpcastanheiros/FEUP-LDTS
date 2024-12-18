package Controller;

import Model.Cell_Manager.Property;

public class PropertyController {
    Property property;

    // calcRent()

    void acquireHouse(Property property) {
        int houses = property.getHouseNumber() +1;
        property.setHouseNumber(houses);
    }
}
