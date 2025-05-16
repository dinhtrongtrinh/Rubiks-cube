// CubeScrambler.java (refactored from ScrambleRubikscube)
package cz.fel.cvut.sp_dinhtron.backend;

import java.util.Random;

/**
 * Handles scrambling of a Rubik's Cube by applying random moves.
 * Uses standard Rubik's Cube notation for moves.
 */
public class CubeScrambler {
    // All possible moves including prime (counter-clockwise) versions
    private static final String[] MOVES = {
            "R",  // Right face clockwise
            "L",  // Left face clockwise
            "U",  // Up face clockwise
            "D",  // Down face clockwise
            "F",  // Front face clockwise
            "B",  // Back face clockwise
            "RP", // Right face counter-clockwise (prime)
            "LP", // Left face counter-clockwise (prime)
            "UP", // Up face counter-clockwise (prime)
            "DP", // Down face counter-clockwise (prime)
            "FP", // Front face counter-clockwise (prime)
            "BP"  // Back face counter-clockwise (prime)
    };

    private final RubiksCube cube;  // The cube to be scrambled
    private final Random random;    // Random number generator for move selection

    /**
     * Constructs a CubeScrambler for the specified Rubik's Cube.
     * @param cube The RubiksCube to be scrambled
     */
    public CubeScrambler(RubiksCube cube) {
        this.cube = cube;
        this.random = new Random();
    }

    /**
     * Scrambles the cube by applying 20 random moves.
     * Each move is randomly selected from the standard set of possible moves.
     */
    public void scramble() {
        // Standard cube scrambles typically use 20 random moves
        for (int i = 0; i < 20; i++) {
            // Select a random move from the MOVES array
            String randomMove = MOVES[random.nextInt(MOVES.length)];
            // Apply the move to the cube
            cube.rotate(randomMove);
        }
    }
}