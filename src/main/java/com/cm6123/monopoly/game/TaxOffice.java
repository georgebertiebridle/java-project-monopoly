package com.cm6123.monopoly.game;

/**
 * A class representing the Tax Office square in a Monopoly game.
 */
public class TaxOffice extends Square {
    /**
     * The amount of tax to be paid by the player landing on this tax office square.
     */
    private int taxAmount;
    /**
     * The fixed tax fee (in percentage) for this tax office square.
     */
    private final int taxFee;
    /**
     * The player object to get the player's money.
     */
    private Player playerObj = new Player();
    /**
     * The amount of money the player landing on this tax office square has.
     */
    private int playersMoney = playerObj.getMoney();
    /**
     * Constructs a new TaxOffice object with the given name, tax fee and tax amount.
     *
     * @param name     the name of the TaxOffice square
     * @param taxFee   the tax fee percentage of the player's total money
     * @param taxAmount the tax amount to be paid by the player
     */
    public TaxOffice(final String name, final int taxFee, final int taxAmount) {
        super(name);
        this.taxFee = taxFee;
        this.taxAmount = taxAmount;
    }
    /**
     * Returns the player's current money balance.
     *
     * @return the current money balance of the player
     */
    public int getPlayersMoney(){
        return playersMoney;
    }
    /**
     * Calculates and returns the tax amount to be paid by the player based on their current money balance and the tax fee percentage.
     *
     * @return the tax amount to be paid by the player
     */
    public int getTaxAmount(){
        taxAmount = (int) (0.1*playersMoney);
        return taxAmount;
    }
    /**
     * Returns the name of the TaxOffice square.
     *
     * @return the name of the TaxOffice square
     */
    public String getName(){
        return name;
    }
    /**
     * Returns the tax fee percentage of the TaxOffice square.
     *
     * @return the tax fee percentage of the TaxOffice square
     */
    public int getTaxFee(){
        return taxFee;
    }
    /**
     * Returns a string representation of the TaxOffice object.
     *
     * @return a string representation of the TaxOffice object
     */
    @Override
    public String toString() {
        return name
                + ": TaxFee="
                +taxFee
                +"%"
                +","
                + " Please Pay "
                + taxAmount
                +"$";
    }
}

