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
        yellow.setRowReverse(0, red.getColumn(0));
        red.setColumn(0, white.getRow(2));
        white.setRowReverse(2, orange.getColumn(2));
        orange.setColumn(2, temp);
    }

    protected void rotateFrontPrime() {
        cube.getGreen().rotateClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getRow(0);
        yellow.setRowReverse(0, orange.getColumn(2));
        orange.setColumn(2, white.getRow(2));
        white.setRowReverse(2, red.getColumn(0));
        red.setColumn(0, temp);
    }
    protected void rotateRightPrime() {
        cube.getRed().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getColumn(2);
        yellow.setColumn(2, green.getColumn(2));
        green.setColumn(2, white.getColumn(2));
        white.setColumnReverse(2, blue.getColumn(0));
        blue.setColumnReverse(0, temp);
    }

    protected void rotateRight() {
        cube.getRed().rotateClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getColumn(2);
        yellow.setColumnReverse(2, blue.getColumn(0));
        blue.setColumnReverse(0, white.getColumn(2));
        white.setColumn(2, green.getColumn(2));
        green.setColumn(2, temp);
    }

    protected void rotateLeft() {
        cube.getOrange().rotateClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getColumn(0);
        yellow.setColumn(0, green.getColumn(0));
        green.setColumn(0, white.getColumn(0));
        white.setColumnReverse(0, blue.getColumn(2));
        blue.setColumnReverse(2, temp);

    }

    protected void rotateLeftPrime() {
        cube.getOrange().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face blue = cube.getBlue();
        Face green = cube.getGreen();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getColumn(0);
        yellow.setColumnReverse(0, blue.getColumn(2));
        blue.setColumnReverse(2, white.getColumn(0));
        white.setColumn(0, green.getColumn(0));
        green.setColumn(0, temp);
    }

    protected void rotateBack() {
        cube.getBlue().rotateClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getRow(2);
        yellow.setRow(2, red.getColumn(2));
        red.setColumn(2, white.getRow(0));
        white.setRow(0, orange.getColumn(0));
        orange.setColumn(0, temp);
    }

    protected void rotateBackPrime() {
        cube.getBlue().rotateCounterClockwise();
        Face yellow = cube.getYellow();
        Face red = cube.getRed();
        Face orange = cube.getOrange();
        Face white = cube.getWhite();

        Piece[] temp = yellow.getRow(2);
        yellow.setRow(2, orange.getColumn(0));
        orange.setColumn(0, white.getRow(0));
        white.setRow(0, red.getColumn(2));
        red.setColumn(2, temp);
    }

    // Add all other rotation methods here...
}