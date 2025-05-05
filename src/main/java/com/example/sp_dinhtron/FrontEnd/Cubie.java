package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Translate;

public class Cubie {
    // Size of each small cube piece
    private static final double SIZE = 50;

    // JavaFX container for all faces
    private final Group cubieGroup;

    // Array for the 6 colored faces
    private final Box[] faces = new Box[6];

    // Unique ID (like 000, 010, 222)
    private final int id;

    // Constructor creates cubie with ID at position
    public Cubie(int id, double xPos, double yPos, double zPos) {
        this.id = id;
        this.cubieGroup = new Group();
        createFaces();
        cubieGroup.getTransforms().add(new Translate(xPos, yPos, zPos));
    }

    // Builds all six colored faces
    private void createFaces() {
        double thickness = 1.0;
        Color[] colors = {
                Color.WHITE, Color.YELLOW, // Up/Down
                Color.RED, Color.ORANGE,  // Front/Back
                Color.BLUE, Color.GREEN   // Right/Left
        };

        // Create each face with position and color
        faces[0] = createFace(SIZE, thickness, SIZE, colors[0], 0, -SIZE/2, 0); // Up
        faces[1] = createFace(SIZE, thickness, SIZE, colors[1], 0, SIZE/2, 0);  // Down
        faces[2] = createFace(SIZE, SIZE, thickness, colors[2], 0, 0, -SIZE/2); // Front
        faces[3] = createFace(SIZE, SIZE, thickness, colors[3], 0, 0, SIZE/2);  // Back
        faces[4] = createFace(thickness, SIZE, SIZE, colors[4], -SIZE/2, 0, 0); // Right
        faces[5] = createFace(thickness, SIZE, SIZE, colors[5], SIZE/2, 0, 0);  // Left

        cubieGroup.getChildren().addAll(faces);
    }

    // Helper to create one face
    private Box createFace(double w, double h, double d, Color color,
                           double x, double y, double z) {
        Box face = new Box(w, h, d);
        face.setMaterial(new PhongMaterial(color));
        face.setTranslateX(x);
        face.setTranslateY(y);
        face.setTranslateZ(z);
        return face;
    }

    // Getter methods
    public Group getCubieGroup() { return cubieGroup; }
    public int getId() { return id; }
}