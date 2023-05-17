package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Trainstation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrainstationTest {
    @Test
    void testGetPrice() {
        Trainstation trainstation = new Trainstation("Paddington", 500000, 5000);
        assertEquals(500000, trainstation.getPrice());
    }

    @Test
    void testGetRent() {
        Trainstation trainstation = new Trainstation("Paddington", 500000, 5000);
        assertEquals(10, trainstation.getRent());
    }

    @Test
    void testSetName() {
        Trainstation trainstation = new Trainstation("Paddington", 500000, 5000);
        assertEquals("Paddington", trainstation.getName());
    }
}

