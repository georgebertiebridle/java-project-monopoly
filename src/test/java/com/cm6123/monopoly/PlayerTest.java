package com.cm6123.monopoly;

import com.cm6123.monopoly.dice.Dice;
import com.cm6123.monopoly.game.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class PlayerTest {
    private Player player;

    @BeforeEach
    void setUp() {
        ArrayList<Player> players = new ArrayList<>();
        player = new Player("John", 0, new Board());
        players.add(player);
    }

    @Test
    void testAddMoney() {
        player.addMoney(200);
        assertEquals(1200, player.getMoney());
    }

    @Test
    void testDiceRoll() {
        int diceRoll = player.diceRoll();
        assertTrue(diceRoll >= 2 && diceRoll <= 12);
    }

    @Test
    void testMovePassesGo() {
        ArrayList<Player> players = new ArrayList<>();
        player = new Player("John", 0, new Board());
        players.add(player);
        player.setCurrentPosition(39);
        player.move(0, new Board(), players);
        assertEquals(1200, player.getMoney());
    }

    @Test
    public void testPurchaseProperty() {
        // Set up the board and players
        Board board = new Board();
        ArrayList<Player> players = new ArrayList<>();
        players.add(new Player("Player 1", 0, board));

        // Set up the initial positions
        players.get(0).setCurrentPosition(0);

        // Set up the input stream to simulate player input
        ByteArrayInputStream in = new ByteArrayInputStream("Yes\n".getBytes());
        System.setIn(in);

        // Keep rolling the dice until the player lands on a property and purchases it
        boolean propertyPurchased = false;
        while (!propertyPurchased) {
            Player player1 = players.get(0);
            boolean moveResult = player1.move(0, board, players);
            Square currentSquare = board.getCurrentSquare(player1);
            if (currentSquare instanceof Property) {
                Property currentProperty = (Property) currentSquare;
                assertEquals("Player 1", currentProperty.getOwner().getName()); // Ensure that the property has no owner yet
                propertyPurchased = true;
            }
        }
    }


//    @Test
//    public void testPayTax() {
//        // Set up the board and players
//        Board board = new Board();
//        ArrayList<Player> players = new ArrayList<>();
//        players.add(new Player("Player 1", 0, board));
//        players.add(new Player("Player 2", 0, board)); // Add another player
//
//        // Set up the input stream to simulate player input
//        ByteArrayInputStream in = new ByteArrayInputStream("\n".getBytes());
//        System.setIn(in);
//
//        // Move the players until a tax square is landed on
//        Player game = new Player();
//        Square currentSquare = board.getSquareAt(0);
//        while (!(currentSquare instanceof TaxOffice)) {
//            game.move(1, board, players);
//            currentSquare = board.getCurrentSquare(players.get(1));
//            if (currentSquare instanceof Property || currentSquare instanceof Trainstation) {
//                System.out.printf("Landed on %s, skipping...\n", currentSquare.getName());
//                continue;
//            }
//        }

//        // Pay the tax and check the player's balance
//        TaxOffice taxSquare = (TaxOffice) currentSquare;
//        int taxAmount = taxSquare.getTaxAmount();
//        int expectedBalance = 1000 - taxAmount;
//        game.payTax(taxSquare);
//        assertEquals(expectedBalance, players.get(1).getMoney());
//    }
//}

//    @Test
//    void testMovePayTax() {
//        Board board = new Board();
//        Square tax = board.getSquare(4);
//        ((TaxOffice) tax).setAmount(200);
//        int playerMoney = player.getMoney();
//        player.move(0, board, null);
//        assertEquals(playerMoney - 200, player.getMoney());
//    }}
}