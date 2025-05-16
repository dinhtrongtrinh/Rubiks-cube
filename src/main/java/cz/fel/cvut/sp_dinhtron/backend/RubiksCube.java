// RubiksCube.java (completely refactored)
package cz.fel.cvut.sp_dinhtron.backend;

/**
 * Represents a 3x3 Rubik's Cube with all its functionality.
 * Maintains the state of all 6 faces and delegates operations to specialized classes.
 */
public class RubiksCube {
    // Cube faces - each represents one colored side of the cube
    private Face white;   // Upper face
    private Face orange;  // Left face
    private Face blue;    // Back face
    private Face red;     // Right face
    private Face green;   // Front face
    private Face yellow;  // Down face

    // Helper classes for cube operations
    private final CubeRotator rotator;    // Handles rotation logic
    private final CubeScrambler scrambler; // Handles scrambling
    private final CubePrinter printer;    // Handles visual representation

    /**
     * Constructs a new Rubik's Cube in solved state.
     * Initializes all faces with their solved positions and creates helper instances.
     */
    public RubiksCube() {
        initializeSolvedCube();
        this.rotator = new CubeRotator(this);
        this.scrambler = new CubeScrambler(this);
        this.printer = new CubePrinter();
    }

    /**
     * Initializes all cube faces with their solved state configuration.
     * Each face is created with specific piece labels representing their positions.
     */
    private void initializeSolvedCube() {
        // Initialize white face (upper face) with its piece labels
        this.white = Face.createFace(Color.WHITE, "W", new String[][]{
                {"Ac", "Ae", "Bc"}, // Top row
                {"De", "Wm", "Be"},  // Middle row (Wm = white middle)
                {"Dc", "Ce", "Cc"}   // Bottom row
        });

        // Initialize orange face (left face)
        this.orange = Face.createFace(Color.ORANGE, "O", new String[][]{
                {"Ec", "Ee", "Fc"},
                {"He", "Om", "Fe"},  // Om = orange middle
                {"Hc", "Ge", "Gc"}
        });

        // Initialize blue face (back face)
        this.blue = Face.createFace(Color.BLUE, "B", new String[][]{
                {"Qc", "Qe", "Rc"},
                {"Te", "Bm", "Re"},  // Bm = blue middle
                {"Tc", "Se", "Sc"}
        });

        // Initialize red face (right face)
        this.red = Face.createFace(Color.RED, "R", new String[][]{
                {"Mc", "Me", "Nc"},
                {"Pe", "Rm", "Ne"},  // Rm = red middle
                {"Pc", "Oe", "Oc"}
        });

        // Initialize green face (front face)
        this.green = Face.createFace(Color.GREEN, "G", new String[][]{
                {"Ic", "Ie", "Jc"},
                {"Le", "Gm", "Je"},  // Gm = green middle
                {"Lc", "Ke", "Kc"}
        });

        // Initialize yellow face (down face)
        this.yellow = Face.createFace(Color.YELLOW, "Y", new String[][]{
                {"Uc", "Ue", "Vc"},
                {"Xe", "Ym", "Ve"},  // Ym = yellow middle
                {"Xc", "We", "Wc"}
        });
    }

    /**
     * Rotates the cube using standard notation.
     * @param notation The move notation (e.g., "U", "R", "F", etc.)
     */
    public void rotate(String notation) {
        rotator.rotate(notation);
    }

    /**
     * Scrambles the cube by applying random moves.
     */
    public void scramble() {
        scrambler.scramble();
    }

    /**
     * Prints the current state of the cube to console.
     */
    public void print() {
        printer.print(this);
    }

    // ==================== FACE ACCESSORS ====================

    /**
     * @return The white (upper) face
     */
    Face getWhite() { return white; }

    /**
     * @return The orange (left) face
     */
    Face getOrange() { return orange; }

    /**
     * @return The blue (back) face
     */
    Face getBlue() { return blue; }

    /**
     * @return The red (right) face
     */
    Face getRed() { return red; }

    /**
     * @return The green (front) face
     */
    Face getGreen() { return green; }

    /**
     * @return The yellow (down) face
     */
    Face getYellow() { return yellow; }

    // ==================== FACE MUTATORS ====================
    // These are package-private to only allow modification by the rotator

    /**
     * Sets the white face (used by rotator)
     */
    void setWhite(Face face) { this.white = face; }

    /**
     * Sets the orange face (used by rotator)
     */
    void setOrange(Face face) { this.orange = face; }

    /**
     * Sets the blue face (used by rotator)
     */
    void setBlue(Face face) { this.blue = face; }

    /**
     * Sets the red face (used by rotator)
     */
    void setRed(Face face) { this.red = face; }

    /**
     * Sets the green face (used by rotator)
     */
    void setGreen(Face face) { this.green = face; }

    /**
     * Sets the yellow face (used by rotator)
     */
    void setYellow(Face face) { this.yellow = face; }

    /**
     * Checks if the cube is in solved state.
     * @return true if all faces match their solved configuration, false otherwise
     */
    public boolean isSolved() {
        return white.isSolved(SolvedCube.WHITE) &&
                orange.isSolved(SolvedCube.ORANGE) &&
                blue.isSolved(SolvedCube.BLUE) &&
                red.isSolved(SolvedCube.RED) &&
                green.isSolved(SolvedCube.GREEN) &&
                yellow.isSolved(SolvedCube.YELLOW);
    }
}