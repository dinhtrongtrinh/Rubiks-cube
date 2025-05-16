package com.example.sp_dinhtron.frontend;

import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.util.Collections;
import java.util.LinkedList;
import java.util.logging.Logger;

/**
 * Handles user input for cube actions via a graphical TextArea.
 * Supports move commands, scrambling the cube, undoing moves, and opening a manual.
 * Processes input on ENTER key press and delegates actions to appropriate handlers.
 */
public class ActionInput {
    // Logger for tracking user inputs and actions
    private static final Logger logger = Logger.getLogger(ActionInput.class.getName());

    // Text area for user to enter move commands
    private final TextArea textArea;

    // Stores all moves entered by the user for tracking and undo functionality
    private final LinkedList<String> moves = new LinkedList<>();

    // Utility for executing and undoing moves on the cube
    private final MoveUndo3D moveUndo = new MoveUndo3D();

    // Utility to generate and apply a randomized cube scramble
    private final CubeScrambler cubeScrambler = new CubeScrambler();

    // Reference to the manual display handler
    private final Manual manual = new Manual();

    /**
     * Initializes the ActionInput interface and sets up event handling for user commands.
     *
     * @param parent The JavaFX Pane to which the input field is added.
     * @param cube   The Rubik's Cube instance on which the commands operate.
     */
    public ActionInput(Pane parent, RubiksCube3D cube) {
        // Create and configure the TextArea for user input
        textArea = new TextArea();
        textArea.setPromptText("Enter moves like: U R Up Rp D F Bp\nCommands: Scramble, Back, Man");
        textArea.setStyle("-fx-control-inner-background: #333333; -fx-text-fill: white;");

        // Set the position and size of the text area within the parent Pane
        textArea.setLayoutX(-200);      // Negative X to offset into visible area if necessary
        textArea.setLayoutY(200);       // Y position on screen
        textArea.setPrefWidth(400);     // Width of the input box
        textArea.setPrefHeight(60);     // Height of the input box

        // Define the action when the ENTER key is pressed while focused on the text area
        textArea.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case ENTER -> {
                    // Prevent default ENTER behavior (like adding new lines)
                    e.consume();

                    // Retrieve and trim the user input
                    String notation = textArea.getText().trim();
                    logger.info("Input received: " + notation);

                    // Handle specific commands
                    if (notation.equalsIgnoreCase("Scramble")) {
                        // Scramble the cube and clear input
                        logger.info("Scrambling the cube...");
                        cubeScrambler.scrambleAnimated(cube);
                        textArea.clear();
                    }
                    else if (notation.equalsIgnoreCase("Back")) {
                        // Undo the last move if available
                        if (!moves.isEmpty()) {
                            logger.info("Undoing last move: " + moves.getLast());
                            moveUndo.goingBack(moves, cube);
                        } else {
                            logger.warning("No moves to undo.");
                        }
                        textArea.clear();
                    }
                    else if (notation.equalsIgnoreCase("Man")) {
                        // Open the manual in a new window
                        logger.info("Opening manual...");
                        Stage manualStage = new Stage();
                        manual.openManual(manualStage);
                        textArea.clear();
                    }
                    else if (!notation.isEmpty()) {
                        // Parse and apply user-entered cube moves
                        String[] individualMoves = notation.split("\\s+"); // Split input by whitespace
                        Collections.addAll(moves, individualMoves);       // Add moves to history
                        logger.info("Performing moves: " + notation);
                        moveUndo.runMovesWithDelay(notation, cube);       // Execute moves with animation
                        textArea.clear();                                  // Clear input
                    } else {
                        // Log empty input (only spaces or no text)
                        logger.fine("Empty input received.");
                    }
                }
            }
        });

        // Add the configured text area to the parent container
        parent.getChildren().add(textArea);
    }
}
