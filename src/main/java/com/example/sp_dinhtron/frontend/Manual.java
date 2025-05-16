package com.example.sp_dinhtron.frontend;

import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.paint.Color;

/**
 * The Manual class creates and displays a window with instructions
 * for interacting with the Rubik's Cube application.
 */
public class Manual {

    /**
     * Opens a new manual window showing controls and available commands.
     *
     * @param stage The JavaFX stage (window) where the manual will be displayed.
     */
    public void openManual(Stage stage) {
        // Title label with larger font
        Label title = new Label("Rubik's Cube Controls Manual");
        title.setFont(new Font(20));

        // Section header for basic moves
        Label moveLabel = new Label("Basic Moves:");

        // List of supported move commands
        Label uMove = new Label("\"R\", \"L\", \"U\", \"D\", \"F\", \"B\", " +
                "\"Rp\", \"Lp\", \"Up\", \"Dp\", \"Fp\", \"Bp\"");

        // Section header for general commands
        Label commandsLabel = new Label("Commands:");

        // Explanation of each command
        Label scrambleCmd = new Label("Scramble - Randomly scramble the cube");
        Label backCmd     = new Label("Back - Undo the last move");
        Label manCmd      = new Label("Man - Open this manual");

        // Create layout and add all labels with spacing of 10 pixels
        VBox layout = new VBox(10,
                title,
                moveLabel, uMove,
                commandsLabel, scrambleCmd, backCmd, manCmd
        );
        layout.setStyle("-fx-padding: 20; -fx-background-color: #333333;");

        // Set all label text to white for visibility on dark background
        for (var node : layout.getChildren()) {
            if (node instanceof Label) {
                ((Label) node).setTextFill(Color.WHITE);
            }
        }

        // Create and display the scene
        Scene scene = new Scene(layout, 600, 400);
        stage.setTitle("Rubik's Cube Manual");
        stage.setScene(scene);
        stage.show();
    }
}
