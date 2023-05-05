package com.cm6123.monopoly.game;

public class Board {
    /**
     * The number of squares on the board.
     */
    private Square[] board = new Square[16];
    private Player playerObj = new Player();
    private int tax = (int) (0.1*playerObj.getMoney());
    private String name;
    /**
     * The players position on the board.
     */
    protected int playerPosition = playerObj.getCurrentPosition();

    /**
     * Construct a board with the given number of squares.
     */

    public Board(){

        for(int i = 0;i< 16;i++){
            board[i] = createSquare(i);
            board[i].index = i;
        }
    }
    /**
     * Get the square with the players position.
     *
     * @param position the players position.
     * @return the position of the player on the board.
     */
    public Square getSquareAt(int position){
        this.playerPosition = position;
        return board[position];
    }

    public String getName(){
        return name;
    }

    /**
     * Get the current square of the players position.
     *
     * @param playerPosition the players position.
     * @return the position of the player.
     */
    public Square getCurrentSquare(Player playerPosition){
        return getSquareAt(playerPosition.getCurrentPosition());
    }

    /**
     * Create the squares for the board.
     *
     * @param playerPosition the players position.
     * @return Square/Poperty/Trainstation of the board.
     */
    public Square createSquare(int playerPosition) {
        switch (playerPosition) {

            case 0:
                return new Square("HOME");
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
                return new TaxOffice("Tax Office", 10,1*tax);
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