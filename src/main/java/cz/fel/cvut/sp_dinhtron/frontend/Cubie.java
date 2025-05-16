package cz.fel.cvut.sp_dinhtron.frontend;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.scene.transform.Translate;

import java.util.EnumMap;
import java.util.Map;

/**
 * Represents a single small cube ("cubie") of a Rubik's Cube in 3D space.
 * Each cubie consists of a gray core cube and up to six colored stickers on visible faces.
 */
public class Cubie {

    /**
     * Enum representing each face of the cubie.
     */
    public enum Face {
        UP, DOWN, LEFT, RIGHT, FRONT, BACK
    }

    // Constants for cubie dimensions and sticker positioning
    private static final double SIZE = 50;               // Size of the core cube
    private static final double STICKER_SIZE = 46.0;     // Width/height of stickers
    private static final double STICKER_THICKNESS = 1.0; // Thickness of sticker boxes
    private static final double OFFSET = SIZE / 2 + STICKER_THICKNESS / 2; // Offset from cube center to surface

    private final Group cubieGroup;                      // Group containing the core box and stickers
    private final Box coreBox;                           // The gray core of the cubie
    private final Map<Face, Box> stickers;               // Map of stickers per face
    private final int id;                                // Identifier for the cubie (if needed for logic)

    /**
     * Constructs a Cubie with a unique ID and 3D position in the Rubik's Cube.
     *
     * @param id    Unique identifier of this cubie.
     * @param xPos  X position in 3D space.
     * @param yPos  Y position in 3D space.
     * @param zPos  Z position in 3D space.
     */
    public Cubie(int id, double xPos, double yPos, double zPos) {
        this.id = id;
        this.cubieGroup = new Group();
        this.stickers = new EnumMap<>(Face.class);

        // Create the core gray cube
        coreBox = new Box(SIZE, SIZE, SIZE);
        coreBox.setMaterial(new PhongMaterial(Color.GRAY));
        cubieGroup.getChildren().add(coreBox);

        // Add sticker boxes to all six faces
        addSticker(Face.UP,     0, -OFFSET, 0, STICKER_SIZE, STICKER_THICKNESS, STICKER_SIZE);
        addSticker(Face.DOWN,   0,  OFFSET, 0, STICKER_SIZE, STICKER_THICKNESS, STICKER_SIZE);
        addSticker(Face.LEFT,  -OFFSET, 0, 0, STICKER_THICKNESS, STICKER_SIZE, STICKER_SIZE);
        addSticker(Face.RIGHT,  OFFSET, 0, 0, STICKER_THICKNESS, STICKER_SIZE, STICKER_SIZE);
        addSticker(Face.FRONT,  0, 0, -OFFSET, STICKER_SIZE, STICKER_SIZE, STICKER_THICKNESS);
        addSticker(Face.BACK,   0, 0,  OFFSET, STICKER_SIZE, STICKER_SIZE, STICKER_THICKNESS);

        // Move the cubie into its position in the larger Rubik's Cube
        cubieGroup.getTransforms().add(new Translate(xPos, yPos, zPos));
    }

    /**
     * Adds a colored sticker to the specified face of the cubie.
     * The sticker is a small, thin box that appears flush with the cubie's surface.
     *
     * @param face The face to which the sticker belongs.
     * @param x    X offset from cubie center.
     * @param y    Y offset from cubie center.
     * @param z    Z offset from cubie center.
     * @param w    Width of the sticker box.
     * @param h    Height of the sticker box.
     * @param d    Depth (thickness) of the sticker box.
     */
    private void addSticker(Face face, double x, double y, double z, double w, double h, double d) {
        Box sticker = new Box(w, h, d);
        sticker.setMaterial(new PhongMaterial(Color.GRAY)); // Default sticker color
        sticker.setTranslateX(x);
        sticker.setTranslateY(y);
        sticker.setTranslateZ(z);
        stickers.put(face, sticker);
        cubieGroup.getChildren().add(sticker);
    }

    /**
     * Sets the color of a specific sticker face.
     *
     * @param face  The face to update.
     * @param color The new color to set.
     */
    public void setStickerColor(Face face, Color color) {
        Box sticker = stickers.get(face);
        if (sticker != null) {
            sticker.setMaterial(new PhongMaterial(color));
        }
    }

    /**
     * Gets the current color of a specific sticker face.
     *
     * @param face The face to query.
     * @return The color of the sticker, or gray if not found.
     */
    public Color getStickerColor(Face face) {
        Box sticker = stickers.get(face);
        if (sticker != null && sticker.getMaterial() instanceof PhongMaterial mat) {
            return mat.getDiffuseColor();
        }
        return Color.GRAY;
    }

    /**
     * Returns the 3D group representing this cubie, which can be added to a scene.
     *
     * @return The JavaFX Group containing the cubie's 3D components.
     */
    public Group getCubieGroup() {
        return cubieGroup;
    }
}
