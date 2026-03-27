package com.example.snakesladders;

import java.util.ArrayList;
import java.util.List;

/**
 * Controls the main game loop — manages turns, checks win conditions,
 * and assigns finishing ranks to players.
 */
public class GameEngine {
    private final Board board;
    private final List<Player> players;
    private final Dice dice;
    private int nextRank;

    public GameEngine(Board board, List<Player> players, Dice dice) {
        this.board = board;
        this.players = new ArrayList<>(players);
        this.dice = dice;
        this.nextRank = 0;
    }

    /** Runs the game until all players have finished. */
    public void play() {
        displayBoardInfo();

        while (remainingCount() >= 2) {
            for (int idx = 0; idx < players.size(); idx++) {
                Player p = players.get(idx);
                if (p.isDone()) continue;
                if (remainingCount() < 2) break;

                executeTurn(p);
            }
        }

        // assign final rank to the last remaining player
        for (Player p : players) {
            if (!p.isDone()) {
                nextRank++;
                p.setAssignedRank(nextRank);
                p.markDone();
            }
        }

        displayRankings();
    }

    private void executeTurn(Player player) {
        int diceValue = dice.roll();
        int prevCell = player.getCurrentCell();
        int targetCell = prevCell + diceValue;

        System.out.print(player.getPlayerName() + " rolls " + diceValue + " | " + prevCell);

        // stay in place if move would go past the last cell
        if (targetCell > board.getLastCell()) {
            System.out.println(" -> stays (exceeds " + board.getLastCell() + ")");
            return;
        }

        // check if the cell triggers a transition
        int resolvedCell = board.resolveCell(targetCell);
        if (resolvedCell != targetCell) {
            String kind = resolvedCell < targetCell ? "Snake!" : "Ladder!";
            System.out.println(" -> " + targetCell + " " + kind + " -> " + resolvedCell);
            targetCell = resolvedCell;
        } else {
            System.out.println(" -> " + targetCell);
        }

        player.setCurrentCell(targetCell);

        if (targetCell == board.getLastCell()) {
            nextRank++;
            player.setAssignedRank(nextRank);
            player.markDone();
            System.out.println("  " + player.getPlayerName() + " finishes! Rank #" + nextRank);
        }
    }

    /** Returns how many players have not yet finished. */
    private int remainingCount() {
        int count = 0;
        for (Player p : players) {
            if (!p.isDone()) count++;
        }
        return count;
    }

    private void displayBoardInfo() {
        System.out.println("\n--- Snake & Ladder Game ---");
        System.out.println("Total cells: " + board.getTotalCells());
        System.out.println("Snakes:  " + board.getSnakes());
        System.out.println("Ladders: " + board.getLadders());
        System.out.println("Players: " + players);
        System.out.println();
    }

    private void displayRankings() {
        System.out.println("\n--- Final Results ---");
        for (int r = 1; r <= players.size(); r++) {
            for (Player p : players) {
                if (p.getAssignedRank() == r) {
                    System.out.println("#" + r + " " + p.getPlayerName());
                }
            }
        }
    }
}
