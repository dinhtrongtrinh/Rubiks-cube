package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.transform.Rotate;
import java.util.HashMap;
import java.util.Map;

public class RubiksCube3D {
    private final Group root = new Group();
    private final Cubie[][][] cubies = new Cubie[3][3][3];
    private final int[][][] cubieIds = new int[3][3][3];
    private final Map<Integer, Cubie> idToCubie = new HashMap<>();
    private final Moves moves;
    private final Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
    private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);

    public RubiksCube3D() {
        root.getTransforms().addAll(xRotate, yRotate);
        this.moves = new Moves(this);
        initializeCube();
    }

    private void initializeCube() {
        double spacing = 55;
        for (int x = 0; x < 3; x++) {
            for (int y = 0; y < 3; y++) {
                for (int z = 0; z < 3; z++) {
                    int id = x*100 + y*10 + z;
                    Cubie cubie = new Cubie(id, (x-1)*spacing, (y-1)*spacing, (z-1)*spacing);
                    cubies[x][y][z] = cubie;
                    cubieIds[x][y][z] = id;
                    idToCubie.put(id, cubie);
                    root.getChildren().add(cubie.getCubieGroup());
                }
            }
        }
    }

    public int[][] getTopFaceIds() {
        int[][] ids = new int[3][3];
        for (int x = 0; x < 3; x++) {
            for (int z = 0; z < 3; z++) {
                ids[x][z] = cubieIds[0][x][z];
            }
        }
        return ids;
    }
    public int[][] getRightFaceIds() {
        int[][] ids = new int[3][3];
        for (int y = 0; y < 3; y++) {
            for (int z = 0; z < 3; z++) {
                ids[y][z] = cubieIds[y][2][z];
            }
        }
        return ids;
    }
    public int[][] getFrontFaceIds() { return cubieIds[2]; }
    public int[][] getBottomFaceIds() { return cubieIds[0]; }
    public int[][] getLeftFaceIds() { return cubieIds[1]; }
    public int[][] getBackFaceIds() { return cubieIds[2]; }

    public Cubie[][][] getCubies() { return cubies; }


    public Group getRoot() { return root; }
    public int[][][] getCubieIds() { return cubieIds; }
    public Cubie getCubieById(int id) { return idToCubie.get(id); }

    public void U() { moves.U(); }
    public void R() { moves.R(); }
}