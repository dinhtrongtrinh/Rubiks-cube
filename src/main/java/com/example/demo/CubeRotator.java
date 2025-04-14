// CubeRotator.java (refactored from RubiksTurning)
package com.example.demo;

public class CubeRotator {
    private final RubiksCube cube;

    public CubeRotator(RubiksCube cube) {
        this.cube = cube;
    }

    public void rotate(String notation) {
        switch (notation) {
            case "U": rotateUp(); break;
            case "Up": rotateUpPrime(); break;
            case "D":  rotateDown(); break;
            case "Dp": rotateDownPrime();
            case "F":  rotateFront(); break;
            case "Fp": rotateFrontPrime(); break;
            // Implement all other rotations similarly
            // ...
        }
    }

    private void rotateUp() {
        // Implement rotation logic using proper OOP
        cube.getWhite().rotateClockwise();

        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        Piece[] temp = orange.getRow(0);
        orange.setRow(0, green.getRow(0));
        green.setRow(0, red.getRow(0));
        red.setRow(0, blue.getRow(0));
        blue.setRow(0, temp);
    }
    private void rotateUpPrime() {
        cube.getWhite().rotateCounterClockwise();
        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        Piece[] temp = orange.getRow(0);
        orange.setRow(0, blue.getRow(0));
        blue.setRow(0, red.getRow(0));
        red.setRow(0, green.getRow(0));
        green.setRow(0, temp);
    }
    private void rotateDown() {
        cube.getYellow().rotateClockwise();

        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        Piece[] temp = orange.getRow(2);
        orange.setRow(2, blue.getRow(2));
        blue.setRow(2, red.getRow(2));
        red.setRow(2, green.getRow(2));
        green.setRow(2, temp);
    }
    private void rotateDownPrime() {
        cube.getYellow().rotateCounterClockwise();

        Face orange = cube.getOrange();
        Face green = cube.getGreen();
        Face red = cube.getRed();
        Face blue = cube.getBlue();

        Piece[] temp = orange.getRow(2);
        orange.setRow(2, green.getRow(2));
        green.setRow(2, red.getRow(2));
        red.setRow(2, blue.getRow(2));
        blue.setRow(2, temp);
    }
    private void rotateFront() {
        // Rotate the front face (assuming white is front) clockwise
        cube.getGreen().rotateClockwise();

        // Get references to adjacent faces
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        // Perform the edge piece rotations
        Piece[] temp = yellow.getRow(0);
        yellow.setRow(0, orange.getColumn(2));
        orange.setColumn(2, white.getRow(2));
        white.setRow(2, red.getColumn(0));
        red.setColumn(0, temp);
    }
    private void rotateFrontPrime() {}

    // Implement other rotation methods...
}