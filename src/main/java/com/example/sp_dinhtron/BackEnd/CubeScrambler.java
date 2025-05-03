// CubeScrambler.java (refactored from ScrambleRubikscube)
package com.example.sp_dinhtron.BackEnd;

import java.util.Random;

public class CubeScrambler {
    private static final String[] MOVES = {
            "R", "L", "U", "D", "F", "B", "Rp", "Lp", "Up", "Dp", "Fp", "Bp"
    };

    private final RubiksCube cube;
    private final Random random;

    public CubeScrambler(RubiksCube cube) {
        this.cube = cube;
        this.random = new Random();
    }

    public void scramble() {
        for (int i = 0; i < 20; i++) {
            String randomMove = MOVES[random.nextInt(MOVES.length)];
            cube.rotate(randomMove);
        }
    }
}