package com.example.demo;

import java.awt.*;
import java.util.LinkedList;
import java.util.Scanner;

// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("R / L / U / D / B / F / Rp / Lp / Up / Dp / Bp / Fp");
        RubiksCube rubiksCube = new RubiksCube();
        Scanner input = new Scanner(System.in);
        LinkedList<String> notations = new LinkedList<String>();
        rubiksCube.Scramble();
        rubiksCube.pritntRubiksCube();
        while (true) {
            String notation = input.nextLine().trim();
            if (notation.isEmpty()) {
                break;
            }
            String[] words = notation.split("\\s+");
            LinkedList<String> notations_in_while= new LinkedList<String>();
            for (String word : words) {
                notations.add(word);
                notations_in_while.add(word);
            }
            for (String not : notations_in_while) {
                rubiksCube.Notation(not);
            }
            rubiksCube.pritntRubiksCube();
            notations_in_while.clear();
        }
    }
}
