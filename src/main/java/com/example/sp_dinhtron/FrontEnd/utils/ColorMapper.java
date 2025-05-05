package com.example.sp_dinhtron.FrontEnd.utils;

import com.example.sp_dinhtron.BackEnd.Color;
import javafx.scene.paint.Paint;

public class ColorMapper {
    public static Paint toFXColor(Color backendColor) {
        return switch (backendColor) {
            case WHITE -> javafx.scene.paint.Color.WHITE;
            case ORANGE -> javafx.scene.paint.Color.ORANGE;
            case BLUE -> javafx.scene.paint.Color.BLUE;
            case GREEN -> javafx.scene.paint.Color.GREEN;
            case RED -> javafx.scene.paint.Color.RED;
            case YELLOW -> javafx.scene.paint.Color.YELLOW;
            default -> javafx.scene.paint.Color.BLACK;
        };
    }
}