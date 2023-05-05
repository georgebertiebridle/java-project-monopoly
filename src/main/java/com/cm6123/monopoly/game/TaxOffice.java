package com.cm6123.monopoly.game;

public class TaxOffice extends Square {

    private int taxAmount;
    private final int taxFee;
    private Player playerObj = new Player();
    protected int playersMoney = playerObj.getMoney();


    public TaxOffice(String name, int taxFee, int taxAmount) {
        super(name);
        this.taxFee = taxFee;
        this.taxAmount = taxAmount;
    }

        public int getTaxAmount(){
        taxAmount = (int) (0.1*playersMoney);
            return taxAmount;
        }

        public String getName(){
            return name;
        }

        public int getTaxFee(){
            return taxFee;
        }

        @Override
        public String toString() {
            return name +
                    ": TaxFee=" +taxFee+"%" +","+
                    " Please Pay " + taxAmount+"$";
        }
    }

