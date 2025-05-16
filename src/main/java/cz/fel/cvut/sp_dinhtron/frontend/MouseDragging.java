package cz.fel.cvut.sp_dinhtron.frontend;

import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.transform.Rotate;

/**
 * MouseDragging allows the user to rotate a 3D group (like a Rubik's Cube)
 * by clicking and dragging the mouse. Rotation is applied along the X and Y axes.
 */
public class MouseDragging {
    // Initial mouse press coordinates
    private double anchorX, anchorY;

    // Initial angles of the group at the time of mouse press
    private double anchorAngleX = 0;
    private double anchorAngleY = 0;

    // The group (e.g., entire Rubik's Cube) to rotate
    private final Group cubieGroup;

    // Rotation transforms for the X and Y axes
    private final Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
    private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);

    /**
     * Constructor that sets up rotation transforms for the cube.
     *
     * @param cubieGroup The group representing the full Rubik's Cube to rotate.
     */
    public MouseDragging(Group cubieGroup) {
        this.cubieGroup = cubieGroup;

        // Add both rotation transforms to the group
        cubieGroup.getTransforms().addAll(xRotate, yRotate);
    }

    /**
     * Call this method when the mouse is first pressed down.
     * It captures the initial position and current rotation state.
     *
     * @param event The mouse press event.
     */
    public void handleMousePressed(MouseEvent event) {
        anchorX = event.getSceneX();               // X coordinate when pressed
        anchorY = event.getSceneY();               // Y coordinate when pressed
        anchorAngleX = xRotate.getAngle();         // Save current X rotation
        anchorAngleY = yRotate.getAngle();         // Save current Y rotation
    }

    /**
     * Call this method when the mouse is dragged. It updates the rotation angles
     * based on the difference between the current and original mouse position.
     *
     * @param event The mouse drag event.
     */
    public void handleMouseDragged(MouseEvent event) {
        // Rotate along X: upward drag should rotate down, hence (anchorY - currentY)
        xRotate.setAngle(anchorAngleX + (anchorY - event.getSceneY()));

        // Rotate along Y: rightward drag should rotate right, hence (anchorX - currentX)
        yRotate.setAngle(anchorAngleY - (anchorX - event.getSceneX()));
    }
}
