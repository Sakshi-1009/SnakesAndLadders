package com.example.snakesladders;

/**
 * Holds state for a single player in the game.
 */
public class Player {
    private final String playerName;
    private int currentCell;
    private int assignedRank;
    private boolean done;

    public Player(String playerName) {
        this.playerName = playerName;
        this.currentCell = 0;
        this.assignedRank = 0;
        this.done = false;
    }

    public String getPlayerName()  { return playerName; }
    public int getCurrentCell()    { return currentCell; }
    public int getAssignedRank()   { return assignedRank; }
    public boolean isDone()        { return done; }

    public void setCurrentCell(int cell)   { this.currentCell = cell; }
    public void setAssignedRank(int rank)  { this.assignedRank = rank; }
    public void markDone()                 { this.done = true; }

    @Override
    public String toString() {
        return playerName + " [cell=" + currentCell + "]";
    }
}
