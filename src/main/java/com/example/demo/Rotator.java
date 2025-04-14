package com.example.demo;

public class Rotator {
    protected final RubiksCube cube;

    public Rotator(RubiksCube cube) {
        this.cube = cube;
    }

    protected void rotateUp() {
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

    protected void rotateUpPrime() {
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

    protected void rotateDown() {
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

    protected void rotateDownPrime() {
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

    protected void rotateFront() {
        cube.getGreen().rotateClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getRow(0);
        yellow.setRow(0, red.getColumn(2));
        red.setColumn(2, white.getRow(2));
        white.setRow(2, orange.getColumn(0));
        orange.setColumn(0, temp);
    }

    protected void rotateFrontPrime() {
        cube.getGreen().rotateClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getRow(0);
        yellow.setRow(0, orange.getColumn(2));
        orange.setColumn(2, white.getRow(2));
        white.setRow(2, red.getColumn(0));
        red.setColumn(0, temp);
    }
    protected void rotateRightPrime() {
    }

    protected void rotateRight() {

    }

    protected void rotateLeft() {

    }

    protected void rotateLeftPrime() {
    }

    protected void rotateBackPrime() {

    }

    protected void rotateBack() {

    }

    // Add all other rotation methods here...
}