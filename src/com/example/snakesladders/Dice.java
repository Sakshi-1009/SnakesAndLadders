package com.example.snakesladders;

import java.util.Random;

/**
 * Simulates a standard six-sided die.
 */
public class Dice {
    private final Random rng;

    public Dice() {
        this.rng = new Random();
    }

    /** Returns a value between 1 and 6 (inclusive). */
    public int roll() {
        return 1 + rng.nextInt(6);
    }
}
