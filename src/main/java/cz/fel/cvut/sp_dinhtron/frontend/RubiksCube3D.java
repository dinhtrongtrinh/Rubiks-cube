package cz.fel.cvut.sp_dinhtron.frontend;

import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/**
 * The RubiksCube3D class represents a 3D visualization of a Rubik's Cube.
 * It handles the initialization, rendering, rotation, and user interaction for the cube.
 */
public class RubiksCube3D {

    private Moves moves = null;
    private final CubeRotator3D rotator;
    private final Group root = new Group();
    private final Cubie[][][] cubies = new Cubie[3][3][3];
    private final int[][][] cubieIds = new int[3][3][3];
    private final Map<Integer, Cubie> idToCubie = new HashMap<>();
    private final Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
    private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);
    private final MouseDragging mouseDragging;

    private Consumer<String> moveListener; // To notify an external listener of moves

    /**
     * Constructs a new RubiksCube3D instance.
     *
     * @param parent The parent Pane where the Rubik's Cube will be displayed.
     */
    public RubiksCube3D(Pane parent) {
        this.moves = new Moves(cubies, root);
        this.rotator = new CubeRotator3D(this.moves);
        root.getTransforms().addAll(xRotate, yRotate);
        this.mouseDragging = new MouseDragging(root);

        // Initialize cube components and setup interaction
        initializeCube();
        setupMouseControls();

        parent.getChildren().add(root);
        new ActionInput(parent, this);
    }

    /**
     * Sets a listener to receive notifications when a move is performed.
     *
     * @param listener A Consumer that accepts a move string.
     */
    public void setMoveListener(Consumer<String> listener) {
        this.moveListener = listener;
    }

    /**
     * Rotates a specified face of the Rubik's Cube based on the given move.
     *
     * @param move The string representation of the move (e.g., "U", "R", "D").
     */
    public void rotate(String move) {
        switch (move.toUpperCase()) {
            case "U" -> rotator.U();
            case "R" -> rotator.R();
            case "L" -> rotator.L();
            case "D" -> rotator.D();
            case "F" -> rotator.F();
            case "B" -> rotator.B();
            case "UP" -> rotator.UPrime();
            case "RP" -> rotator.RPrime();
            case "LP" -> rotator.LPrime();
            case "DP" -> rotator.DPrime();
            case "FP" -> rotator.FPrime();
            case "BP" -> rotator.BPrime();
            default -> {
                System.out.println("Unknown move: " + move);
                return; // Don't notify listener on invalid input
            }
        }

        // Notify the listener of the move
        if (moveListener != null) {
            moveListener.accept(move);
        }
    }

    /**
     * Initializes the 3D structure of the Rubik's Cube and assigns colors to stickers.
     */
    private void initializeCube() {
        double spacing = 55;

        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    int id = x * 100 + y * 10 + z;

                    double posX = (x - 1) * spacing;
                    double posY = (y - 1) * spacing;
                    double posZ = (z - 1) * spacing;

                    Cubie cubie = new Cubie(id, posX, posY, posZ);

                    // Assign color to stickers based on position
                    if (y == 0) cubie.setStickerColor(Cubie.Face.UP, Color.WHITE);
                    if (y == 2) cubie.setStickerColor(Cubie.Face.DOWN, Color.YELLOW);
                    if (x == 0) cubie.setStickerColor(Cubie.Face.LEFT, Color.ORANGE);
                    if (x == 2) cubie.setStickerColor(Cubie.Face.RIGHT, Color.RED);
                    if (z == 0) cubie.setStickerColor(Cubie.Face.FRONT, Color.GREEN);
                    if (z == 2) cubie.setStickerColor(Cubie.Face.BACK, Color.BLUE);

                    cubies[x][y][z] = cubie;
                    cubieIds[x][y][z] = id;
                    idToCubie.put(id, cubie);

                    // Add cubie to the root group for rendering
                    root.getChildren().add(cubie.getCubieGroup());
                }
            }
        }
    }

    /**
     * Sets up mouse controls for interacting with the Rubik's Cube.
     */
    private void setupMouseControls() {
        root.setOnMousePressed(this::handleMousePressed);
        root.setOnMouseDragged(this::handleMouseDragged);
    }

    /**
     * Handles mouse press events for initiating dragging.
     *
     * @param event The MouseEvent triggered by mouse pressing.
     */
    public void handleMousePressed(MouseEvent event) {
        mouseDragging.handleMousePressed(event);
    }

    /**
     * Handles mouse drag events for rotating the cube interactively.
     *
     * @param event The MouseEvent triggered by mouse dragging.
     */
    public void handleMouseDragged(MouseEvent event) {
        mouseDragging.handleMouseDragged(event);
    }

    /**
     * Retrieves the current 3D array of cubie IDs.
     *
     * @return A 3D array of integers representing cubie IDs.
     */
    public int[][][] getCubieIds() {
        return cubieIds;
    }

    /**
     * Retrieves a Cubie instance by its ID.
     *
     * @param id The ID of the Cubie.
     * @return The Cubie instance with the given ID, or null if not found.
     */
    public Cubie getCubieById(int id) {
        return idToCubie.get(id);
    }

    /**
     * Prints the current state of the Rubik's Cube in the console.
     * Each layer is displayed separately along with their IDs.
     */
    public void printCubeState() {
        System.out.println();
        System.out.println();
        for (int y = 0; y < 3; y++) {
            System.out.println("Layer y=" + y);
            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    System.out.printf("%03d ", cubieIds[x][y][z]);
                }
                System.out.println();
            }
        }
    }
}