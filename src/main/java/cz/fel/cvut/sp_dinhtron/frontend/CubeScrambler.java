package cz.fel.cvut.sp_dinhtron.frontend;

/**
 * Handles scrambling of the Rubik's Cube by executing a randomized sequence of valid moves.
 * This class extends {@link MoveExecutor} to reuse the move execution and delay logic.
 */
public class CubeScrambler extends MoveExecutor {

    /**
     * Array of all possible scramble moves.
     * Includes both clockwise and counter-clockwise (denoted with 'p') rotations.
     */
    private static final String[] SCRAMBLE_MOVES = {
            "R", "L", "U", "D", "F", "B",     // Clockwise moves
            "Rp", "Lp", "Up", "Dp", "Fp", "Bp" // Counter-clockwise moves
    };

    /**
     * Scrambles the given Rubik's Cube by performing 20 random moves from the {@code SCRAMBLE_MOVES} set.
     * Each move is executed with animation using the {@code runMovesWithDelay} method.
     *
     * @param cube The {@link RubiksCube3D} instance to be scrambled.
     */
    public void scrambleAnimated(RubiksCube3D cube) {
        // StringBuilder to accumulate the sequence of moves
        StringBuilder scrambleSequence = new StringBuilder();

        // Generate 20 random moves for scrambling
        for (int i = 0; i < 20; i++) {
            int randomIndex = (int) (Math.random() * SCRAMBLE_MOVES.length);
            scrambleSequence.append(SCRAMBLE_MOVES[randomIndex]).append(" ");
        }

        // Print the generated scramble sequence to the console
        System.out.println(scrambleSequence.toString().trim());

        // Execute the scramble sequence with delay for animation
        runMovesWithDelay(scrambleSequence.toString().trim(), cube);
    }
}
