package com.example.sp_dinhtron.FrontEnd;

import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.transform.Rotate;

public class MouseDragging {
    private double anchorX, anchorY;
    private double anchorAngleX = 0;
    private double anchorAngleY = 0;
    private final Group cubieGroup;
    private final Rotate xRotate = new Rotate(0, Rotate.X_AXIS);
    private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);

    public MouseDragging(Group cubieGroup) {
        this.cubieGroup = cubieGroup;
        cubieGroup.getTransforms().addAll(xRotate, yRotate);
    }

    public void handleMousePressed(MouseEvent event) {
        anchorX = event.getSceneX();
        anchorY = event.getSceneY();
        anchorAngleX = xRotate.getAngle();
        anchorAngleY = yRotate.getAngle();
    }

    public void handleMouseDragged(MouseEvent event) {
        // Reverse the rotation directions
        xRotate.setAngle(anchorAngleX + (anchorY - event.getSceneY()));  // Changed - to +
        yRotate.setAngle(anchorAngleY - (anchorX - event.getSceneX()));  // Changed + to -
    }
}