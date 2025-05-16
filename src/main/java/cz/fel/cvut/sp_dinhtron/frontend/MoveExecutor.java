package cz.fel.cvut.sp_dinhtron.frontend;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

/**
 * MoveExecutor provides functionality to execute a sequence of cube moves,
 * either immediately or with a delay using JavaFX animation.
 */
public class MoveExecutor {

    /**
     * Executes the provided move sequence on the cube, animating each move with a delay.
     *
     * @param input The string of moves (e.g., "R U Rp Up F D")
     * @param cube  The Rubik's Cube object to apply the moves on
     */
    protected void runMovesWithDelay(String input, RubiksCube3D cube) {
        // If input is null or empty, nothing to do
        if (input == null || input.trim().isEmpty()) {
            return;
        }

        // Split the input string into individual moves using whitespace
        String[] moves = input.trim().split("\\s+");

        // If there's only one move, execute it immediately
        if (moves.length == 1) {
            String move = moves[0].toUpperCase();  // Normalize to uppercase
            cube.rotate(move);                    // Apply move instantly
            return;
        }

        // Prepare a timeline to animate multiple moves with a delay
        Timeline timeline = new Timeline();
        Duration delay = Duration.ZERO;               // Initial delay (0 ms)
        Duration step = Duration.millis(1000);        // 1000 ms delay between moves

        // Loop through all moves
        for (String move : moves) {
            final String currentMove = move.toUpperCase();  // Normalize to uppercase

            // Create a keyframe to execute the move at the current delay
            KeyFrame frame = new KeyFrame(delay, e -> {
                cube.rotate(currentMove);  // Apply the move
            });

            timeline.getKeyFrames().add(frame);  // Add the frame to the timeline
            delay = delay.add(step);             // Increment delay for next move
        }

        timeline.play();  // Start the animation timeline
    }
}
