package cz.fel.cvut.sp_dinhtron.backend;

import cz.fel.cvut.sp_dinhtron.frontend.MoveExecutor;
import java.util.LinkedList;

/**
 * Handles undo functionality for Rubik's Cube moves.
 * Extends MoveExecutor to leverage existing move execution infrastructure.
 */
public class MoveUndo extends MoveExecutor {

    /**
     * Undoes the last move from the move history.
     * @param moves LinkedList containing the move history
     * @param cube The RubiksCube to operate on
     */
    public void goingBack(LinkedList<String> moves, RubiksCube cube) {
        // Early return if no moves to undo
        if (moves.isEmpty()) {
            return;
        }

        // Retrieve and remove the last move from history
        String lastMove = moves.removeLast();
        System.out.println("Undoing move: " + lastMove);  // Debug logging

        // Calculate the inverse move needed to undo the last move
        String inverseMove = switch (lastMove) {
            // Standard moves and their prime counterparts
            case "U" -> "UP";   // Up clockwise → Up counter-clockwise
            case "D" -> "DP";   // Down clockwise → Down counter-clockwise
            case "L" -> "LP";   // Left clockwise → Left counter-clockwise
            case "R" -> "RP";   // Right clockwise → Right counter-clockwise
            case "F" -> "FP";   // Front clockwise → Front counter-clockwise
            case "B" -> "BP";   // Back clockwise → Back counter-clockwise

            // Prime moves and their standard counterparts
            case "UP" -> "U";   // Up counter-clockwise → Up clockwise
            case "DP" -> "D";   // Down counter-clockwise → Down clockwise
            case "LP" -> "L";   // Left counter-clockwise → Left clockwise
            case "RP" -> "R";   // Right counter-clockwise → Right clockwise
            case "FP" -> "F";   // Front counter-clockwise → Front clockwise
            case "BP" -> "B";   // Back counter-clockwise → Back clockwise

            // Double moves (180°) are their own inverse
            case "U2", "D2", "L2", "R2", "F2", "B2" -> lastMove;

            // Unknown move (should theoretically never happen)
            default -> null;
        };

        // Execute the inverse move if valid
        if (inverseMove != null) {
            runMovesWithDelay(inverseMove, cube);  // Apply the inverse move
        }
    }

    /**
     * Executes a move on the cube (can be overridden for animation support).
     * Currently applies moves immediately without delay.
     * @param move The move notation to execute
     * @param cube The RubiksCube to operate on
     */
    public void runMovesWithDelay(String move, RubiksCube cube) {
        // Base implementation - apply move directly
        // Can be overridden to add animation delays if needed
        cube.rotate(move);
    }
}