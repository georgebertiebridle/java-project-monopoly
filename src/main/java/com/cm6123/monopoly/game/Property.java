package com.cm6123.monopoly.game;

/**
 * Represents a property on the board that can be purchased and rented by players.
 */
public class Property extends Square {
    /** The purchase price of the property. */
    private final int price;
    /** The rent amount for the property. */
    private final int rent;
    /** The owner of the property. */
    private Player owner;
    /**
     * Creates a new Property with the specified name, purchase price, and rent amount.
     *
     * @param name The name of the property.
     * @param price The purchase price of the property.
     * @param rent The rent amount for the property.
     */
    public Property(final String name, final int price, final int rent) {
        super(name);
        this.price = price;
        this.rent = rent;
    }
    /**
     * Gets the purchase price of the property.
     *
     * @return The purchase price of the property.
     */
    public int getPrice() {
        return price;
    }
    /**
     * Gets the rent amount for the property.
     *
     * @return The rent amount for the property.
     */
    public int getRent(){
        return rent;
    }
    /**
     * Gets the name of the property.
     *
     * @return The name of the property.
     */
    public String getName(){
        return name;
    }
    /**
     * Returns the owner of the property.
     *
     * @return the owner of the property.
     */
    public Player getOwner() {
        return owner;
    }
    /**
     * Sets the owner of this property to the specified player.
     *
     * @param owner the player who will become the new owner of this property
     */
    public void setOwner(final Player owner) {
        this.owner = owner;
    }
    /**
     * Returns a string representation of the Property.
     *
     * @return A string representation of the Property.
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
                ", rent="
                +
                rent
                +
                "$";
    }
}
