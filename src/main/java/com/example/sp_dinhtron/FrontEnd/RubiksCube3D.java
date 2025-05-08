package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.transform.Rotate;
import javafx.scene.transform.Translate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RubiksCube3D {
    private final Group root = new Group();
    private final Cubie[][][] cubies = new Cubie[3][3][3];
    private final int[][][] cubieIds = new int[3][3][3];
    private final Map<Integer, Cubie> idToCubie = new HashMap<>();
    private final Moves moves;
    private final Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
    private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);
    private final MouseDragging mouseDragging;

    public RubiksCube3D() {
        root.getTransforms().addAll(xRotate, yRotate);
        this.moves = new Moves(cubies, root);
        this.mouseDragging = new MouseDragging(root);
        initializeCube();
        setupMouseControls();
    }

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

                    // Set visible sticker colors based on cubie's position
                    if (y == 0) cubie.setStickerColor(Cubie.Face.UP, Color.WHITE);
                    if (y == 2) cubie.setStickerColor(Cubie.Face.DOWN, Color.YELLOW);
                    if (x == 0) cubie.setStickerColor(Cubie.Face.LEFT, Color.ORANGE);
                    if (x == 2) cubie.setStickerColor(Cubie.Face.RIGHT, Color.RED);
                    if (z == 0) cubie.setStickerColor(Cubie.Face.FRONT, Color.BLUE);
                    if (z == 2) cubie.setStickerColor(Cubie.Face.BACK, Color.GREEN);

                    cubies[x][y][z] = cubie;
                    cubieIds[x][y][z] = id;
                    idToCubie.put(id, cubie);

                    root.getChildren().add(cubie.getCubieGroup());
                }
            }
        }
    }



    private void setupMouseControls() {
        root.setOnMousePressed(this::handleMousePressed);
        root.setOnMouseDragged(this::handleMouseDragged);
    }

    public void handleMousePressed(MouseEvent event) {
        mouseDragging.handleMousePressed(event);
    }

    public void handleMouseDragged(MouseEvent event) {
        mouseDragging.handleMouseDragged(event);
    }

    public int[][] getTopFaceIds() {
        int[][] ids = new int[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                ids[x][z] = cubieIds[x][0][z];
            }
        }
        return ids;
    }


    public int[][] getRightFaceIds() {
        int[][] ids = new int[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                ids[y][z] = cubieIds[2][y][z]; // x=2 is the right face
            }
        }
        return ids;
    }

    public int[][] getFrontFaceIds() {
        int[][] ids = new int[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                ids[y][z] = cubieIds[2][y][z];
            }
        }
        return ids;
    }

    public int[][] getBottomFaceIds() {
        int[][] ids = new int[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                ids[x][z] = cubieIds[x][2][z];
            }
        }
        return ids;
    }

    public int[][] getLeftFaceIds() {
        int[][] ids = new int[3][3];
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                ids[x][y] = cubieIds[x][y][0];
            }
        }
        return ids;
    }

    public int[][] getBackFaceIds() {
        int[][] ids = new int[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                ids[y][z] = cubieIds[0][y][z];
            }
        }
        return ids;
    }

    public Cubie[][][] getCubies() { return cubies; }
    public Group getRoot() { return root; }
    public int[][][] getCubieIds() { return cubieIds; }
    public Cubie getCubieById(int id) { return idToCubie.get(id); }

    public void U() { moves.U(); }
    public void R() { moves.R(); }
    //public void L() { moves.L(); }

    public void printCubeState() {
        System.out.println();System.out.println();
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
    public void syncCubiePositions() {
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    int id = cubieIds[x][y][z];
                    Cubie cubie = idToCubie.get(id);
                    // Update cubie's visual position if needed
                    cubie.getCubieGroup().setTranslateX((x-1)*55);
                    cubie.getCubieGroup().setTranslateY((y-1)*55);
                    cubie.getCubieGroup().setTranslateZ((z-1)*55);
                }
            }
        }
    }
    // Add these methods to RubiksCube3D
    public List<Integer> getTopFaceIdsAsList() {
        List<Integer> ids = new ArrayList<>();
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                ids.add(cubieIds[x][0][z]);
            }
        }
        return ids;
    }
    public void updateCubies() {
        int[][][] cubieIds = getCubieIds(); // Get the current state of cubie IDs (position mapping)

        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    int id = cubieIds[x][y][z];
                    Cubie cubie = getCubieById(id); // Get the cubie object by ID

                    if (cubie != null) {
                        Group group = cubie.getCubieGroup();

                        // Reset any transforms first (clears old animation rotation)
                        group.getTransforms().clear();

                        // Set new position in 3D space based on grid coords (e.g. spacing = 50 units)
                        double spacing = 55.0;
                        double posX = (x - 1) * spacing;
                        double posY = (y - 1) * spacing;
                        double posZ = (z - 1) * spacing;

                        group.getTransforms().add(new Translate(posX, posY, posZ));
                    }
                }
            }
        }
    }



    public List<Integer> getRightFaceIdsAsList() {
        List<Integer> ids = new ArrayList<>();
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                ids.add(cubieIds[2][y][z]);
            }
        }
        return ids;
    }

    public void syncVisualPositions() {
        // Optional: Add any needed visual synchronization logic
    }

}

