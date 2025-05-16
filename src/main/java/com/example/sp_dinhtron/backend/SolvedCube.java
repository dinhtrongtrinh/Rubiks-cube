package com.example.sp_dinhtron.backend;

/**
 * Contains the solved state configurations for all faces of a Rubik's Cube.
 * Each face is represented as a 3x3 array of piece labels in their correct positions.
 * These configurations are used to verify if the cube is in a solved state.
 */
public class SolvedCube {
    /**
     * Solved state configuration for the WHITE (up) face.
     * Piece labels represent their positions in the solved cube.
     */
    public static final String[][] WHITE = {
            {"Ac", "Ae", "Bc"},  // Top row: corner, edge, corner
            {"De", "Wm", "Be"},   // Middle row: edge, center (Wm = white middle), edge
            {"Dc", "Ce", "Cc"}    // Bottom row: corner, edge, corner
    };

    /**
     * Solved state configuration for the ORANGE (left) face.
     */
    public static final String[][] ORANGE = {
            {"Ec", "Ee", "Fc"},  // Left column: corner, edge, corner
            {"He", "Om", "Fe"},   // Middle column: edge, center (Om = orange middle), edge
            {"Hc", "Ge", "Gc"}    // Right column: corner, edge, corner
    };

    /**
     * Solved state configuration for the BLUE (back) face.
     */
    public static final String[][] BLUE = {
            {"Qc", "Qe", "Rc"},  // Top row: corner, edge, corner
            {"Te", "Bm", "Re"},   // Middle row: edge, center (Bm = blue middle), edge
            {"Tc", "Se", "Sc"}    // Bottom row: corner, edge, corner
    };

    /**
     * Solved state configuration for the RED (right) face.
     */
    public static final String[][] RED = {
            {"Mc", "Me", "Nc"},  // Left column: corner, edge, corner
            {"Pe", "Rm", "Ne"},   // Middle column: edge, center (Rm = red middle), edge
            {"Pc", "Oe", "Oc"}    // Right column: corner, edge, corner
    };

    /**
     * Solved state configuration for the GREEN (front) face.
     */
    public static final String[][] GREEN = {
            {"Ic", "Ie", "Jc"},  // Top row: corner, edge, corner
            {"Le", "Gm", "Je"},   // Middle row: edge, center (Gm = green middle), edge
            {"Lc", "Ke", "Kc"}    // Bottom row: corner, edge, corner
    };

    /**
     * Solved state configuration for the YELLOW (down) face.
     */
    public static final String[][] YELLOW = {
            {"Uc", "Ue", "Vc"},  // Top row: corner, edge, corner
            {"Xe", "Ym", "Ve"},   // Middle row: edge, center (Ym = yellow middle), edge
            {"Xc", "We", "Wc"}    // Bottom row: corner, edge, corner
    };
}