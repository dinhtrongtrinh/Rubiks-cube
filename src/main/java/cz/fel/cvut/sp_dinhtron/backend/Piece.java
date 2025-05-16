package cz.fel.cvut.sp_dinhtron.backend;

/**
 * Represents a single piece/sticker on a Rubik's Cube face.
 * Each piece has a color and a label, and handles colored console output.
 */
public class Piece {
    private final Color color;  // The color of this piece
    private final String label; // The identifying label for this piece

    /**
     * Constructs a new Piece with the specified color and label.
     * @param color The color of the piece (used for console coloring)
     * @param label The text label identifying the piece
     */
    public Piece(Color color, String label) {
        this.color = color;
        this.label = label;
    }

    /**
     * Gets the label of this piece.
     * @return The piece's label string
     */
    public String getLabel() {
        return label;
    }

    /**
     * Returns a string representation of the piece with ANSI color coding.
     * The output will be colored in the console and automatically reset afterwards.
     * @return Colored string representation of the piece
     */
    @Override
    public String toString() {
        // Format: [ANSI color code][label][ANSI reset code]
        return color.getAnsiCode() + label + "\u001B[0m";
    }
}