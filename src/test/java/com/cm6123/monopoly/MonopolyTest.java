package com.cm6123.monopoly;

import com.cm6123.monopoly.game.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;

import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MonopolyTest {

    @Test
    void testPlayerTurn_OnePlayerRemaining() {
        Board board = new Board();
        Monopoly game = new Monopoly();

        // Set up players
        Players playersObj = new Players();
        playersObj.createPlayers(2);
        ArrayList<String> playersList = playersObj.getPlayers();

        // Set up initial player state
        Player player = new Player(playersList.get(0), 0, board);
        player.getMoney();
        ArrayList<Player> players = new ArrayList<>();
        players.add(player);

        // Mock user input for the turn
        ByteArrayInputStream in = new ByteArrayInputStream("George\n\n".getBytes());
        System.setIn(in);

        // Simulate player's turn
        String result = game.playerTurn(board);

        // Assert the expected outcome
        assertEquals("Balance 1000", result);
        assertEquals(1000, player.getMoney());
    }
}
//    @Test
//    public void testPlayerTurn() {
//        // Test case where player chooses to stop playing
//        Board board = new Board();
//        Monopoly game = new Monopoly();
//
//        // Test case where two players play a full round each
//        board = new Board();
//        game = new Monopoly();
//        String expectedResult = "Balance 1000";
//        ByteArrayInputStream in = new ByteArrayInputStream("2\nplayer1\nplayer2\n\n\n".getBytes()); // simulate input for two players
//        System.setIn(in);
//        assertEquals(expectedResult, game.playerTurn(board));
//
//        // Test case where three players play one round each, with one player choosing to stop playing
//        board = new Board();
//        game = new Monopoly();
//        expectedResult = "Balance 1000";
//        in = new ByteArrayInputStream("3\nplayer1\nplayer2\nplayer3\n\nstop playing\n\n\n".getBytes()); // simulate input for three players
//        System.setIn(in);
//        assertEquals(expectedResult, game.playerTurn(board));
//    }
//}



