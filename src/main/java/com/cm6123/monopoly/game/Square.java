package com.cm6123.monopoly.game;

/**
 *The Square class represents a square on a board game.
 *Each square has a name and an index.
 */
public class Square {
    /**
     *The name of the square.
     */
    protected String name;
    /**
     *The index of the square.
     */
    protected int index;
    /**
     *Constructs a new Square object with the specified name.
     *@param name the name of the square
     */
    public Square(final String name) {
        this.name = name;
    }
    /**
     *Returns the name of the square.
     *@return the name of the square
     */
    public String getName() {
        return name;
    }
    /**
     *Returns the string representation of the square.
     *@return the name of the square
     */
    @Override
    public String toString() {
        return name;
    }
}

