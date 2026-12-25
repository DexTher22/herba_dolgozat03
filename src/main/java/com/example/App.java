/*
 * File: App.java
 * Author: Magyar Márk
 * Copyright: 2026, Magyar Márk
 * Group: Szoft II/N
 * Date: 2026-12-25
 * Github: https://github.com/DexTher22/herba_dolgozat03
 * Licenc: MIT
 */
package com.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("mainScene.fxml"));
        Parent root = loader.load();
        stage.setTitle("Herba - Gyógynövények");
        stage.setScene(new Scene(root, 640, 480));
        stage.setMinWidth(420);
        stage.setMinHeight(300);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
