package cz.fel.cvut.sp_dinhtron.frontend;

/**
 * A high-level interface for rotating the 3D Rubik's Cube.
 * This class acts as a simplified command handler for performing cube moves.
 * It delegates the actual move logic to the {@link Moves} class.
 *
 * Each method corresponds to a face rotation, either clockwise or counter-clockwise (denoted by "Prime").
 */
public class CubeRotator3D {

    // Reference to the underlying move logic handler
    private final Moves moves;

    /**
     * Constructs a CubeRotator3D object with a given Moves handler.
     *
     * @param moves The Moves object responsible for animating or executing cube rotations.
     */
    public CubeRotator3D(Moves moves) {
        this.moves = moves;
    }

    // === Clockwise Face Rotations ===

    /**
     * Performs a clockwise rotation of the Up (U) face.
     */
    public void U() {
        moves.U(() -> {});
    }

    /**
     * Performs a clockwise rotation of the Right (R) face.
     */
    public void R() {
        moves.R(() -> {});
    }

    /**
     * Performs a clockwise rotation of the Left (L) face.
     */
    public void L() {
        moves.L(() -> {});
    }

    /**
     * Performs a clockwise rotation of the Front (F) face.
     */
    public void F() {
        moves.F(() -> {});
    }

    /**
     * Performs a clockwise rotation of the Back (B) face.
     */
    public void B() {
        moves.B(() -> {});
    }

    /**
     * Performs a clockwise rotation of the Down (D) face.
     */
    public void D() {
        moves.D(() -> {});
    }

    // === Counter-Clockwise Face Rotations (denoted with Prime) ===

    /**
     * Performs a counter-clockwise rotation of the Up (U') face.
     */
    public void UPrime() {
        moves.UPrime(() -> {});
    }

    /**
     * Performs a counter-clockwise rotation of the Right (R') face.
     */
    public void RPrime() {
        moves.RPrime(() -> {});
    }

    /**
     * Performs a counter-clockwise rotation of the Left (L') face.
     */
    public void LPrime() {
        moves.LPrime(() -> {});
    }

    /**
     * Performs a counter-clockwise rotation of the Front (F') face.
     */
    public void FPrime() {
        moves.FPrime(() -> {});
    }

    /**
     * Performs a counter-clockwise rotation of the Back (B') face.
     */
    public void BPrime() {
        moves.BPrime(() -> {});
    }

    /**
     * Performs a counter-clockwise rotation of the Down (D') face.
     */
    public void DPrime() {
        moves.DPrime(() -> {});
    }
}
