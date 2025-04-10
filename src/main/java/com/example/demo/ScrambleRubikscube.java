package com.example.demo;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class ScrambleRubikscube {
    private static String[] notations = new String[]{"R", "L", "U", "D", "F", "B", "Rp", "Lp", "Up", "Dp", "Fp", "Bp"};
    private static Random random = new Random();

    public static void Scramble(RubiksCube cube) {
        LinkedList<String> scramble_notations = new LinkedList<>();
        for (int i = 0; i < 20; i++) {
            String randomNotation = notations[random.nextInt(notations.length)];
            scramble_notations.add(randomNotation);
        }
        for  (String notation : scramble_notations) {
            cube.Notation(notation);
        }
        System.out.printf(String.valueOf(scramble_notations));
        System.out.println("\n");
    }
}
