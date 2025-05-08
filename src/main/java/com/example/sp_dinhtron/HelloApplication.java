package com.example.sp_dinhtron;

import com.example.sp_dinhtron.FrontEnd.RubiksCube3D;
import javafx.application.Application;
import javafx.scene.*;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Box;
import javafx.stage.Stage;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        RubiksCube3D cube = new RubiksCube3D();
        Scene scene = new Scene(cube.getRoot(), 800, 600, true);
        scene.setFill(Color.GRAY);

        // Mouse controlsu
        scene.setOnMousePressed(cube::handleMousePressed);
        scene.setOnMouseDragged(cube::handleMouseDragged);

        // Keyboard controls
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.R) cube.R();
            if (e.getCode() == KeyCode.U) cube.U();
            //if (e.getCode() == KeyCode.L) cube.L();
            cube.printCubeState();
            //if (e.getCode() == KeyCode.E) cube.resetView();
        });


        // Camera setup
        PerspectiveCamera camera = new PerspectiveCamera(true);
        camera.setTranslateZ(-900);
        camera.setNearClip(0.1);
        camera.setFarClip(10000.0);
        camera.setTranslateY(0);
        scene.setCamera(camera);



        stage.setTitle("3D Rubik's Cube");
        stage.setScene(scene);
        stage.show();
        cube.printCubeState();
    }
    public static void main(String[] args) {
        launch(args);
    }
}