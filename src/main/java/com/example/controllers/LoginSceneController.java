package com.example.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class LoginSceneController {

    @FXML
    private Button loginButton;

    @FXML
    private TextField passwordInput;

    @FXML
    private TextField usernameInput;

    @FXML
    public void initialize() {
        initEvent();

    }

    public void initEvent() {
        loginButton.setOnAction(e -> onClickLoginButton());
    }

    private void onClickLoginButton() {
        // String username = usernameInput.getText();
        // String password = passwordInput.getText();

        com.example.App.setRoot("MainScene");
    }

}
