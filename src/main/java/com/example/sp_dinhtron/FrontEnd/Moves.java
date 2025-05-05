package com.example.sp_dinhtron.FrontEnd;

import javafx.animation.RotateTransition;
import javafx.application.Platform;
import javafx.geometry.Point3D;
import javafx.scene.Group;
import javafx.scene.transform.Rotate;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

public class Moves {
    private final RubiksCube3D cube3D;
    private boolean isAnimating = false;
    private final Group tempGroup = new Group();

    public Moves(RubiksCube3D cube3D) {
        this.cube3D = cube3D;
        cube3D.getRoot().getChildren().add(tempGroup);
        tempGroup.setVisible(false);
    }

    public void U() {
        if (isAnimating) return;
        isAnimating = true;

        // 1. Get current IDs from top face
        List<Integer> idsToRotate = new ArrayList<>();
        int[][] topFace = cube3D.getTopFaceIds();
        for (int[] row : topFace) {
            for (int id : row) {
                idsToRotate.add(id);
            }
        }

        // 2. Animate using IDs
        animateRotation(idsToRotate, Rotate.Y_AXIS, 90, () -> {
            // 3. Get current top face IDs
            int[][] currentIds = cube3D.getTopFaceIds();
            int[][][] cubieIds = cube3D.getCubieIds();

            // 4. Rotate face (clockwise) - optimized version
            // Corners rotation
            int temp = cubieIds[0][0][0];
            cubieIds[0][0][0] = cubieIds[2][0][0];
            cubieIds[2][0][0] = cubieIds[2][0][2];
            cubieIds[2][0][2] = cubieIds[0][0][2];
            cubieIds[0][0][2] = temp;

            // Edges rotation
            temp = cubieIds[1][0][0];
            cubieIds[1][0][0] = cubieIds[2][0][1];
            cubieIds[2][0][1] = cubieIds[1][0][2];
            cubieIds[1][0][2] = cubieIds[0][0][1];
            cubieIds[0][0][1] = temp;

            isAnimating = false;
        });
    }

    public void R() {
        if (isAnimating) return;
        isAnimating = true;

        // 1. Get current IDs from right face using getRightFaceIds()
        int[][] rightFaceIds = cube3D.getRightFaceIds();
        List<Integer> idsToRotate = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                idsToRotate.add(rightFaceIds[x][y]);
            }
        }

        // 2. Animate using IDs
        animateRotation(idsToRotate, Rotate.X_AXIS, -90, () -> {
            // 3. Get cubie IDs
            int[][][] cubieIds = cube3D.getCubieIds();

            // 4. Rotate edges (middle layer)
            int temp = cubieIds[1][2][0]; // Store front-top-right
            cubieIds[1][2][0] = cubieIds[0][2][1];
            cubieIds[0][2][1] = cubieIds[1][2][2];
            cubieIds[1][2][2] = cubieIds[2][2][1];
            cubieIds[2][2][1] = temp;

            // 5. Rotate corners
            temp = cubieIds[0][2][0];
            cubieIds[0][2][0] = cubieIds[0][2][2];
            cubieIds[0][2][2] = cubieIds[2][2][2];
            cubieIds[2][2][2] = cubieIds[2][2][0];
            cubieIds[2][2][0] = temp;

            isAnimating = false;
        });
    }

    // Helper to get face IDs (either by y-level or x-level)
    private List<Integer> getFaceIds(int level, boolean isYLevel) {
        List<Integer> ids = new ArrayList<>();
        for (int a = 0; a < 3; a++) {
            for (int b = 0; b < 3; b++) {
                if (isYLevel) {
                    ids.add(cube3D.getCubieIds()[a][level][b]);
                } else {
                    ids.add(cube3D.getCubieIds()[level][a][b]);
                }
            }
        }
        return ids;
    }

    private void animateRotation(List<Integer> cubieIds, Point3D axis,
                                 double angle, Runnable onFinished) {
        // 1. Convert IDs to Cubie objects
        List<Cubie> cubiesToMove = new ArrayList<>();
        for (int id : cubieIds) {
            Cubie c = cube3D.getCubieById(id);
            if (c != null) {
                cubiesToMove.add(c);
            } else {
                System.err.println("Missing cubie: " + id);
            }
        }

        // 2. Prepare animation group
        Platform.runLater(() -> {
            tempGroup.getChildren().clear();
            cubiesToMove.forEach(c -> {
                cube3D.getRoot().getChildren().remove(c.getCubieGroup());
                tempGroup.getChildren().add(c.getCubieGroup());
            });
            tempGroup.setVisible(true);
        });

        // 3. Configure animation
        RotateTransition rt = new RotateTransition(Duration.seconds(0.3), tempGroup);
        rt.setAxis(axis);
        rt.setByAngle(angle);

        // 4. Completion handler
        rt.setOnFinished(e -> Platform.runLater(() -> {
            cubiesToMove.forEach(c -> {
                c.getCubieGroup().getTransforms().add(new Rotate(angle, axis));
                cube3D.getRoot().getChildren().add(c.getCubieGroup());
            });
            tempGroup.getChildren().clear();
            tempGroup.setVisible(false);
            onFinished.run();
        }));

        // 5. Start animation
        rt.play();
    }
}