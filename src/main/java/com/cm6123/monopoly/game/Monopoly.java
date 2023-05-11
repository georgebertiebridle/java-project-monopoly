package com.cm6123.monopoly.game;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * This class represents the main game controller for the Monopoly game. It allows players to take turns rolling the
 * dice, moving their pieces on the game board, and making various actions based on the squares they land on.
*/
public class Monopoly {
    /**
     * This creates a new instance of the Player class to represent the player of the Monopoly game.
     */
    Player player = new Player();
    /**
     * This method represents a single turn for the current player. It creates the necessary game objects, loops through
     * each player, and calls the "move" method on each one. The loop continues until the user decides to stop playing.
     *
     * @return a String representing the player's balance at the end of the game.
     */
    public String playerTurn(Board board){
//        Board board = new Board();
        Players playersObj = new Players();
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

        while (!stopPlaying) {
            Player currentPlayer = players.get(currentPlayerIndex);

            System.out.println(currentPlayer.getName() + " press ENTER to roll the dice...");
            input.nextLine();

            currentPlayer.move(currentPlayerIndex, board, players);

            System.out.println("Press Enter to continue or type 'stop playing' to end the game...");
            String inputString = input.nextLine();
            if (inputString.equals("stop playing")) {
                stopPlaying = true;
            } else {
                currentPlayerIndex = (currentPlayerIndex + 1) % players.size(); // Update current player index
            }
        }
        return ("Balance " + player.getMoney());
    }
}

