package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Property;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PropertyTest {
    @Test
    void testGetPrice() {

        Property property = new Property("House", 100000, 1000);
        assertEquals(100000, property.getPrice());
    }

    @Test
    void testGetRent() {
        Property property = new Property("House", 100000, 1000);
        assertEquals(1000, property.getRent());
    }

    @Test
    void testGetName() {
        Property property = new Property("House", 100000, 1000);
        assertEquals("House", property.getName());
    }
}
