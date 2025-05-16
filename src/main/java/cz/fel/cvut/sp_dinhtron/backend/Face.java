// Face.java (new)
package cz.fel.cvut.sp_dinhtron.backend;

/**
 * Represents a single face of a Rubik's Cube with 3x3 pieces.
 * Handles face rotations and piece management.
 */
public class Face {
    private final Color color;          // Base color of this face
    private final String facePrefix;    // Prefix used for display/identification
    private final Piece[][] pieces;     // 3x3 array of pieces that make up the face

    /**
     * Private constructor - use createFace() factory method instead.
     * @param color Base color of the face
     * @param facePrefix Identifying prefix for the face
     * @param pieces 3x3 array of pieces
     */
    private Face(Color color, String facePrefix, Piece[][] pieces) {
        this.color = color;
        this.facePrefix = facePrefix;
        this.pieces = pieces;
    }

    /**
     * Factory method to create a new face with uniform colored pieces.
     * @param color Base color for all pieces
     * @param facePrefix Identifying prefix for the face
     * @param pieceLabels 3x3 array of labels for each piece
     * @return New Face instance
     */
    public static Face createFace(Color color, String facePrefix, String[][] pieceLabels) {
        Piece[][] pieces = new Piece[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                pieces[i][j] = new Piece(color, pieceLabels[i][j]);
            }
        }
        return new Face(color, facePrefix, pieces);
    }

    // Basic piece accessors and mutators

    /**
     * Gets the piece at specified position.
     * @param row Row index (0-2)
     * @param col Column index (0-2)
     * @return Piece at given position
     */
    public Piece getPiece(int row, int col) {
        return pieces[row][col];
    }

    /**
     * Sets the piece at specified position.
     * @param row Row index (0-2)
     * @param col Column index (0-2)
     * @param piece Piece to set
     */
    public void setPiece(int row, int col, Piece piece) {
        pieces[row][col] = piece;
    }

    // Row operations

    /**
     * Gets a copy of an entire row.
     * @param row Row index (0-2)
     * @return Copy of the requested row
     */
    public Piece[] getRow(int row) {
        return pieces[row].clone();
    }

    /**
     * Sets an entire row with new pieces.
     * @param row Row index to replace (0-2)
     * @param newRow Array of 3 pieces for the new row
     */
    public void setRow(int row, Piece[] newRow) {
        System.arraycopy(newRow, 0, pieces[row], 0, 3);
    }

    // Column operations

    /**
     * Gets a copy of an entire column.
     * @param col Column index (0-2)
     * @return Copy of the requested column
     */
    public Piece[] getColumn(int col) {
        Piece[] column = new Piece[3];
        for (int i = 0; i < 3; i++) {
            column[i] = pieces[i][col];
        }
        return column;
    }

    /**
     * Sets an entire column with new pieces.
     * @param col Column index to replace (0-2)
     * @param newColumn Array of 3 pieces for the new column
     */
    public void setColumn(int col, Piece[] newColumn) {
        for (int i = 0; i < 3; i++) {
            pieces[i][col] = newColumn[i];
        }
    }

    // Reverse operations (used during cube rotations)

    /**
     * Sets a row with pieces in reverse order.
     * @param row Row index to replace (0-2)
     * @param newRow Array of 3 pieces to set (will be reversed)
     */
    public void setRowReverse(int row, Piece[] newRow) {
        Piece[] reversedRow = new Piece[3];
        for (int i = 0; i < 3; i++) {
            reversedRow[i] = newRow[2 - i];  // Reverse the order (0→2, 1→1, 2→0)
        }
        System.arraycopy(reversedRow, 0, pieces[row], 0, 3);
    }

    /**
     * Sets a column with pieces in reverse order.
     * @param col Column index to replace (0-2)
     * @param newColumn Array of 3 pieces to set (will be reversed)
     */
    public void setColumnReverse(int col, Piece[] newColumn) {
        for (int i = 0; i < 3; i++) {
            pieces[i][col] = newColumn[2 - i];  // Reverse the order (0→2, 1→1, 2→0)
        }
    }

    // Face rotation operations

    /**
     * Rotates the face 90 degrees clockwise.
     */
    public void rotateClockwise() {
        Piece[][] rotated = new Piece[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                rotated[j][2-i] = pieces[i][j];  // Rotation transformation
            }
        }
        System.arraycopy(rotated, 0, pieces, 0, rotated.length);
    }

    /**
     * Rotates the face 90 degrees counter-clockwise.
     */
    public void rotateCounterClockwise() {
        Piece[][] rotated = new Piece[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                rotated[2-j][i] = pieces[i][j];  // Rotation transformation
            }
        }
        System.arraycopy(rotated, 0, pieces, 0, rotated.length);
    }

    // Validation and utility methods

    /**
     * Checks if the face matches a solved state.
     * @param solvedState 3x3 array of expected piece labels
     * @return true if all pieces match the solved state, false otherwise
     */
    public boolean isSolved(String[][] solvedState) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (!pieces[i][j].getLabel().equals(solvedState[i][j])) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Returns a string representation of the face.
     * @return Multi-line string showing all pieces
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Piece[] row : pieces) {
            for (Piece piece : row) {
                sb.append(piece).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Gets all piece labels as a 2D array.
     * @return 3x3 array of piece labels
     */
    public String[][] getStickers() {
        String[][] labels = new String[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                labels[i][j] = pieces[i][j].getLabel();
            }
        }
        return labels;
    }
}