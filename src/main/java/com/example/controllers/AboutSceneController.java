package com.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AboutSceneController {

    @FXML
    private Button backToMainScene;

    @FXML
    public void initialize() {
        initEvent();
    }

    private void initEvent() {
        backToMainScene.setOnAction(e -> onClickBackButton());
    }

    private void onClickBackButton() {
        com.example.App.setRoot("MainScene");
    }
}
