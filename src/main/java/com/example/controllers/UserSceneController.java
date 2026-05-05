package com.example.controllers;

import com.example.models.User;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class UserSceneController {

    // BUTTONS
    @FXML
    private Button addButton;

    @FXML
    private Button backToMainScene;

    @FXML
    private Button deleteButton;

    @FXML
    private Button modifyButton;

    @FXML
    private Button saveButton;

    // TEXT FIELDS
    @FXML
    private TextField passwordField;

    @FXML
    private TextField roleField;

    @FXML
    private TextField usernameField;

    // TABLE ELEMENTS
    @FXML
    private TableView<User> usersTable;

    @FXML
    private TableColumn<User, String> usernameColumn;

    @FXML
    private TableColumn<User, String> passwordColumn;

    @FXML
    private TableColumn<User, String> roleColumn;

    @FXML
    public void initialize() {
        System.out.println("user scene initialization. . .");
        initEvent();
        this.usernameColumn.setCellValueFactory(new PropertyValueFactory<>("user"));
        this.passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
        this.roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

        
    }    

    private void initEvent() {
        backToMainScene.setOnAction(e -> onClickBackButton());
    }

    private void onClickBackButton() {
        com.example.App.setRoot("MainScene");
    }
}

