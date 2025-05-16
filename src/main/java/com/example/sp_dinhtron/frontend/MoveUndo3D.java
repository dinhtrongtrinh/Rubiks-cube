package com.example.sp_dinhtron.frontend;

import java.util.LinkedList;

/**
 * The MoveUndo3D class extends MoveExecutor and provides a method to undo the last move performed
 * on a 3D Rubik's Cube. It translates moves into their reverse counterparts and applies them to the cube.
 */
public class MoveUndo3D extends MoveExecutor {

    /**
     * Undoes the last move performed on a 3D Rubik's Cube.
     *
     * @param moves A linked list of moves performed. The method retrieves the last move from this list.
     * @param cube  The 3D Rubik's Cube instance on which the reverse move is applied.
     */
    public void goingBack(LinkedList<String> moves, RubiksCube3D cube) {
        // If no moves are present in the list, return immediately.
        if (moves.isEmpty()) return;

        // Remove the last move from the list.
        String lastMove = moves.removeLast();
        System.out.println("Going back to: " + lastMove);

        // Switch-case to apply the corresponding reverse move.
        switch (lastMove) {
            case "U": runMovesWithDelay("UP", cube); break; // Reverse of U is UP
            case "D": runMovesWithDelay("DP", cube); break; // Reverse of D is DP
            case "L": runMovesWithDelay("LP", cube); break; // Reverse of L is LP
            case "R": runMovesWithDelay("RP", cube); break; // Reverse of R is RP
            case "F": runMovesWithDelay("FP", cube); break; // Reverse of F is FP
            case "B": runMovesWithDelay("BP", cube); break; // Reverse of B is BP
            case "UP": runMovesWithDelay("U", cube); break; // Reverse of UP is U
            case "DP": runMovesWithDelay("D", cube); break; // Reverse of DP is D
            case "LP": runMovesWithDelay("L", cube); break; // Reverse of LP is L
            case "RP": runMovesWithDelay("R", cube); break; // Reverse of RP is R
            case "FP": runMovesWithDelay("F", cube); break; // Reverse of FP is F
            case "BP": runMovesWithDelay("B", cube); break; // Reverse of BP is B
            case "U2": runMovesWithDelay("U2", cube); break; // Reverse of U2 is U2 (180° rotations are symmetrical)
            case "D2": runMovesWithDelay("D2", cube); break; // Reverse of D2 is D2
            case "L2": runMovesWithDelay("L2", cube); break; // Reverse of L2 is L2
            case "R2": runMovesWithDelay("R2", cube); break; // Reverse of R2 is R2
            case "F2": runMovesWithDelay("F2", cube); break; // Reverse of F2 is F2
            case "B2": runMovesWithDelay("B2", cube); break; // Reverse of B2 is B2
            default: break; // Ignore invalid or unknown moves
        }
    }
}