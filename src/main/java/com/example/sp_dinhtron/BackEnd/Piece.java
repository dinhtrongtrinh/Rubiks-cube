// Piece.java (new)
package com.example.sp_dinhtron.BackEnd;

public class Piece {
    private final Color color;
    private final String label;

    public Piece(Color color, String label) {
        this.color = color;
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return color.getAnsiCode() + label + "\u001B[0m";
    }
}