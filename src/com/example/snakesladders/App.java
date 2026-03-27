package com.example.snakesladders;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Entry point — collects user input and starts the game.
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Board dimension (n for an n x n grid): ");
        int boardDim = sc.nextInt();

        System.out.print("How many players? ");
        int playerCount = sc.nextInt();
        sc.nextLine();

        List<Player> players = new ArrayList<>();
        for (int i = 1; i <= playerCount; i++) {
            System.out.print("Name of player " + i + ": ");
            String name = sc.nextLine();
            players.add(new Player(name));
        }

        System.out.print("Choose difficulty (easy/hard): ");
        String levelInput = sc.nextLine().trim().toUpperCase();
        DifficultyLevel difficulty = DifficultyLevel.valueOf(levelInput);

        Board board = new BoardBuilder().build(boardDim, difficulty);
        Dice dice = new Dice();

        GameEngine engine = new GameEngine(board, players, dice);
        engine.play();

        sc.close();
    }
}
