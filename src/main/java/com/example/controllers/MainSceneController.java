package com.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class MainSceneController {

    @FXML
    private Button aboutButton;

    @FXML
    private Button usersButton;

    @FXML
    public void initialize() {
        initEvent();
    }

    private void initEvent() {
        aboutButton.setOnAction(e -> onClickAboutButton());
        usersButton.setOnAction(e -> onClickUsersButton());
    }

    private void onClickAboutButton() {
        com.example.App.setRoot("AboutScene");
    }

    private void onClickUsersButton() {
        com.example.App.setRoot("UserScene");
    }

}
