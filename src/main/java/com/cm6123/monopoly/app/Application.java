package com.cm6123.monopoly.app;

import com.cm6123.monopoly.game.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Scanner;


public final class Application {
    /**
     * Create a logger for the class.
     */
    private static Logger logger = LoggerFactory.getLogger(Application.class);


    private Application() {
    }

    /**
     * main entry point.  If args provided, result is displayed and program exists. Otherwise, user is prompted for
     * input.
     *
     * @param args command line args.
     */
    public static void main(final String[] args) {


        logger.info("Application Started with args:{}", String.join(",", args));

        System.out.println("Hello. Welcome to George's Monopoly.");

        logger.info("Application closing");
        Scanner input = new Scanner(System.in);
        Players play = new Players();
        Player player = new Player();
        Board board = new Board();
        Monopoly mon = new Monopoly();

//        System.out.print(list);
        System.out.println(mon.playerTurn());
//
//        Square square1 = board.createSquare(4);
//        System.out.println(square1.getName());

    }
}
