package com.cm6123.monopoly.app;

import com.cm6123.monopoly.game.Monopoly;
import com.cm6123.monopoly.game.Board;

import com.cm6123.monopoly.game.Players;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.PrintStream;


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
        Players players = new Players();
        Monopoly mono = new Monopoly(players);
        Board board = new Board();

        System.out.println(mono.playerTurn(board));


    }
}
