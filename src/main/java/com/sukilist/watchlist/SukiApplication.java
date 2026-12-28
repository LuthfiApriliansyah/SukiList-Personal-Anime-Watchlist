package com.sukilist.watchlist;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;

public class SukiApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SukiApplication.class.getResource("main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);

        Image icon  = new Image (
                getClass().getResourceAsStream("/Images/Neon Kitsune Terminal Emblem.png")
        );

        stage.getIcons().add(icon);
        stage.setTitle("SukiList");
        stage.setScene(scene);
        stage.show();
    }
}
