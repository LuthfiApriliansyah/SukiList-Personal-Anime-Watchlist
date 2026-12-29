package com.sukilist.watchlist.controller;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;

import java.io.IOException;

public class MainController {

    @FXML
    private BorderPane root;

    @FXML
    private AnchorPane contentArea;

    @FXML
    private Label welcomeText;


    @FXML
    public void showHome() throws IOException {
        loadPage("home-view.fxml");
    }

    @FXML
    public void showLibrary() throws IOException {
        loadPage("library-view.fxml");
    }

    @FXML
    public void showSettings() throws IOException {
        loadPage("settings-view.fxml");
    }

    private void loadPage(String fxml) throws IOException {

        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/sukilist/watchlist/view/"+fxml)
        );

        AnchorPane page = loader.load();

        contentArea.getChildren().setAll(page);

        AnchorPane.setTopAnchor(page, 0.0);
        AnchorPane.setBottomAnchor(page, 0.0);
        AnchorPane.setLeftAnchor(page, 0.0);
        AnchorPane.setRightAnchor(page, 0.0);
    }

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("CIHUYY! Welcome to SukiList.");
    }

    @FXML
    protected void onAbout() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About SukiList");
        alert.setHeaderText("SukiList");
        alert.setContentText("Personal Anime Watchlist");
        alert.showAndWait();
    }

    @FXML
    protected void onShowList() throws IOException {
        showLibrary();
    }

    @FXML
    protected void onClose() {
        Platform.exit();
    }
}
