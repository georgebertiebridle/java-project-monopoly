package com.cm6123.monopoly;

import com.cm6123.monopoly.game.*;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @Test
    public void testMove() {
        Player player = new Player();
        int startingPosition = player.getCurrentPosition();
        player.move(0, new Board()); // assuming player 0 is making the move
        assertTrue(player.getCurrentPosition() > startingPosition);
    }

    @Test
    public void testBuy() {
        Player player = new Player();
        int startingMoney = player.getMoney();
        Property property = new Property("Test Property", 100, 50);
        player.buy(property);
        assertEquals(startingMoney - property.getPrice(), player.getMoney());
    }

    @Test
    public void testGetName() {
        Board board = new Board();
        Player player = new Player("Test Player", 0, board);
        assertEquals("Test Player", player.getName());
    }

    @Test
//    fix this
    public void testPlayerMovesPastGO() {
        // set up initial conditions
        List<String> playersList = Arrays.asList("Player1", "Player2");
        Player testObject = new Player();
        int currentPlayerIndex = 0;

        // set current position less than 1 and roll dice so player moves past GO
        int currentPosition = -5;
        int rollDice = 8; // to make currentPosition 3 (since (-5 + 8 - 1) % 16 + 1 = 3)

        // execute the code
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        // call the method being tested
        testObject.move(currentPlayerIndex, new Board());
        // get the actual output
        String actualOutput = outContent.toString().trim();
        // verify the expected and actual output
        assertEquals("Player1 passed GO and collected $200", actualOutput);
        // verify the new position
        assertEquals(3, testObject.getCurrentPosition());
        // verify the new balance
        assertEquals(1700, testObject.getMoney());
    }

}
