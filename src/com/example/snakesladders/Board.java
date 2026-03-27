package com.example.snakesladders;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the game board containing all snakes and ladders.
 * Uses a transition map for O(1) lookup of snake/ladder destinations.
 */
public class Board {
    private final int totalCells;
    private final List<BoardEntity> snakes;
    private final List<BoardEntity> ladders;
    private final Map<Integer, Integer> transitionMap;

    public Board(int totalCells, List<BoardEntity> snakes, List<BoardEntity> ladders) {
        this.totalCells = totalCells;
        this.snakes = new ArrayList<>(snakes);
        this.ladders = new ArrayList<>(ladders);

        // build a lookup table mapping each entity's start to its end
        this.transitionMap = new HashMap<>();
        for (BoardEntity snake : snakes) {
            transitionMap.put(snake.getStartPos(), snake.getEndPos());
        }
        for (BoardEntity ladder : ladders) {
            transitionMap.put(ladder.getStartPos(), ladder.getEndPos());
        }
    }

    public int getTotalCells()             { return totalCells; }
    public int getLastCell()               { return totalCells; }
    public List<BoardEntity> getSnakes()   { return snakes; }
    public List<BoardEntity> getLadders()   { return ladders; }

    /**
     * Returns the final position after landing on a given cell.
     * If the cell has a snake or ladder, returns the destination; otherwise returns the cell itself.
     */
    public int resolveCell(int cell) {
        return transitionMap.getOrDefault(cell, cell);
    }
}
