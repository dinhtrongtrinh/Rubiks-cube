// CubePrinter.java (refactored from print method)
package com.example.sp_dinhtron.BackEnd;

public class CubePrinter {
    public void print(RubiksCube cube) {
        printFace(cube.getWhite(), "            ");
        System.out.println();

        printAdjacentFaces(cube.getOrange(), cube.getGreen(),
                cube.getRed(), cube.getBlue());
        System.out.println();

        printFace(cube.getYellow(), "            ");
    }

    private void printFace(Face face, String prefix) {
        for (int i = 0; i < 3; i++) {
            System.out.print(prefix);
            for (int j = 0; j < 3; j++) {
                System.out.print(face.getPiece(i, j) + " ");
            }
            System.out.println();
        }
    }

    private void printAdjacentFaces(Face left, Face front, Face right, Face back) {
        for (int i = 0; i < 3; i++) {
            printRow(left, i);
            System.out.print("   ");
            printRow(front, i);
            System.out.print("   ");
            printRow(right, i);
            System.out.print("   ");
            printRow(back, i);
            System.out.println();
        }
    }

    private void printRow(Face face, int row) {
        for (int j = 0; j < 3; j++) {
            System.out.print(face.getPiece(row, j) + " ");
        }
    }
}