package cz.fel.cvut.sp_dinhtron.frontend;

import javafx.animation.RotateTransition;
import javafx.geometry.Point3D;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.List;

/**
 * The Moves class that handles rotations and movements of the Rubik's cube layers.
 * It provides methods for manipulating the cube and visualizing 3D animations.
 */

public class Moves {

    private final Cubie[][][] cubies; // Current state of the cube.
    private final Group root; // 3D scene for rendering.

    /**
     * Constructs a Moves instance with the cube and rendering root group.
     *
     * @param cubies the 3D array representing the state of the Rubik's cube.
     * @param root   the root group for 3D rendering.
     */
    public Moves(Cubie[][][] cubies, Group root) {
        this.cubies = cubies;
        this.root = root;
    }

    /**
     * Rotates a given face of the cube clockwise.
     *
     * @param face the 2D array of colors representing a cube face.
     * @return a new 2D array of colors after rotation.
     */
    private Color[][] rotateFaceClockwise(Color[][] face) {
        Color[][] rotated = new Color[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                rotated[z][2 - x] = face[x][z];
            }
        }
        return rotated;
    }
    /**
     * Rotates a given face of the cube counterclockwise.
     *
     * @param face the 2D array of colors representing a cube face.
     * @return a new 2D array of colors after rotation.
     */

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
     * Rotates the top (U) face of the cube clockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void U(Runnable onFinish) {
        // Get all cubies in the U layer
        List<Group> uLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                uLayerGroups.add(cubies[x][0][z].getCubieGroup());
            }
        }

        animateRotation(uLayerGroups.toArray(new Group[0]), new Point3D(0, 1, 0), 90, () -> {
            Color[][] upColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    upColors[x][z] = cubies[x][0][z].getStickerColor(Cubie.Face.UP);
                }
            }

            Color[][] rotatedUp = rotateFaceClockwise(upColors);

            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    cubies[x][0][z].setStickerColor(Cubie.Face.UP, rotatedUp[x][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color front = cubies[i][0][0].getStickerColor(Cubie.Face.FRONT);
                Color right = cubies[2][0][i].getStickerColor(Cubie.Face.RIGHT);
                Color back = cubies[2 - i][0][2].getStickerColor(Cubie.Face.BACK);
                Color left = cubies[0][0][2 - i].getStickerColor(Cubie.Face.LEFT);

                cubies[i][0][0].setStickerColor(Cubie.Face.FRONT, right);
                cubies[2][0][i].setStickerColor(Cubie.Face.RIGHT, back);
                cubies[2 - i][0][2].setStickerColor(Cubie.Face.BACK, left);
                cubies[0][0][2 - i].setStickerColor(Cubie.Face.LEFT, front);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the top (U) face of the cube counterclockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void UPrime(Runnable onFinish) {
        // Get all cubies in the U layer
        List<Group> uLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                uLayerGroups.add(cubies[x][0][z].getCubieGroup());
            }
        }

        animateRotation(uLayerGroups.toArray(new Group[0]), new Point3D(0, 1, 0), -90, () -> {
            Color[][] upColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    upColors[x][z] = cubies[x][0][z].getStickerColor(Cubie.Face.UP);
                }
            }

            Color[][] rotatedUp = rotateFaceCounterClockwise(upColors);

            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    cubies[x][0][z].setStickerColor(Cubie.Face.UP, rotatedUp[x][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color front = cubies[i][0][0].getStickerColor(Cubie.Face.FRONT);
                Color right = cubies[2][0][i].getStickerColor(Cubie.Face.RIGHT);
                Color back = cubies[2 - i][0][2].getStickerColor(Cubie.Face.BACK);
                Color left = cubies[0][0][2 - i].getStickerColor(Cubie.Face.LEFT);

                cubies[i][0][0].setStickerColor(Cubie.Face.FRONT, left);
                cubies[2][0][i].setStickerColor(Cubie.Face.RIGHT, front);
                cubies[2 - i][0][2].setStickerColor(Cubie.Face.BACK, right);
                cubies[0][0][2 - i].setStickerColor(Cubie.Face.LEFT, back);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the right (R) face of the cube clockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */

    public void R(Runnable onFinish) {
        // Get all cubies in the R layer
        List<Group> rLayerGroups = new ArrayList<>();
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                rLayerGroups.add(cubies[2][y][z].getCubieGroup());
            }
        }

        animateRotation(rLayerGroups.toArray(new Group[0]), new Point3D(1, 0, 0), -90, () -> {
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

            for (int i = 0; i < 3; i++) {
                Color up = cubies[2][0][i].getStickerColor(Cubie.Face.UP);
                Color front = cubies[2][2 - i][0].getStickerColor(Cubie.Face.FRONT);
                Color down = cubies[2][2][2 - i].getStickerColor(Cubie.Face.DOWN);
                Color back = cubies[2][i][2].getStickerColor(Cubie.Face.BACK);

                cubies[2][0][i].setStickerColor(Cubie.Face.UP, front);
                cubies[2][2 - i][0].setStickerColor(Cubie.Face.FRONT, down);
                cubies[2][2][2 - i].setStickerColor(Cubie.Face.DOWN, back);
                cubies[2][i][2].setStickerColor(Cubie.Face.BACK, up);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the right (R) face of the cube counterclockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */

    public void RPrime(Runnable onFinish) {
        // Get all cubies in the R layer
        List<Group> rLayerGroups = new ArrayList<>();
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                rLayerGroups.add(cubies[2][y][z].getCubieGroup());
            }
        }

        animateRotation(rLayerGroups.toArray(new Group[0]), new Point3D(1, 0, 0), 90, () -> {
            Color[][] rightColors = new Color[3][3];
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    rightColors[y][z] = cubies[2][y][z].getStickerColor(Cubie.Face.RIGHT);
                }
            }

            Color[][] rotatedRight = rotateFaceCounterClockwise(rightColors);

            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    cubies[2][y][z].setStickerColor(Cubie.Face.RIGHT, rotatedRight[y][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[2][0][i].getStickerColor(Cubie.Face.UP);
                Color front = cubies[2][2 - i][0].getStickerColor(Cubie.Face.FRONT);
                Color down = cubies[2][2][2 - i].getStickerColor(Cubie.Face.DOWN);
                Color back = cubies[2][i][2].getStickerColor(Cubie.Face.BACK);

                cubies[2][0][i].setStickerColor(Cubie.Face.UP, back);
                cubies[2][2 - i][0].setStickerColor(Cubie.Face.FRONT, up);
                cubies[2][2][2 - i].setStickerColor(Cubie.Face.DOWN, front);
                cubies[2][i][2].setStickerColor(Cubie.Face.BACK, down);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the left (L) face of the cube clockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void L(Runnable onFinish) {
        // Get all cubies in the L layer
        List<Group> lLayerGroups = new ArrayList<>();
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                lLayerGroups.add(cubies[0][y][z].getCubieGroup());
            }
        }

        animateRotation(lLayerGroups.toArray(new Group[0]), new Point3D(1, 0, 0), 90, () -> {
            Color[][] leftColors = new Color[3][3];
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    leftColors[y][z] = cubies[0][y][z].getStickerColor(Cubie.Face.LEFT);
                }
            }

            Color[][] rotatedLeft = rotateFaceCounterClockwise(leftColors);

            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    cubies[0][y][z].setStickerColor(Cubie.Face.LEFT, rotatedLeft[y][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[0][0][i].getStickerColor(Cubie.Face.UP);
                Color front = cubies[0][2 - i][0].getStickerColor(Cubie.Face.FRONT);
                Color down = cubies[0][2][2 - i].getStickerColor(Cubie.Face.DOWN);
                Color back = cubies[0][i][2].getStickerColor(Cubie.Face.BACK);

                cubies[0][0][i].setStickerColor(Cubie.Face.UP, back);
                cubies[0][2 - i][0].setStickerColor(Cubie.Face.FRONT, up);
                cubies[0][2][2 - i].setStickerColor(Cubie.Face.DOWN, front);
                cubies[0][i][2].setStickerColor(Cubie.Face.BACK, down);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the left (L) face of the cube counterclockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void LPrime(Runnable onFinish) {
        // Get all cubies in the L layer
        List<Group> lLayerGroups = new ArrayList<>();
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                lLayerGroups.add(cubies[0][y][z].getCubieGroup());
            }
        }

        animateRotation(lLayerGroups.toArray(new Group[0]), new Point3D(1, 0, 0), -90, () -> {
            Color[][] leftColors = new Color[3][3];
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    leftColors[y][z] = cubies[0][y][z].getStickerColor(Cubie.Face.LEFT);
                }
            }

            Color[][] rotatedLeft = rotateFaceClockwise(leftColors);

            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    cubies[0][y][z].setStickerColor(Cubie.Face.LEFT, rotatedLeft[y][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[0][0][i].getStickerColor(Cubie.Face.UP);
                Color front = cubies[0][2 - i][0].getStickerColor(Cubie.Face.FRONT);
                Color down = cubies[0][2][2 - i].getStickerColor(Cubie.Face.DOWN);
                Color back = cubies[0][i][2].getStickerColor(Cubie.Face.BACK);

                cubies[0][0][i].setStickerColor(Cubie.Face.UP, front);
                cubies[0][2 - i][0].setStickerColor(Cubie.Face.FRONT, down);
                cubies[0][2][2 - i].setStickerColor(Cubie.Face.DOWN, back);
                cubies[0][i][2].setStickerColor(Cubie.Face.BACK, up);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the front (F) face of the cube counterclockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void FPrime(Runnable onFinish) {
        // Get all cubies in the F layer
        List<Group> fLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                fLayerGroups.add(cubies[x][y][0].getCubieGroup());
            }
        }

        animateRotation(fLayerGroups.toArray(new Group[0]), new Point3D(0, 0, 1), -90, () -> {
            Color[][] frontColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    frontColors[x][y] = cubies[x][y][0].getStickerColor(Cubie.Face.FRONT);
                }
            }

            Color[][] rotatedFront = rotateFaceClockwise(frontColors);

            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    cubies[x][y][0].setStickerColor(Cubie.Face.FRONT, rotatedFront[x][y]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[i][0][0].getStickerColor(Cubie.Face.UP);
                Color right = cubies[2][i][0].getStickerColor(Cubie.Face.RIGHT);
                Color down = cubies[2 - i][2][0].getStickerColor(Cubie.Face.DOWN);
                Color left = cubies[0][2 - i][0].getStickerColor(Cubie.Face.LEFT);

                cubies[i][0][0].setStickerColor(Cubie.Face.UP, right);
                cubies[2][i][0].setStickerColor(Cubie.Face.RIGHT, down);
                cubies[2 - i][2][0].setStickerColor(Cubie.Face.DOWN, left);
                cubies[0][2 - i][0].setStickerColor(Cubie.Face.LEFT, up);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the front (F) face of the cube clockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */

    public void F(Runnable onFinish) {
        // Get all cubies in the F layer
        List<Group> fLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                fLayerGroups.add(cubies[x][y][0].getCubieGroup());
            }
        }

        animateRotation(fLayerGroups.toArray(new Group[0]), new Point3D(0, 0, 1), 90, () -> {
            Color[][] frontColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    frontColors[x][y] = cubies[x][y][0].getStickerColor(Cubie.Face.FRONT);
                }
            }

            Color[][] rotatedFront = rotateFaceCounterClockwise(frontColors);

            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    cubies[x][y][0].setStickerColor(Cubie.Face.FRONT, rotatedFront[x][y]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[i][0][0].getStickerColor(Cubie.Face.UP);
                Color right = cubies[2][i][0].getStickerColor(Cubie.Face.RIGHT);
                Color down = cubies[2 - i][2][0].getStickerColor(Cubie.Face.DOWN);
                Color left = cubies[0][2 - i][0].getStickerColor(Cubie.Face.LEFT);

                cubies[i][0][0].setStickerColor(Cubie.Face.UP, left);
                cubies[2][i][0].setStickerColor(Cubie.Face.RIGHT, up);
                cubies[2 - i][2][0].setStickerColor(Cubie.Face.DOWN, right);
                cubies[0][2 - i][0].setStickerColor(Cubie.Face.LEFT, down);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the back (B) face of the cube counterclockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */

    public void BPrime(Runnable onFinish) {
        // Get all cubies in the B layer
        List<Group> bLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                bLayerGroups.add(cubies[x][y][2].getCubieGroup());
            }
        }

        animateRotation(bLayerGroups.toArray(new Group[0]), new Point3D(0, 0, 1), 90, () -> {
            Color[][] backColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    backColors[x][y] = cubies[x][y][2].getStickerColor(Cubie.Face.BACK);
                }
            }

            Color[][] rotatedBack = rotateFaceCounterClockwise(backColors);

            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    cubies[x][y][2].setStickerColor(Cubie.Face.BACK, rotatedBack[x][y]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[i][0][2].getStickerColor(Cubie.Face.UP);
                Color left = cubies[0][2 - i][2].getStickerColor(Cubie.Face.LEFT);
                Color down = cubies[2 - i][2][2].getStickerColor(Cubie.Face.DOWN);
                Color right = cubies[2][i][2].getStickerColor(Cubie.Face.RIGHT);

                cubies[i][0][2].setStickerColor(Cubie.Face.UP, left);
                cubies[0][2 - i][2].setStickerColor(Cubie.Face.LEFT, down);
                cubies[2 - i][2][2].setStickerColor(Cubie.Face.DOWN, right);
                cubies[2][i][2].setStickerColor(Cubie.Face.RIGHT, up);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the back (B) face of the cube clockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */

    public void B(Runnable onFinish) {
        // Get all cubies in the B layer
        List<Group> bLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                bLayerGroups.add(cubies[x][y][2].getCubieGroup());
            }
        }

        animateRotation(bLayerGroups.toArray(new Group[0]), new Point3D(0, 0, 1), -90, () -> {
            Color[][] backColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    backColors[x][y] = cubies[x][y][2].getStickerColor(Cubie.Face.BACK);
                }
            }

            Color[][] rotatedBack = rotateFaceClockwise(backColors);

            for (int x = 0; x < 3; x++) {
                for (int y = 0; y < 3; y++) {
                    cubies[x][y][2].setStickerColor(Cubie.Face.BACK, rotatedBack[x][y]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color up = cubies[i][0][2].getStickerColor(Cubie.Face.UP);
                Color left = cubies[0][2 - i][2].getStickerColor(Cubie.Face.LEFT);
                Color down = cubies[2 - i][2][2].getStickerColor(Cubie.Face.DOWN);
                Color right = cubies[2][i][2].getStickerColor(Cubie.Face.RIGHT);

                cubies[i][0][2].setStickerColor(Cubie.Face.UP, right);
                cubies[0][2 - i][2].setStickerColor(Cubie.Face.LEFT, up);
                cubies[2 - i][2][2].setStickerColor(Cubie.Face.DOWN, left);
                cubies[2][i][2].setStickerColor(Cubie.Face.RIGHT, down);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the bottom (D) face of the cube clockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void D(Runnable onFinish) {
        // Get all cubies in the D layer
        List<Group> dLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                dLayerGroups.add(cubies[x][2][z].getCubieGroup());
            }
        }

        animateRotation(dLayerGroups.toArray(new Group[0]), new Point3D(0, 1, 0), -90, () -> {
            Color[][] downColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    downColors[x][z] = cubies[x][2][z].getStickerColor(Cubie.Face.DOWN);
                }
            }

            Color[][] rotatedDown = rotateFaceCounterClockwise(downColors);

            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    cubies[x][2][z].setStickerColor(Cubie.Face.DOWN, rotatedDown[x][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color front = cubies[i][2][0].getStickerColor(Cubie.Face.FRONT);
                Color right = cubies[2][2][i].getStickerColor(Cubie.Face.RIGHT);
                Color back = cubies[2 - i][2][2].getStickerColor(Cubie.Face.BACK);
                Color left = cubies[0][2][2 - i].getStickerColor(Cubie.Face.LEFT);

                cubies[i][2][0].setStickerColor(Cubie.Face.FRONT, left);
                cubies[2][2][i].setStickerColor(Cubie.Face.RIGHT, front);
                cubies[2 - i][2][2].setStickerColor(Cubie.Face.BACK, right);
                cubies[0][2][2 - i].setStickerColor(Cubie.Face.LEFT, back);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Rotates the bottom (D) face of the cube counterclockwise and performs animation.
     *
     * @param onFinish a callback after the rotation completes.
     */
    public void DPrime(Runnable onFinish) {
        // Get all cubies in the D layer
        List<Group> dLayerGroups = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                dLayerGroups.add(cubies[x][2][z].getCubieGroup());
            }
        }

        animateRotation(dLayerGroups.toArray(new Group[0]), new Point3D(0, 1, 0), 90, () -> {
            Color[][] downColors = new Color[3][3];
            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    downColors[x][z] = cubies[x][2][z].getStickerColor(Cubie.Face.DOWN);
                }
            }

            Color[][] rotatedDown = rotateFaceClockwise(downColors);

            for (int x = 0; x < 3; x++) {
                for (int z = 0; z < 3; z++) {
                    cubies[x][2][z].setStickerColor(Cubie.Face.DOWN, rotatedDown[x][z]);
                }
            }

            for (int i = 0; i < 3; i++) {
                Color front = cubies[i][2][0].getStickerColor(Cubie.Face.FRONT);
                Color right = cubies[2][2][i].getStickerColor(Cubie.Face.RIGHT);
                Color back = cubies[2 - i][2][2].getStickerColor(Cubie.Face.BACK);
                Color left = cubies[0][2][2 - i].getStickerColor(Cubie.Face.LEFT);

                cubies[i][2][0].setStickerColor(Cubie.Face.FRONT, right);
                cubies[2][2][i].setStickerColor(Cubie.Face.RIGHT, back);
                cubies[2 - i][2][2].setStickerColor(Cubie.Face.BACK, left);
                cubies[0][2][2 - i].setStickerColor(Cubie.Face.LEFT, front);
            }

            if (onFinish != null) {
                onFinish.run();
            }
        });
    }
    /**
     * Performs a rotation animation on a collection of cube groups.
     *
     * @param cubieGroups the collection of groups representing parts of the cube to be rotated.
     * @param axis        the axis of rotation.
     * @param angle       the angle of rotation in degrees.
     * @param onFinish    a callback to be executed after the animation completes.
     */
    public void animateRotation(Group[] cubieGroups, Point3D axis, double angle, Runnable onFinish) {
        Group rotationGroup = new Group();
        for (Group g : cubieGroups) {
            rotationGroup.getChildren().add(g);
        }

        rotationGroup.setTranslateX(0);
        rotationGroup.setTranslateY(0);
        rotationGroup.setTranslateZ(0);

        root.getChildren().removeAll(cubieGroups);
        root.getChildren().add(rotationGroup);

        RotateTransition rotate = new RotateTransition(Duration.millis(300), rotationGroup);
        rotate.setAxis(axis);
        rotate.setByAngle(angle);

        rotate.setOnFinished(event -> {
            root.getChildren().remove(rotationGroup);
            root.getChildren().addAll(cubieGroups);

            if (onFinish != null) {
                onFinish.run();
            }
        });
        rotate.play();
    }
}