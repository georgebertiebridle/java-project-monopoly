package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Board;
import com.cm6123.monopoly.game.Monopoly;
import com.cm6123.monopoly.game.Player;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

public class MonopolyTest {

    @Test
    void testPlayerTurn_OnePlayerRemaining() {
        Board board = new Board();
        Player player1 = new Player("Player 1", 0, board);
        ArrayList<Player> players = new ArrayList<>(Arrays.asList(player1));

        // Mock user input
        ByteArrayInputStream in = new ByteArrayInputStream("\n".getBytes());
        System.setIn(in);

        Monopoly game = new Monopoly();
        String result = game.playerTurn(board, players);

        // Ensure that the game ends with one player remaining
        assertEquals("Balance " + player1.getMoney(), result);
        assertEquals(1, players.size());
    }

    @Test
    void testPlayerTurn_stopPlaying() {
        Board board = new Board();
        Player player1 = new Player("Player 1", 0, board);
        Player player2 = new Player("Player 2", 0, board);
        ArrayList<Player> players = new ArrayList<>(Arrays.asList(player1, player2));

        // Mock user input to proceed after each dice roll
        ByteArrayInputStream in = new ByteArrayInputStream("\nstop playing\n".getBytes());
        System.setIn(in);

        // Create a custom player that always returns true from the move method
        Player customPlayer = new Player(player1.getName(), player1.getMoney(), board) {
            @Override
            public boolean move(int currentPlayerIndex, Board board, ArrayList<Player> players) {
                // Simulate rolling a 1 on the dice
                setCurrentPosition(getCurrentPosition() + 1);

                // Skip properties landed on
                return true;
            }
        };

        // Replace the original player with the custom player
        players.set(0, customPlayer);

        Monopoly game = new Monopoly();
        String result = game.playerTurn(board, players);

        assertEquals("Balance " + player1.getMoney(), result);
        assertEquals(2, players.size());
    }

}


