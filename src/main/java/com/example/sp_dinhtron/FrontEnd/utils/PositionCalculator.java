package com.example.sp_dinhtron.FrontEnd.utils;

public class PositionCalculator {
    private static final int CUBIE_SIZE = 50;
    private static final int GAP = 2;

    public static double calculateX(int x) {
        return (x - 1) * (CUBIE_SIZE + GAP);
    }

    public static double calculateY(int y) {
        return (1 - y) * (CUBIE_SIZE + GAP);
    }

    public static double calculateZ(int z) {
        return (z - 1) * (CUBIE_SIZE + GAP);
    }
}