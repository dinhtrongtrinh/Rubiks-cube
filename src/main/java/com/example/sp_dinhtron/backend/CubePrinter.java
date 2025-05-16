// CubePrinter.java (refactored from print method)
package com.example.sp_dinhtron.backend;

/**
 * Utility class for printing a Rubik's Cube to the console in a 2D representation.
 * The cube is displayed with the white face on top, yellow on bottom,
 * and the four side faces (orange, green, red, blue) in the middle.
 */
public class CubePrinter {

    /**
     * Prints the entire Rubik's Cube in a 2D layout.
     * @param cube The RubiksCube object to be printed
     */
    public void print(RubiksCube cube) {
        System.out.println();

        // Print the white face (top) with proper indentation
        printFace(cube.getWhite(), "            ");
        System.out.println();

        // Print the four side faces (orange, green, red, blue) in the middle
        printAdjacentFaces(cube.getOrange(), cube.getGreen(),
                cube.getRed(), cube.getBlue());
        System.out.println();

        // Print the yellow face (bottom) with proper indentation
        printFace(cube.getYellow(), "            ");
    }

    /**
     * Prints a single face of the cube with specified prefix spacing.
     * @param face The face to print
     * @param prefix The spacing string to prepend to each row
     */
    private void printFace(Face face, String prefix) {
        for (int i = 0; i < 3; i++) {
            System.out.print(prefix);  // Add indentation
            for (int j = 0; j < 3; j++) {
                // Print each piece of the face followed by a space
                System.out.print(face.getPiece(i, j) + " ");
            }
            System.out.println();  // New line after each row
        }
    }

    /**
     * Prints four adjacent faces side by side (left, front, right, back).
     * @param left The left face (orange)
     * @param front The front face (green)
     * @param right The right face (red)
     * @param back The back face (blue)
     */
    private void printAdjacentFaces(Face left, Face front, Face right, Face back) {
        for (int i = 0; i < 3; i++) {
            // Print one row from each face with spacing between them
            printRow(left, i);
            System.out.print("   ");  // Spacing between faces
            printRow(front, i);
            System.out.print("   ");
            printRow(right, i);
            System.out.print("   ");
            printRow(back, i);
            System.out.println();  // New line after each complete row
        }
    }

    /**
     * Prints a single row of a face.
     * @param face The face containing the row to print
     * @param row The row index to print (0-2)
     */
    private void printRow(Face face, int row) {
        for (int j = 0; j < 3; j++) {
            // Print each piece in the row followed by a space
            System.out.print(face.getPiece(row, j) + " ");
        }
    }
}