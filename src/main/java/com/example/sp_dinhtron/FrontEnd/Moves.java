package com.example.sp_dinhtron.FrontEnd;

import javafx.animation.RotateTransition;
import javafx.geometry.Point3D;
import javafx.scene.Group;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;

public class Moves {
    private final int[][][] cubieIds;
    private final Group root;
    private boolean isAnimating = false;
    private Group tempGroup = new Group();

    public Moves(int[][][] cubieIds, Group root) {
        this.cubieIds = cubieIds;
        this.root = root;
        this.root.getChildren().add(tempGroup);
        tempGroup.setVisible(false);
    }

    public void R() {
        if (isAnimating) return;
        isAnimating = true;

        // Get all cubie IDs on the right face (x = 2)
        int[] rightFaceIds = new int[9];
        int index = 0;
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                rightFaceIds[index++] = cubieIds[2][y][z];
            }
        }

        // Animate would go here (using the IDs to find visual cubies)
        // For now just update the ID array

        // Rotate the layer 90 degrees clockwise in the ID array
        int[][] layer = new int[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                layer[y][z] = cubieIds[2][y][z];
            }
        }

        int[][] rotated = rotateLayerClockwise(layer);
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                cubieIds[2][y][z] = rotated[y][z];
            }
        }

        isAnimating = false;
    }

    public void U() {
        if (isAnimating) return;
        isAnimating = true;

        // Get all cubie IDs on the up face (y = 0)
        int[] upFaceIds = new int[9];
        int index = 0;
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                upFaceIds[index++] = cubieIds[x][0][z];
            }
        }

        // Rotate the layer 90 degrees clockwise in the ID array
        int[][] layer = new int[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                layer[x][z] = cubieIds[x][0][z];
            }
        }

        int[][] rotated = new int[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                rotated[x][z] = layer[z][2 - x];
            }
        }

        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                cubieIds[x][0][z] = rotated[x][z];
            }
        }

        isAnimating = false;
    }

    private int[][] rotateLayerClockwise(int[][] layer) {
        int[][] rotated = new int[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                rotated[y][z] = layer[2 - z][y];
            }
        }
        return rotated;
    }
}