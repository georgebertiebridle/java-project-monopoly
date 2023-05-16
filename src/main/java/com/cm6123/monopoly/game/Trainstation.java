package com.cm6123.monopoly.game;

/**
 * Trainstation is a subclass of Property representing a train station on the game board.
 * It has a name, purchase price, and rent cost associated with it.
 */
public class Trainstation extends Property {
    /**
     * The purchase price of the train station.
     */
    private int price;
    /**
     * The rent charged when a player lands on the train station.
     */
    private int rent;
    /**
     * The name of the train station.
     */
    private String name;
    /**
     * Creates a new Trainstation object with the specified name, purchase price, and rent cost.
     *
     * @param name The name of the train station.
     * @param price The purchase price of the train station.
     * @param rent The rent cost of the train station.
     */
    public Trainstation(final String name, final int price, final int rent) {
        super(name, price, rent);
        this.name = name;
        this.rent = rent;
        this.price = price;
    }
    /**
     * Gets the purchase price of the train station.
     *
     * @return The purchase price of the train station.
     */
    public int getPrice() {
        return price;
    }
    /**
     * Gets the rent cost of the train station.
     *
     * @return The rent cost of the train station.
     */
    public int getRent(){
        return 10;
    }
    /**
     * Gets the name of the train station.
     *
     * @return The name of the train station.
     */
    public String getName(){
        return name;
    }
    /**
     * Returns a string representation of the train station, including its name, purchase price, and rent cost.
     *
     * @return A string representation of the train station.
     */
    @Override
    public String toString() {
        return name
                +
                ": purchasePrice="
                +
                price
                +
                "$"
                +
                ", ticket multiplier="
                +
                rent
                +
                "x"
                ;
    }
}
