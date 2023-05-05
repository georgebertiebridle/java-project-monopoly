package com.cm6123.monopoly.game;

import com.cm6123.monopoly.dice.Dice;

import java.util.*;
import java.util.Scanner;

public class Player {
    private int startPosition;
    private int currentPosition;
    private int money = 1000;
    private Players playersObj = new Players();
    // Calling this method to get the list of players
    protected ArrayList<String> playersList = playersObj.getPlayers();
    private ArrayList<Property> properties = new ArrayList<Property>();
    private String name;


    public Player(){
        startPosition = 0;
        currentPosition = 0;
    }

    public Player(String name, int playerPostition){
        this.name = name;
        currentPosition = playerPostition;
    }

    public String getName(){
        return name;
    }

    // money getter and adder
    public void addMoney(int amount) {
        this.money += amount;
    }

    public int getMoney() { return money; }

    public int getStartPosition() { return startPosition; }

    public void setCurrentPosition(int newPosition){
        this.currentPosition = newPosition;
    }
    public int getCurrentPosition() { return currentPosition; }

    public int diceRoll() {
        Dice dice = new Dice(6);
        return dice.roll();    }

    public void move(int currentPlayerIndex) {
        Board board = new Board();
        int roll = diceRoll();
        currentPosition += roll;
        System.out.println("You rolled a " + roll);
        Square currentSquare = board.getCurrentSquare(this);

        if (currentPosition >= 16) {
            System.out.println(playersList.get(currentPlayerIndex) + " passed GO and collected $200");
            addMoney(200);
            currentPosition = (currentPosition %= 16);
        }

        currentPosition = (currentPosition %= 16);

            System.out.println("Landed on " + currentSquare.getName());
            Scanner input = new Scanner(System.in);
            if (currentSquare instanceof Property || currentSquare instanceof Trainstation) {
                System.out.println("Would you like to purchase the property " + currentSquare + " Yes/No");
                String answer = input.nextLine();
                if (answer.equals("Yes")) {
                    buy((Property) currentSquare);
                    System.out.println("Your properties " + properties);
                }
            }
            else if (currentSquare instanceof TaxOffice) {
                System.out.println(currentSquare + " PRESS ENTER TO PAY");
                input.nextLine();
                payTax((TaxOffice) currentSquare);
            }

            System.out.println("Your balance is " + getMoney()+"$");
        }

    public void buy(Property property) {
        if (property instanceof Trainstation) {
            addMoney(-((Trainstation) property).getPrice());
            properties.add((Trainstation) property);
        }
        else if(property instanceof Property){
            addMoney(-((Property) property).getPrice());
            properties.add((Property) property);
        }
    }

    public void payTax(TaxOffice taxOffice){
        if(taxOffice instanceof TaxOffice){
            addMoney(-((TaxOffice) taxOffice).getTaxAmount());
        }
    }
}
