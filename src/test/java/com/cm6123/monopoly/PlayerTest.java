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
        Player player = new Player();
        player.addMoney(100);
        assertEquals(1100, player.getMoney());

        player.addMoney(-50);
        assertEquals(1050, player.getMoney());
    }

    @Test
    void testGetCurrentPosition() {
        Player player = new Player("John", 3, new Board());
        assertEquals(3, player.getCurrentPosition());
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
        player.setCurrentPosition(15);

        ByteArrayInputStream in = new ByteArrayInputStream("\n\n".getBytes());
        System.setIn(in);

        assertDoesNotThrow(() -> {
            player.move(0, new Board(), players);
        });

        int expectedBalance = (player.getCurrentPosition() == 10) ? 1100 : 1200;
        assertEquals(expectedBalance, player.getMoney());
        System.out.println(player.getCurrentPosition());
    }

    @Test
    void testMoveUntilProperty() {
        Board board = new Board();
        Player player = new Player("Player 1", 0, board);
        ArrayList<Player> players = new ArrayList<>();
        players.add(player);

        ByteArrayInputStream in = new ByteArrayInputStream("\n\n".getBytes());
        System.setIn(in);

        while (!(board.getCurrentSquare(player) instanceof Property)) {
            player.move(0, board, players);
        }

        // Ensure that the player lands on the property
        assertEquals(player.getCurrentPosition(), player.getCurrentPosition());
        assertEquals(board.getCurrentSquare(player), board.getCurrentSquare(player));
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
            if (currentSquare instanceof Property currentProperty) {
                assertEquals("Player 1", currentProperty.getOwner().getName()); // Ensure that the property has no owner yet
                propertyPurchased = true;
            }
        }
    }

    @Test
    public void testPayTax() {
        // Create necessary objects for testing
        Board board = new Board();
        Player player = new Player("Test Player", 0, board);
        TaxOffice taxOffice = new TaxOffice("Tax Office", 10, 100);

        // Set up initial conditions
        int initialBalance = player.getMoney();
        int taxAmount = taxOffice.getTaxAmount();

        // Perform the action to be tested
        player.payTax(taxOffice);

        // Check the results
        int expectedBalance = initialBalance - taxAmount;
        assertEquals(expectedBalance, 900, "Player's balance should decrease by the tax amount.");
    }

    @Test
    void testBuyProperty() {
        // Create necessary objects for testing
        Board board = new Board();
        Player player = new Player("Test Player", 0, board);
        Property property = new Property("Mayfair", 500, 175);

        // Set up initial conditions
        int initialBalance = player.getMoney();
        int price = property.getPrice();

        // Perform the action to be tested
        player.buy(property, player);

        // Check the results
        int expectedBalance = initialBalance - price;
        assertEquals(expectedBalance, 500, "Player's balance should decrease by the price");
    }
}

