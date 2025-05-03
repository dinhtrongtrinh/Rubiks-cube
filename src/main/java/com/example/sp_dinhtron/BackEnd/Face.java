// Face.java (new)
package com.example.sp_dinhtron.BackEnd;

public class Face {
    private final Color color;
    private final String facePrefix;
    private final Piece[][] pieces;

    private Face(Color color, String facePrefix, Piece[][] pieces) {
        this.color = color;
        this.facePrefix = facePrefix;
        this.pieces = pieces;
    }

    public static Face createFace(Color color, String facePrefix, String[][] pieceLabels) {
        Piece[][] pieces = new Piece[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                pieces[i][j] = new Piece(color, pieceLabels[i][j]);
            }
        }
        return new Face(color, facePrefix, pieces);
    }

    public Piece getPiece(int row, int col) {
        return pieces[row][col];
    }

    public void setPiece(int row, int col, Piece piece) {
        pieces[row][col] = piece;
    }

    public Piece[] getRow(int row) {
        return pieces[row].clone();
    }

    public void setRow(int row, Piece[] newRow) {
        System.arraycopy(newRow, 0, pieces[row], 0, 3);
    }

    public Piece[] getColumn(int col) {
        Piece[] column = new Piece[3];
        for (int i = 0; i < 3; i++) {
            column[i] = pieces[i][col];
        }
        return column;
    }

    public void setColumn(int col, Piece[] newColumn) {
        for (int i = 0; i < 3; i++) {
            pieces[i][col] = newColumn[i];
        }
    }
    public void setRowReverse(int row, Piece[] newRow) {
        // Reverse the input array before setting
        Piece[] reversedRow = new Piece[3];
        for (int i = 0; i < 3; i++) {
            reversedRow[i] = newRow[2 - i];  // Reverse the order (0→2, 1→1, 2→0)
        }
        System.arraycopy(reversedRow, 0, pieces[row], 0, 3);
    }

    public void setColumnReverse(int col, Piece[] newColumn) {
        // Reverse the input array before setting
        for (int i = 0; i < 3; i++) {
            pieces[i][col] = newColumn[2 - i];  // Reverse the order (0→2, 1→1, 2→0)
        }
    }

    public void rotateClockwise() {
        Piece[][] rotated = new Piece[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                rotated[j][2-i] = pieces[i][j];
            }
        }
        System.arraycopy(rotated, 0, pieces, 0, rotated.length);
    }

    public void rotateCounterClockwise() {
        Piece[][] rotated = new Piece[3][3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                rotated[2-j][i] = pieces[i][j];
            }
        }
        System.arraycopy(rotated, 0, pieces, 0, rotated.length);
    }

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
};