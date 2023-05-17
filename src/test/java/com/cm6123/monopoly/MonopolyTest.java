package com.cm6123.monopoly;

import com.cm6123.monopoly.game.Board;
import com.cm6123.monopoly.game.Monopoly;
import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.Players;
import org.junit.jupiter.api.Test;
import org.mockito.stubbing.OngoingStubbing;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.internal.verification.VerificationModeFactory.times;

public class MonopolyTest {

    @Test
    public void testPlayerCreation() {
        // Set the input for testing
        String input = "Player1\nPlayer2\nPlayer3\n";
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);

        // Create a mock Board object for testing
        Board board = new Board();

        // Create a Players object and invoke createPlayers method
        Players playersObj = new Players();
        playersObj.createPlayers(3);

        // Get the players from the Players object
        ArrayList<String> players = playersObj.getPlayers();
        System.out.println(players);
        // Perform assertions to verify player creation
        assertEquals(3, players.size());
        assertTrue(players.contains("Player1"));
        assertTrue(players.contains("Player2"));
        assertTrue(players.contains("Player3"));
    }
    @Test
    public void testPlayerTurnForTwoPlayers() {
        // Create mock objects
        Board board = mock(Board.class);
        Players playersObj = mock(Players.class);

        // Set up mock behavior
        when(playersObj.getAmountPlaying()).thenReturn(2);
        when(playersObj.getPlayers()).thenReturn(new ArrayList<>(List.of("Player 1", "Player 2")));

        // Create Monopoly instance with mock playersObj
        Monopoly monopoly = new Monopoly(playersObj);

        // Simulate user input using a mock Scanner object
        String input = "stop playing";
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        Scanner mockScanner = new Scanner(inputStream);

        // Set the mock Scanner as the System.in
        System.setIn(inputStream);

        // Call playerTurn method
        String result = monopoly.playerTurn(board);

        // Verify the behavior and assertions
        verify(playersObj).createPlayers(2);
        verify(board, times(2)); // Verify board method calls

        // Assert expected result
        assertEquals("Balance 0", result);
    }
 }


