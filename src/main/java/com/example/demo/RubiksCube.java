// RubiksCube.java (completely refactored)
package com.example.demo;

import java.util.Arrays;

public class RubiksCube {
    private Face white;
    private Face orange;
    private Face blue;
    private Face red;
    private Face green;
    private Face yellow;

    private final CubeRotator rotator;
    private final CubeScrambler scrambler;
    private final CubePrinter printer;

    public RubiksCube() {
        initializeSolvedCube();
        this.rotator = new CubeRotator(this);
        this.scrambler = new CubeScrambler(this);
        this.printer = new CubePrinter();
    }

    private void initializeSolvedCube() {
        this.white = Face.createFace(Color.WHITE, "W", new String[][]{
                {"Ac", "Ae", "Bc"}, {"De", "Wm", "Be"}, {"Dc", "Ce", "Cc"}
        });
        this.orange = Face.createFace(Color.ORANGE, "O", new String[][]{
                {"Ec", "Ee", "Fc"}, {"He", "Om", "Fe"}, {"Hc", "Ge", "Gc"}
        });
        this.blue = Face.createFace(Color.BLUE, "B", new String[][]{
                {"Qc", "Qe", "Rc"}, {"Te", "Bm", "Re"}, {"Tc", "Se", "Sc"}
        });
        this.red = Face.createFace(Color.RED, "R", new String[][]{
                {"Mc", "Me", "Nc"}, {"Pe", "Rm", "Ne"}, {"Pc", "Oe", "Oc"}
        });
        this.green = Face.createFace(Color.GREEN, "G", new String[][]{
                {"Ic", "Ie", "Jc"}, {"Le", "Gm", "Je"}, {"Lc", "Ke", "Kc"}
        });
        this.yellow = Face.createFace(Color.YELLOW, "Y", new String[][]{
                {"Uc", "Ue", "Vc"}, {"Xe", "Ym", "Ve"}, {"Xc", "We", "Wc"}
        });
    }

    public void rotate(String notation) {
        rotator.rotate(notation);
    }

    public void scramble() {
        scrambler.scramble();
    }

    public void print() {
        printer.print(this);
    }

    // Getters for faces
    Face getWhite() { return white; }
    Face getOrange() { return orange; }
    Face getBlue() { return blue; }
    Face getRed() { return red; }
    Face getGreen() { return green; }
    Face getYellow() { return yellow; }

    // Package-private setters for rotator
    void setWhite(Face face) { this.white = face; }
    void setOrange(Face face) { this.orange = face; }
    void setBlue(Face face) { this.blue = face; }
    void setRed(Face face) { this.red = face; }
    void setGreen(Face face) { this.green = face; }
    void setYellow(Face face) { this.yellow = face; }

    boolean isSolved() {
        return white.isSolved(SolvedCube.WHITE) &&
                orange.isSolved(SolvedCube.ORANGE) &&
                blue.isSolved(SolvedCube.BLUE) &&
                red.isSolved(SolvedCube.RED) &&
                green.isSolved(SolvedCube.GREEN) &&
                yellow.isSolved(SolvedCube.YELLOW);
    }
}