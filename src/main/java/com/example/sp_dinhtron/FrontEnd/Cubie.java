package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Translate;

import java.util.EnumMap;
import java.util.Map;

public class Cubie {
    public enum Face {
        UP, DOWN, LEFT, RIGHT, FRONT, BACK
    }

    private static final double SIZE = 50; // Size of the main cube
    private static final double STICKER_SIZE = 46.0; // Size of each sticker face
    private static final double STICKER_THICKNESS = 1.0; // Thickness of sticker boxes
    private static final double OFFSET = SIZE / 2 + STICKER_THICKNESS / 2; // How far stickers are from the center

    private final Group cubieGroup;
    private final Box coreBox;
    private final Map<Face, Box> stickers = new EnumMap<>(Face.class);
    private final int id;

    public Cubie(int id, double xPos, double yPos, double zPos) {
        this.id = id;
        this.cubieGroup = new Group();

        // Main gray cubie
        coreBox = new Box(SIZE, SIZE, SIZE);
        coreBox.setMaterial(new PhongMaterial(Color.GRAY));
        cubieGroup.getChildren().add(coreBox);

        // Add 3D box stickers on each visible face
        addSticker(Face.UP,     0, -OFFSET, 0, STICKER_SIZE, STICKER_THICKNESS, STICKER_SIZE);
        addSticker(Face.DOWN,   0,  OFFSET, 0, STICKER_SIZE, STICKER_THICKNESS, STICKER_SIZE);
        addSticker(Face.LEFT,  -OFFSET, 0, 0, STICKER_THICKNESS, STICKER_SIZE, STICKER_SIZE);
        addSticker(Face.RIGHT,  OFFSET, 0, 0, STICKER_THICKNESS, STICKER_SIZE, STICKER_SIZE);
        addSticker(Face.FRONT,  0, 0, -OFFSET, STICKER_SIZE, STICKER_SIZE, STICKER_THICKNESS);
        addSticker(Face.BACK,   0, 0,  OFFSET, STICKER_SIZE, STICKER_SIZE, STICKER_THICKNESS);

        // Position this cubie in the scene
        cubieGroup.getTransforms().add(new Translate(xPos, yPos, zPos));
    }

    private void addSticker(Face face, double x, double y, double z, double w, double h, double d) {
        Box sticker = new Box(w, h, d);
        sticker.setMaterial(new PhongMaterial(Color.GRAY)); // default sticker color
        sticker.setTranslateX(x);
        sticker.setTranslateY(y);
        sticker.setTranslateZ(z);
        stickers.put(face, sticker);
        cubieGroup.getChildren().add(sticker);
    }

    public void setStickerColor(Face face, Color color) {
        Box sticker = stickers.get(face);
        if (sticker != null) {
            sticker.setMaterial(new PhongMaterial(color));
        }
    }

    public Color getStickerColor(Face face) {
        Box sticker = stickers.get(face);
        if (sticker != null && sticker.getMaterial() instanceof PhongMaterial mat) {
            return (Color) mat.getDiffuseColor();
        }
        return Color.GRAY;
    }

    public Group getCubieGroup() {
        return cubieGroup;
    }

    public int getId() {
        return id;
    }
}
