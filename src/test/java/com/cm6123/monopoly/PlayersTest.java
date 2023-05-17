package com.cm6123.monopoly;

import com.cm6123.monopoly.game.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class PlayersTest {

    @Test
    public void testGetAmountPlayingFor2() {
        Players players = new Players();
        InputStream input = new ByteArrayInputStream("2".getBytes());
        System.setIn(input); // Set the System.in to the input stream
        int result = players.getAmountPlaying();
        assertEquals(2, result);
    }

    @Test
    public void testGetAmountPlayingFor3() {
        Players players = new Players();
        InputStream input = new ByteArrayInputStream("3".getBytes());
        System.setIn(input); // Set the System.in to the input stream
        int result = players.getAmountPlaying();
        assertEquals(3, result);
    }

    @Test
    public void testGetAmountPlayingFor4() {
        Players players = new Players();
        InputStream input = new ByteArrayInputStream("4".getBytes());
        System.setIn(input); // Set the System.in to the input stream
        int result = players.getAmountPlaying();
        assertEquals(4, result);
    }

    @Test
    public void testGetAmountPlayingFor5() {
        Players players = new Players();
        InputStream input = new ByteArrayInputStream("5".getBytes());
        System.setIn(input); // Set the System.in to the input stream
        int result = players.getAmountPlaying();
        assertEquals(5, result);
    }

    @Test
    public void testGetAmountPlayingFor6() {
        Players players = new Players();
        InputStream input = new ByteArrayInputStream("6".getBytes());
        System.setIn(input); // Set the System.in to the input stream
        int result = players.getAmountPlaying();
        assertEquals(6, result);
    }

    @Test
    public void testGetAmountPlayingFor7() {
        Players players = new Players();
        InputStream input = new ByteArrayInputStream("7".getBytes());
        System.setIn(input); // Set the System.in to the input stream
        int result = players.getAmountPlaying();
        assertEquals(7, result);
    }

    @Test
    public void testCreatePlayers() {
        Players players = new Players();
        int amountPlaying = 3;
        String input = "George\nBertie\nJohn\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        players.createPlayers(amountPlaying);
        ArrayList<String> expectedPlayers = new ArrayList<>(Arrays.asList("George", "Bertie", "John"));
        Assertions.assertEquals(expectedPlayers, players.getPlayers());
    }
}

