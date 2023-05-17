package com.cm6123.monopoly.app;

import com.cm6123.monopoly.game.Monopoly;
import com.cm6123.monopoly.game.Board;

import com.cm6123.monopoly.game.Player;
import com.cm6123.monopoly.game.Players;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.PrintStream;
import java.util.ArrayList;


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
        Players playersObj = new Players();
        Monopoly mono = new Monopoly();
        Board board = new Board();

        int amountPlaying = playersObj.getAmountPlaying();
        playersObj.createPlayers(amountPlaying);
        ArrayList<String> playersList = playersObj.getPlayers();
        ArrayList<Player> players = new ArrayList<Player>();

        // Create Player objects for each player in the list
        for (int i = 0; i < playersList.size(); i++) {
            Player player = new Player(playersList.get(i), 0, board);
            players.add(player);
        }

        System.out.println(mono.playerTurn(board, players));


    }
}
