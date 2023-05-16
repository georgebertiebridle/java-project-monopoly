package com.cm6123.monopoly.game;

/**
 * The Board class represents the game board for the Monopoly game.
 * It creates a board of 16 squares and assigns them to the corresponding position on the board.
 * It provides methods to get the number of squares, the square at a given position, the name of the board,
 * and the current square of the player.
 * It also contains a method to create a square at a given position on the board.
 */
public class Board {
    /**
     * An array of Squares that make up the board.
     */
    private Square[] board = new Square[16];
    /**
     * An instance of Player.
     */
    private Player playerObj = new Player();
    /**
     * The tax amount calculated as 10% of the player's money.
     */
    private int tax = (int) (0.1*playerObj.getMoney());
    /**
     * The name of the board.
     */
    private String name;
    /**
     * The current position of the player.
     */
    protected int playerPosition = playerObj.getCurrentPosition();
    /**
     * Creates a new instance of Board with a default configuration.
     */
    public Board(){
        for(int i = 0;i< 16;i++){
            board[i] = createSquare(i);
            board[i].index = i;
        }
    }
    /**
     * Returns the position of the player on the board.
     *
     * @return an integer representing the player's position on the board.
     */
    public int getPlayerPosition(){
        return playerPosition;
    }
    /**
     * Returns the number of squares on the board.
     *
     * @return the number of squares on the board
     */
    public int getNumSquares() {
        int numSquares = board.length;
        return numSquares;
    }
    /**
     * Returns the Square object at the specified position on the board.
     *
     * @param position the position of the Square on the board
     * @return the Square object at the specified position
     */
    public Square getSquareAt(final int position){
        this.playerPosition = position;
        return board[position];
    }
    /**
     * Returns the name of the board.
     *
     * @return the name of the board
     */
    public String getName(){
        return name;
    }
    /**
     * Returns the Square object at the current position of the player.
     *
     * @param playerPosition the current position of the player
     * @return the Square object at the current position of the player
     */
    public Square getCurrentSquare(final Player playerPosition){
        return getSquareAt(playerPosition.getCurrentPosition());
    }
    /**
     * Creates a new Square object based on the player's position on the board.
     *
     * @param playerPosition the position of the player on the board
     * @return a new Square object based on the player's position on the board
     */
    public Square createSquare(final int playerPosition) {
        switch (playerPosition) {

            case 0:
                return new Square("GO");
            case 1:
                return new Square("a ROAD");
            case 2:
                return new Square("a ROAD");
            case 3:
                return new Property("Old Kent Road", 150, 50);
            case 4:
                return new Property("Pall Mall", 200, 75);
            case 5:
                return new Square("a ROAD");
            case 6:
                return new Trainstation("Paddington", 150, 10);
            case 7:
                return new Square("a ROAD");
            case 8:
                return new Property("The Strand", 250, 100);
            case 9:
                return new Square("a ROAD");
            case 10:
                return new TaxOffice("Tax Office", 10,tax);
            case 11:
                return new Trainstation("Waterloo", 150, 10);
            case 12:
                return new Property("Leicester Square", 300, 125);
            case 13:
                return new Square("a ROAD");
            case 14:
                return new Property("Park Lane", 400, 175);
            case 15:
                return new Square("a ROAD");
            default:
                return null;

        }
    }
}
