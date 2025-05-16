package com.example.sp_dinhtron.backend;

/**
 * Handles all rotation operations for a Rubik's Cube.
 * Contains protected methods for each type of rotation (clockwise and counter-clockwise).
 */
public class Rotator {
    protected final RubiksCube cube;  // The cube being manipulated

    /**
     * Constructs a Rotator for the specified cube.
     * @param cube The RubiksCube to be rotated
     */
    public Rotator(RubiksCube cube) {
        this.cube = cube;
    }

    /* ==================== UP FACE ROTATIONS ==================== */

    /**
     * Rotates the upper face clockwise and adjusts adjacent faces.
     */
    protected void rotateUp() {
        cube.getWhite().rotateClockwise();
        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        // Rotate the top row of adjacent faces
        Piece[] temp = orange.getRow(0);
        orange.setRow(0, green.getRow(0));
        green.setRow(0, red.getRow(0));
        red.setRow(0, blue.getRow(0));
        blue.setRow(0, temp);
    }

    /**
     * Rotates the upper face counter-clockwise and adjusts adjacent faces.
     */
    protected void rotateUpPrime() {
        cube.getWhite().rotateCounterClockwise();
        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        // Rotate the top row of adjacent faces in opposite direction
        Piece[] temp = orange.getRow(0);
        orange.setRow(0, blue.getRow(0));
        blue.setRow(0, red.getRow(0));
        red.setRow(0, green.getRow(0));
        green.setRow(0, temp);
    }

    /* ==================== DOWN FACE ROTATIONS ==================== */

    /**
     * Rotates the bottom face clockwise and adjusts adjacent faces.
     */
    protected void rotateDown() {
        cube.getYellow().rotateClockwise();
        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        // Rotate the bottom row of adjacent faces
        Piece[] temp = orange.getRow(2);
        orange.setRow(2, blue.getRow(2));
        blue.setRow(2, red.getRow(2));
        red.setRow(2, green.getRow(2));
        green.setRow(2, temp);
    }

    /**
     * Rotates the bottom face counter-clockwise and adjusts adjacent faces.
     */
    protected void rotateDownPrime() {
        cube.getYellow().rotateCounterClockwise();
        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        // Rotate the bottom row of adjacent faces in opposite direction
        Piece[] temp = orange.getRow(2);
        orange.setRow(2, green.getRow(2));
        green.setRow(2, red.getRow(2));
        red.setRow(2, blue.getRow(2));
        blue.setRow(2, temp);
    }

    /* ==================== FRONT FACE ROTATIONS ==================== */

    /**
     * Rotates the front face clockwise and adjusts adjacent faces.
     */
    protected void rotateFront() {
        cube.getGreen().rotateClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        // Rotate adjacent face pieces with proper orientation changes
        Piece[] temp = yellow.getRow(0);
        yellow.setRowReverse(0, red.getColumn(0));
        red.setColumn(0, white.getRow(2));
        white.setRowReverse(2, orange.getColumn(2));
        orange.setColumn(2, temp);
    }

    /**
     * Rotates the front face counter-clockwise and adjusts adjacent faces.
     */
    protected void rotateFrontPrime() {
        cube.getGreen().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        // Rotate adjacent face pieces with proper orientation changes
        Piece[] temp = yellow.getRow(0);
        yellow.setRow(0, orange.getColumn(2));
        orange.setColumnReverse(2, white.getRow(2));
        white.setRow(2, red.getColumn(0));
        red.setColumnReverse(0, temp);
    }

    /* ==================== RIGHT FACE ROTATIONS ==================== */

    /**
     * Rotates the right face clockwise and adjusts adjacent faces.
     */
    protected void rotateRight() {
        cube.getRed().rotateClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        // Rotate adjacent face columns with proper orientation changes
        Piece[] temp = yellow.getColumn(2);
        yellow.setColumnReverse(2, blue.getColumn(0));
        blue.setColumnReverse(0, white.getColumn(2));
        white.setColumn(2, green.getColumn(2));
        green.setColumn(2, temp);
    }

    /**
     * Rotates the right face counter-clockwise and adjusts adjacent faces.
     */
    protected void rotateRightPrime() {
        cube.getRed().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        // Rotate adjacent face columns with proper orientation changes
        Piece[] temp = yellow.getColumn(2);
        yellow.setColumn(2, green.getColumn(2));
        green.setColumn(2, white.getColumn(2));
        white.setColumnReverse(2, blue.getColumn(0));
        blue.setColumnReverse(0, temp);
    }

    /* ==================== LEFT FACE ROTATIONS ==================== */

    /**
     * Rotates the left face clockwise and adjusts adjacent faces.
     */
    protected void rotateLeft() {
        cube.getOrange().rotateClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        // Rotate adjacent face columns with proper orientation changes
        Piece[] temp = yellow.getColumn(0);
        yellow.setColumn(0, green.getColumn(0));
        green.setColumn(0, white.getColumn(0));
        white.setColumnReverse(0, blue.getColumn(2));
        blue.setColumnReverse(2, temp);
    }

    /**
     * Rotates the left face counter-clockwise and adjusts adjacent faces.
     */
    protected void rotateLeftPrime() {
        cube.getOrange().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        // Rotate adjacent face columns with proper orientation changes
        Piece[] temp = yellow.getColumn(0);
        yellow.setColumnReverse(0, blue.getColumn(2));
        blue.setColumnReverse(2, white.getColumn(0));
        white.setColumn(0, green.getColumn(0));
        green.setColumn(0, temp);
    }

    /* ==================== BACK FACE ROTATIONS ==================== */

    /**
     * Rotates the back face clockwise and adjusts adjacent faces.
     */
    protected void rotateBack() {
        cube.getBlue().rotateClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        // Rotate adjacent face pieces with proper orientation changes
        Piece[] temp = yellow.getRow(2);
        yellow.setRow(2, orange.getColumn(0));
        orange.setColumnReverse(0, white.getRow(0));
        white.setRow(0, red.getColumn(2));
        red.setColumnReverse(2, temp);
    }

    /**
     * Rotates the back face counter-clockwise and adjusts adjacent faces.
     */
    protected void rotateBackPrime() {
        cube.getBlue().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        // Rotate adjacent face pieces with proper orientation changes
        Piece[] temp = yellow.getRow(2);
        yellow.setRowReverse(2, red.getColumn(2));
        red.setColumn(2, white.getRow(0));
        white.setRowReverse(0, orange.getColumn(0));
        orange.setColumn(0, temp);
    }
}