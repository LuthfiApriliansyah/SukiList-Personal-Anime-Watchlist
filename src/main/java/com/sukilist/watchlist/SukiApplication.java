package com.sukilist.watchlist;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.image.Image;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class SukiApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(SukiApplication.class.getResource("/com/sukilist/watchlist/view/main-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        URL resource = getClass().getResource("/CSS/Style.css");
        assert resource != null;
        scene.getStylesheets().add(
                resource.toExternalForm());


        InputStream resourceAsStream = getClass().getResourceAsStream("/Images/icon.png");
        assert resourceAsStream != null;
        Image icon  = new Image (
                resourceAsStream
        );

        stage.getIcons().add(icon);
        stage.setTitle("SukiList - Personal Anime Watchlist");
        stage.setScene(scene);
        stage.show();
    }
}
