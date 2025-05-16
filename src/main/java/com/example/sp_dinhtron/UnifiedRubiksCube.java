package com.example.sp_dinhtron;

import com.example.sp_dinhtron.backend.RubiksCube;
import com.example.sp_dinhtron.frontend.RubiksCube3D;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Scanner;

/**
 * UnifiedRubiksCube is a JavaFX application that combines a 2D and 3D Rubik's Cube implementation.
 * It allows interactive manipulation of the cube both through a 3D graphical interface and a console-based controller.
 */
public class UnifiedRubiksCube extends Application {

    private RubiksCube cube2D; // Handles the 2D backend logic of the cube
    private RubiksCube3D cube3D; // Handles the 3D visualization and interactions
    private Thread consoleThread; // Thread for console input handling
    private volatile boolean running = true; // Indicates if the application is running
    private MouseEvent event; // Captures mouse events for handling input

    /**
     * Main method that launches the JavaFX application.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        launch(args);
    }

    /**
     * Initializes and starts the JavaFX application.
     *
     * @param stage The primary stage for the application UI.
     */
    @Override
    public void start(Stage stage) {
        // Initialize both cube versions
        cube2D = new RubiksCube();
        Pane pane = new Pane();
        pane.styleProperty().set("-fx-background-color: transparent;");
        cube3D = new RubiksCube3D(pane);

        // Set up a move listener to synchronize 3D moves with 2D logic
        cube3D.setMoveListener(move -> {
            cube2D.rotate(move);         // Update 2D backend logic
            cube2D.print();              // Print the updated 2D cube to console
            if (cube2D.isSolved()) {     // Check if the cube is solved
                System.out.println("Cube is solved!");
            }
        });

        // Set up JavaFX scene
        Scene scene = new Scene(pane, 800, 600, true);
        scene.setFill(Color.GRAY);

        // Configure a 3D perspective camera
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-900);
        camera.setNearClip(0.1);
        camera.setFarClip(10000.0);
        camera.setTranslateY(0);
        scene.setCamera(camera);

        stage.setScene(scene);
        stage.setTitle("3D Rubik's Cube");
        stage.show();

        // Add mouse event handlers for 3D cube manipulation
        scene.addEventHandler(MouseEvent.MOUSE_PRESSED, event -> cube3D.handleMousePressed(event));
        scene.addEventHandler(MouseEvent.MOUSE_DRAGGED, event -> cube3D.handleMouseDragged(event));

        // Start a thread for console-based user input
        startConsoleThread();

        // Handle cleanup when the application is closed
        stage.setOnCloseRequest(e -> stopApplication());
    }

    /**
     * Starts a new thread to handle user input from the console.
     */
    private void startConsoleThread() {
        consoleThread = new Thread(() -> {
            Scanner scanner = new Scanner(System.in);
            System.out.println("Rubik's Cube Controller (Type moves or 'exit' to quit)");
            cube2D.print();
            while (running) {
                String input = scanner.nextLine().trim();

                if ("exit".equalsIgnoreCase(input)) {
                    stopApplication();
                    break;
                }
                if (!input.isEmpty()) {
                    processMoves(input);
                }
            }
            scanner.close();
        });
        consoleThread.start();
    }

    /**
     * Processes a sequence of moves entered via the console and updates the 3D and 2D cubes.
     *
     * @param movesInput A string containing the moves, separated by spaces.
     */
    private void processMoves(String movesInput) {
        String[] moves = movesInput.split("\\s+");

        for (String move : moves) {

            // Update 3D cube on the JavaFX thread
            Platform.runLater(() -> {
                cube3D.rotate(move);
            });

            // Add a delay between moves for smooth animations
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Stops the application, including the console thread and JavaFX runtime.
     * Ensures proper cleanup before the application exits.
     */
    private void stopApplication() {
        running = false;
        if (consoleThread != null) {
            consoleThread.interrupt();
        }
        Platform.exit();
    }
}