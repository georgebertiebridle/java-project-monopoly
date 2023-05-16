package com.cm6123.monopoly.game;

import com.cm6123.monopoly.dice.Dice;

import java.util.*;
import java.util.Scanner;

public class Player {
    /**
     * The current position of the player on the board.
     */
    private int currentPosition;
    /**
     * The amount of money the player currently has.
     */
    private int money = 1000;
    /**
     * The Players object that holds the list of player names.
     */
    private Players playersObj = new Players();
    /**
     * The list of player names.
     */
    private ArrayList<String> playersList = playersObj.getPlayers();
    /**
     * The list of properties owned by the player.
     */
    private ArrayList<Property> properties = new ArrayList<Property>();
    /**
     * The name of the player.
     */
    private String name;
    /**
     * The Board object representing the game board.
     */
    private Board board;
    /**
     * Constructs a new Player object with a starting position of 0.
     */
    public Player(){
        currentPosition = 0;
    }
    /**
     * Constructs a new Player object with the specified name, starting position, and game board.
     *
     * @param name the name of the player
     * @param currentPosition the starting position of the player on the board
     * @param board the game board
     */
    public Player(final String name, final int currentPosition, final Board board){
        this.name = name;
        this.currentPosition = currentPosition;
        this.board = board;
    }
    /**
     * Returns the name of this player.
     *
     * @return the name of this player
     */
    public String getName() {
        return name;
    }
    /**
     * Adds the specified amount of money to this player's balance.
     *
     * @param amount the amount of money to add (can be negative to subtract money)
     */
    public void addMoney(final int amount) {
        this.money += amount;
    }
    /**
     * Returns the current amount of money this player has.
     *
     * @return the current amount of money this player has
     */
    public int getMoney() {
        return money;
    }
    /**
     * Sets the current position of this player on the game board.
     *
     * @param currentPosition the position to set for this player
     */
    public void setCurrentPosition(final int currentPosition) {
        this.currentPosition = currentPosition;
    }
    /**
     * Returns the current position of this player on the game board.
     *
     * @return the current position of this player on the game board
     */
    public int getCurrentPosition() {
        return currentPosition;
    }
    /**
     * Rolls a six-sided die and returns the result.
     *
     * @return a random integer between 1 and 6 (inclusive)
     */
    public int diceRoll() {
        Dice dice = new Dice(6);
        return dice.roll() + dice.roll();
    }
    /**
     * Moves the player's token a number of spaces equal to the result of a dice roll.
     * If the player lands on a property, they will be given the option to purchase it.
     * If the property is already owned, they will have to pay rent to the owner.
     * If the player lands on a train station, they will be given the option to purchase a ticket.
     * If the train station is already owned, they will have to pay the owner the ticket price.
     * If the player lands on a tax office, they will have to pay the tax amount.
     *
     * @param currentPlayerIndex the index of the current player in the players ArrayList
     * @param board the board object representing the game board
     * @param players the ArrayList of all players in the game
     * @return false
     */
    public boolean move(final int currentPlayerIndex, final Board board, final ArrayList<Player> players) {
        int roll = diceRoll();
        int newPosition = currentPosition += roll;
        System.out.println("You rolled a " + roll);

        String player = players.get(currentPlayerIndex).getName() + " Current position: " + currentPosition;
//        System.out.println(players.get(currentPlayerIndex).getName());
        if (newPosition >= board.getNumSquares()) {
            System.out.println(getName() + " passed GO and collected $200");
            addMoney(200);
            newPosition = newPosition % board.getNumSquares();
        }

        setCurrentPosition(newPosition);
        Square currentSquare = board.getCurrentSquare(this);
        System.out.println("Landed on " + currentSquare.getName());
            Scanner input = new Scanner(System.in);
        if (currentSquare instanceof Property) {
            Property currentProperty = (Property) currentSquare;
            if (currentProperty.getOwner() == null) {
                System.out.println("Would you like to purchase the property " + currentSquare + " Yes/No");
                String answer = input.nextLine();
                if (answer.equals("Yes")) {
                    Player currentPlayer = players.get(currentPlayerIndex);
                    buy(currentProperty, currentPlayer);
                    System.out.println("current owner "+ currentProperty.getOwner().getName());
                }
            } else if (!currentProperty.getOwner().equals(players.get(currentPlayerIndex))) {
                int rent = currentProperty.getRent();
                System.out.println("You owe " + rent + "$ to " + currentProperty.getOwner().getName());
                Player currentPlayer = players.get(currentPlayerIndex);
                currentPlayer.addMoney(-rent);
                currentProperty.getOwner().addMoney(rent);
            }
        } else if (currentSquare instanceof TaxOffice) {
            System.out.println(currentSquare + " PRESS ENTER TO PAY");
            input.nextLine();
            payTax((TaxOffice) currentSquare);
        }
        if (currentSquare instanceof Trainstation) {
            Property currentStation = (Property) currentSquare;
            if (currentStation.getOwner() == null) {
                String answer = input.nextLine();
                if (answer.equals("Yes")) {
                    Player currentPlayer = players.get(currentPlayerIndex);
                    buy(currentStation, currentPlayer);
                    System.out.println("current owner "+ currentStation.getOwner().getName());
                }
            } else if (!currentStation.getOwner().equals(players.get(currentPlayerIndex))) {
                int rent = 10*roll;
                System.out.println("Your ticket price is " + rent + "$" + ", please pay "+currentStation.getOwner().getName());
                Player currentPlayer = players.get(currentPlayerIndex);
                currentPlayer.addMoney(-rent);
                currentStation.getOwner().addMoney(rent);
            }
        }

            System.out.println("Your balance is " + getMoney()+"$");
//            System.out.println("Your properties " + properties);
        return false;
    }
    /**
     * Buys the specified property and adds it to the player's list of properties.
     * Adds an owner tot the property
     *
     * @param property the property to buy
     * @param owner the new owner of the property
     */
    public void buy(final Property property, final Player owner) {
        if (property instanceof Trainstation) {
            addMoney(-((Trainstation) property).getPrice());
            properties.add((Trainstation) property);
        } else if(property instanceof Property){
            addMoney(-((Property) property).getPrice());
            properties.add((Property) property);
        }
        property.setOwner(owner);
    }
    /**
     * Pays the tax owed to the specified TaxOffice.
     *
     * @param taxOffice the TaxOffice to pay
     */
    public void payTax(final TaxOffice taxOffice){
        if(taxOffice instanceof TaxOffice){
            addMoney(-((TaxOffice) taxOffice).getTaxAmount());
        }
    }
}
