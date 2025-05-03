package com.example.sp_dinhtron.BackEnd;

public class CubeRotator extends Rotator {
    public CubeRotator(RubiksCube cube) {
        super(cube);
    }

    public void rotate(String notation) {
        switch (notation) {
            case "U":  rotateUp(); break;
            case "Up": rotateUpPrime(); break;
            case "D":  rotateDown(); break;
            case "Dp": rotateDownPrime(); break;
            case "F":  rotateFront(); break;
            case "Fp": rotateFrontPrime(); break;
            case "B":  rotateBack(); break;
            case "Bp": rotateBackPrime(); break;
            case "L":  rotateLeft(); break;
            case "Lp": rotateLeftPrime(); break;
            case "R":  rotateRight(); break;
            case "Rp": rotateRightPrime(); break;
            default:
                throw new IllegalArgumentException("Invalid rotation notation: " + notation);
        }
    }



    // You can add additional rotation methods here if needed
    // that build upon the base rotations
}