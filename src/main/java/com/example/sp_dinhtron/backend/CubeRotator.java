package com.example.sp_dinhtron.backend;

/**
 * Handles Rubik's Cube rotations using standard notation.
 * Extends the base Rotator class to implement specific cube rotation logic.
 */
public class CubeRotator extends Rotator {

    /**
     * Constructs a CubeRotator with the specified Rubik's Cube.
     * @param cube The RubiksCube to be rotated
     */
    public CubeRotator(RubiksCube cube) {
        super(cube);
    }

    /**
     * Rotates the cube according to standard Rubik's Cube notation.
     * Supports basic moves and their prime (inverse) versions.
     *
     * @param notation The rotation notation (e.g., "U", "FP", "R")
     * @throws IllegalArgumentException if the notation is invalid
     */
    public void rotate(String notation) {
        System.out.println(notation + " rotation");  // Log the rotation

        switch (notation) {
            case "U":  rotateUp(); break;          // Up face clockwise
            case "UP": rotateUpPrime(); break;     // Up face counter-clockwise
            case "D":  rotateDown(); break;        // Down face clockwise
            case "DP": rotateDownPrime(); break;   // Down face counter-clockwise
            case "F":  rotateFront(); break;       // Front face clockwise
            case "FP": rotateFrontPrime(); break;  // Front face counter-clockwise
            case "B":  rotateBack(); break;        // Back face clockwise
            case "BP": rotateBackPrime(); break;   // Back face counter-clockwise
            case "L":  rotateLeft(); break;        // Left face clockwise
            case "LP": rotateLeftPrime(); break;   // Left face counter-clockwise
            case "R":  rotateRight(); break;      // Right face clockwise
            case "RP": rotateRightPrime(); break; // Right face counter-clockwise
            default:
                throw new IllegalArgumentException("Invalid rotation notation: " + notation);
        }
    }
}