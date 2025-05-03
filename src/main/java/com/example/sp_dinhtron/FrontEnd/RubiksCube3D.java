package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.transform.Rotate;

public class RubiksCube3D {
    private final Group root;
    private final Cubie[][][] cubies;
    private final int[][][] cubieIds;
    private final Moves moves;
    private double mousePosX, mousePosY;
    private double mouseOldX, mouseOldY;
    private final Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
    private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);

    public RubiksCube3D() {
        this.root = new Group();
        this.cubies = new Cubie[3][3][3];
        this.cubieIds = new int[3][3][3];
        this.moves = new Moves(cubieIds, root);

        // Initialize rotation transforms
        root.getTransforms().addAll(xRotate, yRotate);

        // Create all cubies with unique IDs
        double spacing = 55;
        int idCounter = 0;
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    double posX = (x - 1) * spacing;
                    double posY = (y - 1) * spacing;
                    double posZ = (z - 1) * spacing;

                    cubieIds[x][y][z] = idCounter;
                    cubies[x][y][z] = new Cubie(idCounter, posX, posY, posZ);
                    root.getChildren().add(cubies[x][y][z].getCubieGroup());
                    idCounter++;
                }
            }
        }
    }

    public Group getRoot() {
        return root;
    }

    public void handleMousePressed(MouseEvent event) {
        mouseOldX = event.getSceneX();
        mouseOldY = event.getSceneY();
    }

    public void handleMouseDragged(MouseEvent event) {
        mousePosX = event.getSceneX();
        mousePosY = event.getSceneY();

        double deltaX = (mousePosX - mouseOldX) * 0.5;
        double deltaY = (mousePosY - mouseOldY) * 0.5;

        yRotate.setAngle(yRotate.getAngle() + deltaX);
        xRotate.setAngle(xRotate.getAngle() - deltaY);

        mouseOldX = mousePosX;
        mouseOldY = mousePosY;
    }

    public void R() {
        moves.R();
        updateCubiesFromIds();
    }

    public void U() {
        moves.U();
        updateCubiesFromIds();
    }

    private void updateCubiesFromIds() {
        // This would be needed if we need to sync visual cubies with ID array
        // Currently not needed as we're just tracking IDs
    }

    public void resetView() {
        xRotate.setAngle(0);
        yRotate.setAngle(0);
    }
}