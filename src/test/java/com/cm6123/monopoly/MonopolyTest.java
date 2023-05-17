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

//        given the game has started

//        dummy data for the input when promted if they want to stop playing
        ByteArrayInputStream in = new ByteArrayInputStream("\nstop playing\n".getBytes());
        System.setIn(in);

//        when the player has rolled the dice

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

//        then the game will prompt the player if they want to stop playing

        Monopoly game = new Monopoly();
        String result = game.playerTurn(board, players);

        assertEquals("Balance " + player1.getMoney(), result);
        assertEquals(2, players.size());
    }

}


