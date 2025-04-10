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

    // Implement other rotation methods...
}