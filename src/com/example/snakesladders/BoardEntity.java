package com.example.snakesladders;

/**
 * Represents a single tile transition on the board (either a snake or a ladder).
 */
public class BoardEntity {
    private final int startPos;
    private final int endPos;

    public BoardEntity(int startPos, int endPos) {
        this.startPos = startPos;
        this.endPos = endPos;
    }

    public int getStartPos() { return startPos; }
    public int getEndPos()   { return endPos; }

    /** A snake moves the player downward, so endPos < startPos */
    public boolean isSnake() { return endPos < startPos; }

    @Override
    public String toString() {
        String label = isSnake() ? "S" : "L";
        return label + "(" + startPos + " -> " + endPos + ")";
    }
}
