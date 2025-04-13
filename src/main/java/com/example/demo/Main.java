// Main.java (updated)
package com.example.demo;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("R / L / U / D / B / F / Rp / Lp / Up / Dp / Bp / Fp");
        RubiksCube cube = new RubiksCube();
        Scanner input = new Scanner(System.in);

        cube.scramble();
        cube.print();

        while (true) {
            String notation = input.nextLine().trim();
            if (notation.isEmpty()) break;

            String[] moves = notation.split("\\s+");
            for (String move : moves) {
                cube.rotate(move);
            }
            cube.print();
        }
    }
}