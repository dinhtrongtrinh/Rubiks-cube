package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;

public class Cubie {
    private static final double SIZE = 50;
    private final Group cubieGroup;
    private final int id;
    private final Color[] faceColors;

    public Cubie(int id, double xPos, double yPos, double zPos) {
        this.id = id;
        this.cubieGroup = new Group();
        this.faceColors = new Color[6];

        // Initialize with default Rubik's cube colors
        setDefaultColors();
        createFaces();

        // Position the cubie
        cubieGroup.getTransforms().add(new Translate(xPos, yPos, zPos));
    }

    private void setDefaultColors() {
        // Order: Up, Down, Front, Back, Right, Left
        faceColors[0] = Color.WHITE;    // Up
        faceColors[1] = Color.YELLOW;   // Down
        faceColors[2] = Color.RED;      // Front
        faceColors[3] = Color.ORANGE;   // Back
        faceColors[4] = Color.BLUE;     // Right
        faceColors[5] = Color.GREEN;    // Left
    }

    private void createFaces() {
        double faceThickness = 1.0;

        // Create 6 faces with different colors
        Box upFace = createFace(SIZE, faceThickness, SIZE, faceColors[0]);
        upFace.setTranslateY(-SIZE/2 + faceThickness/2);

        Box downFace = createFace(SIZE, faceThickness, SIZE, faceColors[1]);
        downFace.setTranslateY(SIZE/2 - faceThickness/2);

        Box frontFace = createFace(SIZE, SIZE, faceThickness, faceColors[2]);
        frontFace.setTranslateZ(-SIZE/2 + faceThickness/2);

        Box backFace = createFace(SIZE, SIZE, faceThickness, faceColors[3]);
        backFace.setTranslateZ(SIZE/2 - faceThickness/2);

        Box rightFace = createFace(faceThickness, SIZE, SIZE, faceColors[4]);
        rightFace.setTranslateX(-SIZE/2 + faceThickness/2);

        Box leftFace = createFace(faceThickness, SIZE, SIZE, faceColors[5]);
        leftFace.setTranslateX(SIZE/2 - faceThickness/2);

        cubieGroup.getChildren().addAll(upFace, downFace, frontFace, backFace, rightFace, leftFace);
    }

    private Box createFace(double w, double h, double d, Color color) {
        Box face = new Box(w, h, d);
        PhongMaterial material = new PhongMaterial();
        material.setDiffuseColor(color);
        face.setMaterial(material);
        return face;
    }

    public Group getCubieGroup() {
        return cubieGroup;
    }

    public int getId() {
        return id;
    }
}