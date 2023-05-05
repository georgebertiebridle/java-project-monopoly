package com.cm6123.monopoly.game;

public class Trainstation extends Property {

    private final int price;
    private final int rent;
    private String name;
    public Trainstation(String name, int price, int rent) {
        super(name, price, rent);
        this.name = name;
        this.rent = rent;
        this.price = price;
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
