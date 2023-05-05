package com.cm6123.monopoly.game;

public class Property extends Square {
    private final int price;
    private final int rent;
    public Property(String name, int price, int rent) {
        super(name);
        this.price = price;
        this.rent = rent;
    }

    public int getPrice() {
        return price;
    }

    public int getRent(){
        return rent;
    }

    public String getName(){
        return name;
    }

    @Override
    public String toString() {
        return name +
                ": purchasePrice=" + price +"$"+
                ", rent=" + rent+"$";
    }


}
