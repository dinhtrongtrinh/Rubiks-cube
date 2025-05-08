package com.example.sp_dinhtron.FrontEnd;

import javafx.animation.RotateTransition;
import javafx.geometry.Point3D;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Transform;
import javafx.util.Duration;


public class Moves {
    private final Cubie[][][] cubies; // Aktuální stav krychle
    private final Group root; // 3D scéna pro vykreslení

    public Moves(Cubie[][][] cubies, Group root) {
        this.cubies = cubies;
        this.root = root;
    }
    private Color[][] rotateFaceClockwise(Color[][] face) {
        Color[][] rotated = new Color[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                rotated[z][2 - x] = face[x][z];
            }
        }
        return rotated;
    }
    private Color[][] rotateFaceCounterClockwise(Color[][] face) {
        Color[][] rotated = new Color[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                rotated[2 - z][x] = face[x][z];
            }
        }
        return rotated;
    }


    /**
     * Tah U - Horní vrstvu otáčej kolem Y osy
     */
    public void U() {
        // Step 1: Prepare to save the current colors of the UP face (top layer)
        // Create a 2D array (3x3) to hold the current colors of the UP stickers
        Color[][] upColors = new Color[3][3];

        // Loop through all x and z positions of the top layer (y = 0)
        for (int x = 0; x < 3; x++) {               // Loop columns from left (0) to right (2)
            for (int z = 0; z < 3; z++) {           // Loop rows from front (0) to back (2)
                // Get the color of the UP sticker on the cubie at position (x, 0, z)
                upColors[x][z] = cubies[x][0][z].getStickerColor(Cubie.Face.UP);
            }
        }

        // Step 2: Rotate the colors on the UP face 90 degrees clockwise
        // This simulates a real U move (top face rotation clockwise)
        Color[][] rotatedUp = rotateFaceCounterClockwise(upColors);

        // Step 3: Apply the rotated colors back to the correct cubies
        for (int x = 0; x < 3; x++) {               // Loop through x-axis again
            for (int z = 0; z < 3; z++) {           // Loop through z-axis again
                // Set the UP sticker of each cubie to the new rotated color
                cubies[x][0][z].setStickerColor(Cubie.Face.UP, rotatedUp[x][z]);
            }
        }

        // Step 4: Now handle the side faces (edges) around the UP face
        // These sides are: FRONT, RIGHT, BACK, and LEFT — just their top rows

        // Loop through index 0 to 2 (used for all side edges)
        for (int i = 0; i < 3; i++) {
            // Save the FRONT face color of the top-front cubie in row i
            Color front = cubies[i][0][0].getStickerColor(Cubie.Face.FRONT);

            // Save the RIGHT face color of the top-right cubie in row i
            Color right = cubies[2][0][i].getStickerColor(Cubie.Face.RIGHT);

            // Save the BACK face color of the top-back cubie (reversed index)
            Color back  = cubies[2 - i][0][2].getStickerColor(Cubie.Face.BACK);

            // Save the LEFT face color of the top-left cubie (reversed index)
            Color left  = cubies[0][0][2 - i].getStickerColor(Cubie.Face.LEFT);

            // Step 5: Rotate the edge colors clockwise just like on a real cube

            // Move the LEFT face color to the FRONT face
            cubies[i][0][0].setStickerColor(Cubie.Face.FRONT, left);

            // Move the FRONT face color to the RIGHT face
            cubies[2][0][i].setStickerColor(Cubie.Face.RIGHT, front);

            // Move the RIGHT face color to the BACK face
            cubies[2 - i][0][2].setStickerColor(Cubie.Face.BACK, right);

            // Move the BACK face color to the LEFT face
            cubies[0][0][2 - i].setStickerColor(Cubie.Face.LEFT, back);
        }
    }



    /**
     * Tah R - Pravou vrstvu otáčej kolem X osy
     */
    public void R() {
        //animation
        Group[] layer = new Group[9];
        int index = 0;

        // Collect the cubie groups on x = 2 (right face)
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                layer[index++] = cubies[2][y][z].getCubieGroup();
            }
        }

        // Animate X rotation by 90 degrees, then perform logic
        animateRotation(layer, Rotate.X_AXIS, -90, () -> {
            // 1. Rotate the RIGHT face stickers (x == 2, all y/z)
            Color[][] rightColors = new Color[3][3];
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    rightColors[y][z] = cubies[2][y][z].getStickerColor(Cubie.Face.RIGHT);
                }
            }

            Color[][] rotatedRight = rotateFaceClockwise(rightColors);

            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    cubies[2][y][z].setStickerColor(Cubie.Face.RIGHT, rotatedRight[y][z]);
                }
            }

            // 2. Rotate side stickers: UP, FRONT, DOWN, BACK (on the right column)
            for (int i = 0; i < 3; i++) {
                // Save original sticker colors in clockwise reading order
                Color up    = cubies[2][0][i].getStickerColor(Cubie.Face.UP);
                Color front = cubies[2][2 - i][0].getStickerColor(Cubie.Face.FRONT);
                Color down  = cubies[2][2][i].getStickerColor(Cubie.Face.DOWN);
                Color back  = cubies[2][2 - i][2].getStickerColor(Cubie.Face.BACK);

                // Rotate stickers clockwise:
                cubies[2][0][2 - i].setStickerColor(Cubie.Face.UP, front);                      // BACK → UP
                cubies[2][2- i][0].setStickerColor(Cubie.Face.FRONT, down);                     // UP → FRONT
                cubies[2][2][2 - i].setStickerColor(Cubie.Face.DOWN, back);              // FRONT → DOWN
                cubies[2][2 - i][2].setStickerColor(Cubie.Face.BACK, up);               // DOWN → BACK
            }

        });
    }


    /**
     * Tah L - Levou vrstvu otáčej kolem X osy
     */


    /**
     * Přidá animaci do jednotlivého dílu
     */
    public void animateRotation(Group[] cubieGroups, Point3D axis, double angle, Runnable onFinish) {
        // Wrap all given cubies into one temporary group
        Group rotationGroup = new Group();
        for (Group g : cubieGroups) {
            rotationGroup.getChildren().add(g);
        }

        // Center rotation around cube center (adjust as needed for face center)
        rotationGroup.setTranslateX(0);
        rotationGroup.setTranslateY(0);
        rotationGroup.setTranslateZ(0);

        // Add rotation group to the scene
        root.getChildren().add(rotationGroup);

        // Create rotation animation
        RotateTransition rotate = new RotateTransition(Duration.millis(300), rotationGroup);
        rotate.setAxis(axis);
        rotate.setByAngle(angle);

        // On animation end: remove visual rotation, call logic
        rotate.setOnFinished(event -> {
            // Remove visual group
            root.getChildren().remove(rotationGroup);

            // Restore cubies to root
            for (Group g : cubieGroups) {
                root.getChildren().add(g);
            }

            // Run your logical sticker update (passed as a callback)
            if (onFinish != null) {
                onFinish.run();
            }
        });

        rotate.play();
    }


    /**
     * Funkce pro rotaci vrstvy medoty - po směru hodinových ručiček
     */
    private Cubie[][] rotateLayerClockwise(Cubie[][] layer) {
        Cubie[][] rotated = new Cubie[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                rotated[y][z] = layer[2 - z][y]; // Rotace po směru hodin
            }
        }
        return rotated;
    }

    /**
     * Funkce pro rotaci vrstvy metody - proti směru hodinových ručiček
     */
    private Cubie[][] rotateLayerCounterClockwise(Cubie[][] layer) {
        Cubie[][] rotated = new Cubie[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                rotated[y][z] = layer[z][2 - y]; // Rotace proti směru hodin
            }
        }
        return rotated;
    }
}