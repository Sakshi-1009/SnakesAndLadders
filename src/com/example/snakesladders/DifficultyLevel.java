package com.example.snakesladders;

/**
 * Defines game difficulty presets that control how far snakes drop
 * and how far ladders climb (values are percentages of total board cells).
 */
public enum DifficultyLevel {
    // snakeMin%, snakeMax%, ladderMin%, ladderMax%
    EASY(1, 5, 5, 15),
    HARD(10, 20, 1, 5);

    private final int minSnakeDrop;
    private final int maxSnakeDrop;
    private final int minLadderClimb;
    private final int maxLadderClimb;

    DifficultyLevel(int minSnakeDrop, int maxSnakeDrop,
                    int minLadderClimb, int maxLadderClimb) {
        this.minSnakeDrop = minSnakeDrop;
        this.maxSnakeDrop = maxSnakeDrop;
        this.minLadderClimb = minLadderClimb;
        this.maxLadderClimb = maxLadderClimb;
    }

    public int getMinSnakeDrop()   { return minSnakeDrop; }
    public int getMaxSnakeDrop()   { return maxSnakeDrop; }
    public int getMinLadderClimb() { return minLadderClimb; }
    public int getMaxLadderClimb() { return maxLadderClimb; }
}
