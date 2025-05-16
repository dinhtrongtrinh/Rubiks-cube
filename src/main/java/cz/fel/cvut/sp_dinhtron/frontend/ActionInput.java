package cz.fel.cvut.sp_dinhtron.frontend;

import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.Collections;
import java.util.LinkedList;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Handles user input for cube actions via a graphical TextArea.
 * Supports move commands, scrambling the cube, undoing moves, opening a manual,
 * and controlling logging levels.
 */
public class ActionInput {
    private static final Logger logger = Logger.getLogger(ActionInput.class.getName());
    private final TextArea textArea;
    private final LinkedList<String> moves = new LinkedList<>();
    private final MoveUndo3D moveUndo = new MoveUndo3D();
    private final CubeScrambler cubeScrambler = new CubeScrambler();
    private final Manual manual = new Manual();

    public ActionInput(Pane parent, RubiksCube3D cube) {
        textArea = new TextArea();
        // Updated prompt text with new LogLevel command
        textArea.setPromptText("Enter moves like: U R Up Rp D F Bp\nCommands: Scramble, Back, Man, LogLevel [OFF/INFO/FINE]");
        textArea.setStyle("-fx-control-inner-background: #333333; -fx-text-fill: white;");
        textArea.setLayoutX(-200);
        textArea.setLayoutY(200);
        textArea.setPrefWidth(400);
        textArea.setPrefHeight(60);

        textArea.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case ENTER -> {
                    e.consume();
                    String notation = textArea.getText().trim();
                    logger.info("Input received: " + notation);

                    // Handle LogLevel command first
                    if (notation.matches("^LogLevel\\s+(OFF|WARNING|INFO)$")) {
                        handleLogLevelCommand(notation);
                    }
                    else if (notation.equalsIgnoreCase("Scramble")) {
                        logger.info("Scrambling the cube...");
                        cubeScrambler.scrambleAnimated(cube);
                        textArea.clear();
                    }
                    else if (notation.equalsIgnoreCase("Back")) {
                        if (!moves.isEmpty()) {
                            logger.info("Undoing last move: " + moves.getLast());
                            moveUndo.goingBack(moves, cube);
                        } else {
                            logger.warning("No moves to undo.");
                        }
                        textArea.clear();
                    }
                    else if (notation.equalsIgnoreCase("Man")) {
                        logger.info("Opening manual...");
                        Stage manualStage = new Stage();
                        manual.openManual(manualStage);
                        textArea.clear();
                    }
                    else if (!notation.isEmpty()) {
                        String[] individualMoves = notation.split("\\s+");
                        Collections.addAll(moves, individualMoves);
                        logger.info("Performing moves: " + notation);
                        moveUndo.runMovesWithDelay(notation, cube);
                        textArea.clear();
                    } else {
                        logger.info("Empty input received.");
                    }
                }
            }
        });

        parent.getChildren().add(textArea);

        // Initialize logging configuration
        initializeLogging();
    }

    private void handleLogLevelCommand(String command) {
        String levelStr = command.split("\\s+")[1].toUpperCase();
        Level level = Level.parse(levelStr);

        // Set level for all loggers in the application
        Logger rootLogger = Logger.getLogger("");
        rootLogger.setLevel(level);
        for (Handler handler : rootLogger.getHandlers()) {
            handler.setLevel(level);
        }

        logger.info("Logging level set to: " + level);
        textArea.clear();
    }

    private void initializeLogging() {
        // Check for system property first
        String logLevel = System.getProperty("log.level");
        if (logLevel != null) {
            try {
                Level level = Level.parse(logLevel.toUpperCase());
                Logger.getLogger("").setLevel(level);
                logger.info("Logging initialized from system property: " + level);
                return;
            } catch (IllegalArgumentException e) {
                logger.warning("Invalid log.level system property value: " + logLevel);
            }
        }

        // Default logging configuration
        Logger.getLogger("").setLevel(Level.INFO);
    }
}