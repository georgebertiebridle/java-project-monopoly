package com.cm6123.monopoly.game;

import java.util.ArrayList;
import java.util.Scanner;

public class Monopoly {

    Player player = new Player();
    private String name;


    public String playerTurn(){
        Board board = new Board();
        Players playersObj = new Players();
        int amountPlaying = playersObj.getAmountPlaying();
        playersObj.createPlayers(amountPlaying);
        ArrayList<String> playersList = playersObj.getPlayers();
//        System.out.println("Number of players: " + playersList.size());

        ArrayList<Player> players = new ArrayList<Player>();

        // create Player objects for each player in the list
        for (int i = 0; i < playersList.size(); i++) {
            Player player = new Player(playersList.get(i), 0);
            players.add(player);
        }

        // loop through the players and call move for each one
        Scanner input = new Scanner(System.in);
        int currentPlayerIndex = 0;
        boolean stopPlaying = false;

        while (!stopPlaying) {
            Player currentPlayer = players.get(currentPlayerIndex);

            System.out.println(currentPlayer.getName() + " press ENTER to roll the dice...");
            input.nextLine();

            currentPlayer.move(currentPlayerIndex);

            System.out.println("Press Enter to continue or type 'stop playing' to end the game...");
            String inputString = input.nextLine();
            if (inputString.equals("stop playing")) {
                stopPlaying = true;
            } else {
                currentPlayerIndex = (currentPlayerIndex + 1) % players.size(); // update current player index
            }
        }
        return ("Balance " + player.getMoney());
    }

}