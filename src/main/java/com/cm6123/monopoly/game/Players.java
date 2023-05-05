package com.cm6123.monopoly.game;

import java.util.ArrayList;
import java.util.Scanner;

public class Players {

    private int amountPlaying=0;

    private final ArrayList<String> players = new ArrayList<String>();

    public int getAmountPlaying(){
        Scanner input = new Scanner(System.in);
        System.out.println("How many people are playing? [BETWEEN 2 - 10] ");
        int amount = input.nextInt();
        amountPlaying = amount;
        return amount;
    }

    public void createPlayers(int amountPlaying){
        for(int i = 1; i <= amountPlaying; i++) {
            Scanner input = new Scanner(System.in);
            System.out.println("\nPlayer " + i + ", please state your name: ");
            String name =input.next();
            // add to array
            players.add(name);
//            System.out.println(players);
        }

    }
    public ArrayList<String> getPlayers() {
        return players;
    }
}
