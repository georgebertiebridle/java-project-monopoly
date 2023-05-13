package com.cm6123.monopoly;

import com.cm6123.monopoly.game.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class BoardChecks{
    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Test
    void testCreateSquare() {
        Square square1 = board.createSquare(0);
        assertEquals(square1.getName(), "GO");
        Square square2 = board.createSquare(3);
        assertEquals(square2.getName(), "Old Kent Road");
        Square square3 = board.createSquare(6);
        assertTrue(square3 instanceof Trainstation);
        Square square4 = board.createSquare(15);
        assertEquals(square4.getName(), "a ROAD");
    }

    @Test
    void testGetSquareAt() {
        Square square1 = board.getSquareAt(0);
        assertEquals(square1.getName(), "GO");
        Square square2 = board.getSquareAt(7);
        assertEquals(square2.getName(), "a ROAD");
        Square square3 = board.getSquareAt(11);
        assertTrue(square3 instanceof Trainstation);
        Square square4 = board.getSquareAt(15);
        assertEquals(square4.getName(), "a ROAD");
        Square square5 = board.getSquareAt(6);
        assertEquals(square5.getName(), "Paddington");
        Square square6 = board.getSquareAt(10);
        assertEquals(square6.getName(), "Tax Office");
    }

    @Test
    void testGetCurrentSquare() {
        Player player = new Player();
        player.setCurrentPosition(2);
        Square currentSquare = board.getCurrentSquare(player);
        assertEquals(currentSquare.getName(), "a ROAD");
        player.setCurrentPosition(8);
        currentSquare = board.getCurrentSquare(player);
        assertEquals(currentSquare.getName(), "The Strand");
        player.setCurrentPosition(12);
        currentSquare = board.getCurrentSquare(player);
        assertEquals(currentSquare.getName(), "Leicester Square");
    }

//    @Test
//    void testGetTax(){
//        ArrayList<Player> players = new ArrayList<>();
//        Player player = new Player("John", 0, new Board());
//        players.add(player);
//        player.setCurrentPosition(10);
//        player.payTax((TaxOffice) board.getCurrentSquare(player));
//        assertEquals("900", player.getMoney());
//
//    }

}