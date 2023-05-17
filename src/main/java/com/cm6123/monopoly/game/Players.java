package com.cm6123.monopoly.game;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * The Players class is responsible for creating and managing the list of players in the game.
 */
public class Players {
    /**
     * The number of players that will be playing the game.
     */
    private int amountPlaying = 0;
    /**
     * The list of player names.
     */
    private final ArrayList<String> players = new ArrayList<String>();
    /**
     * Prompts the user to enter the number of players and validates the input.
     * The number of players must be between 2 and 10.
     *
     * @return the number of players entered by the user
     */
    public int getAmountPlaying() {
        Scanner input = new Scanner(System.in);
        int amount = 0;
        boolean validInput = false;
        while (!validInput) {
            try {
                System.out.println("How many people are playing? [BETWEEN 2 - 10] ");
                amount = input.nextInt();
                if (amount >= 2 && amount <= 10) {
                    validInput = true;
                } else {
                    throw new IllegalArgumentException("Invalid number of players. Please enter a number between 2 and 10.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number between 2 and 10.");
                input.nextLine(); // clear scanner buffer
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        amountPlaying = amount;
        return amount;
    }

    /**
     * Creates a list of players based on the number of players entered by the user.
     *
     * @param amountPlaying the number of players playing the game.
     */
    public void createPlayers(final int amountPlaying) {
        Scanner input = new Scanner(System.in);
        for (int i = 1; i <= amountPlaying; i++) {
            System.out.println("\nPlayer " + i + ", please state your name: ");
            String name = input.nextLine();
            players.add(name);
        }
    }

    /**
     * Returns the list of players.
     *
     * @return the list of players.
     */
    public ArrayList<String> getPlayers() {
        return players;
    }

    public static void main(String[] args) {
        Players play = new Players();
        play.createPlayers(2);
    }
}
