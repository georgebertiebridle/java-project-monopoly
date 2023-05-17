package com.cm6123.monopoly.game;

import java.util.ArrayList;
import java.util.Scanner;
/**
 * The Monopoly class represents the game itself. It contains the main method, as well as methods for
 * initializing the game, starting a new turn, and determining the winner.
 */
public class Monopoly {
    /**
     * The player field represents the current player.
     */
    Player player = new Player();
    Players playersObj = new Players();
    public Monopoly(Players playersObj) {
        this.playersObj = playersObj;
    }

    /**
     * This method represents a player's turn in the game. It takes a Board object as a parameter, which
     * represents the game board.
     *
     * @param board The game board
     * @return A string representing the player's final balance
     */
    public String playerTurn(final Board board){
//        Board board = new Board();
        int amountPlaying = playersObj.getAmountPlaying();
        playersObj.createPlayers(amountPlaying);
        ArrayList<String> playersList = playersObj.getPlayers();
        ArrayList<Player> players = new ArrayList<Player>();

        // Create Player objects for each player in the list
        for (int i = 0; i < playersList.size(); i++) {
            Player player = new Player(playersList.get(i), 0, board);
            players.add(player);
        }

        // Loop through the players and call move for each one
        Scanner input = new Scanner(System.in);
        int currentPlayerIndex = 0;
        boolean stopPlaying = false;

        while (!stopPlaying && players.size() > 1) { // Check if there are at least two players remaining
            Player currentPlayer = players.get(currentPlayerIndex);

            System.out.println(currentPlayer.getName() + " press ENTER to roll the dice...");
            input.nextLine();

            currentPlayer.move(currentPlayerIndex, board, players);

            if (currentPlayer.getMoney() < 0) { // Check if the player's balance falls below zero
                System.out.println(currentPlayer.getName() + " is bankrupt and out of the game.");
                players.remove(currentPlayer); // Remove the player from the list
                if (players.size() == 1) {
                    System.out.println(players.get(0).getName() + " is the winner!");
                    stopPlaying = true; // End the game if there's only one player remaining
                }
            } else {
                System.out.println("Press Enter to continue or type 'stop playing' to end the game...");
                String inputString = input.nextLine();
                if (inputString.equals("stop playing")) {
                    stopPlaying = true;
                } else {
                    currentPlayerIndex = (currentPlayerIndex + 1) % players.size(); // Update current player index
                }
            }
        }
        return ("Balance " + player.getMoney());
    }
}

