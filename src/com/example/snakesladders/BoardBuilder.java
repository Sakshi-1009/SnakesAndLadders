package com.example.snakesladders;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/**
 * Responsible for constructing a Board with randomly placed snakes and ladders.
 * Ensures no cyclic transitions (e.g., a snake landing on a ladder start).
 */
public class BoardBuilder {
    private final Random rng;

    public BoardBuilder() {
        this.rng = new Random();
    }

    /**
     * Creates a board of dimension n x n, placing n snakes and n ladders
     * based on the given difficulty settings.
     */
    public Board build(int n, DifficultyLevel difficulty) {
        int cells = n * n;

        // compute actual drop/climb ranges from difficulty percentages
        int minDrop  = Math.max(1, cells * difficulty.getMinSnakeDrop() / 100);
        int maxDrop  = Math.max(minDrop + 1, cells * difficulty.getMaxSnakeDrop() / 100);
        int minClimb = Math.max(1, cells * difficulty.getMinLadderClimb() / 100);
        int maxClimb = Math.max(minClimb + 1, cells * difficulty.getMaxLadderClimb() / 100);

        // track which cells are already used by an entity endpoint
        Set<Integer> usedCells = new HashSet<>();
        usedCells.add(1);
        usedCells.add(cells);

        // map of transitions (start -> end) for cycle checking
        Map<Integer, Integer> transitions = new HashMap<>();

        List<BoardEntity> snakes = new ArrayList<>();
        List<BoardEntity> ladders = new ArrayList<>();

        // generate n snakes
        for (int idx = 0; idx < n; idx++) {
            BoardEntity snake = generateSnake(cells, minDrop, maxDrop, usedCells, transitions);
            if (snake != null) {
                snakes.add(snake);
            }
        }

        // generate n ladders
        for (int idx = 0; idx < n; idx++) {
            BoardEntity ladder = generateLadder(cells, minClimb, maxClimb, usedCells, transitions);
            if (ladder != null) {
                ladders.add(ladder);
            }
        }

        return new Board(cells, snakes, ladders);
    }

    private BoardEntity generateSnake(int cells, int minDrop, int maxDrop,
                                      Set<Integer> usedCells, Map<Integer, Integer> transitions) {
        for (int tries = 0; tries < 100; tries++) {
            int drop = minDrop + rng.nextInt(maxDrop - minDrop + 1);
            int head = drop + 1 + rng.nextInt(cells - drop - 1);
            int tail = head - drop;

            if (tail < 1 || head >= cells) continue;
            if (usedCells.contains(head) || usedCells.contains(tail)) continue;
            // prevent cycles: tail must not be the start of another entity
            if (transitions.containsKey(tail)) continue;

            usedCells.add(head);
            usedCells.add(tail);
            transitions.put(head, tail);
            return new BoardEntity(head, tail);
        }
        return null;
    }

    private BoardEntity generateLadder(int cells, int minClimb, int maxClimb,
                                       Set<Integer> usedCells, Map<Integer, Integer> transitions) {
        for (int tries = 0; tries < 100; tries++) {
            int climb = minClimb + rng.nextInt(maxClimb - minClimb + 1);
            int bottom = 2 + rng.nextInt(cells - climb - 2);
            int top = bottom + climb;

            if (top >= cells || bottom < 2) continue;
            if (usedCells.contains(bottom) || usedCells.contains(top)) continue;
            // prevent cycles: top must not be the start of another entity
            if (transitions.containsKey(top)) continue;

            usedCells.add(bottom);
            usedCells.add(top);
            transitions.put(bottom, top);
            return new BoardEntity(bottom, top);
        }
        return null;
    }
}
