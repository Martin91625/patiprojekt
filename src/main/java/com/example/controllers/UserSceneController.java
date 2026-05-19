package com.example.controllers;

import java.util.List;

import com.example.models.Storage;
import com.example.models.User;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

@SuppressWarnings("unused")
public class UserSceneController {

    private User selectedUser;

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

    @FXML
    private Button generatePasswordButton;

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
        initEvents();
        this.usernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        this.passwordColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
        this.roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));

        List<User> userList = Storage.readFile();

        usersTable.getItems().addAll(userList);
        System.out.println(usersTable.getSelectionModel().getSelectedItem());
    }    

    private void initEvents() {
        backToMainScene.setOnAction(e -> onClickBackButton());
        addButton.setOnAction(e -> onClickAddUserButton());
        modifyButton.setOnAction(e -> onClickModifyUserButton());
        deleteButton.setOnAction(e -> onClickDeleteUserButton());
        saveButton.setOnAction(e -> onClickSaveUsersButton());
        usersTable.setOnMouseClicked(e -> onDoubleClickTable(e));
    }
    
    private void onClickBackButton() {
        com.example.App.setRoot("MainScene");
    }

    private void onClickAddUserButton() {
        startAdd();
    }

    private void onClickModifyUserButton(){
        int index = usersTable
            .getSelectionModel()
            .getFocusedIndex();
        ObservableList<User> table = usersTable.getItems();
        selectedUser.setUsername(usernameField.getText());
        selectedUser.setPassword(passwordField.getText());
        selectedUser.setRole(roleField.getText());
        usersTable.getItems().set(index, selectedUser);
        clearFields();
        toggleEditMode();
        clearSelection();
    }

    private void onClickDeleteUserButton(){
        int index = usersTable
            .getSelectionModel()
            .getFocusedIndex();
        ObservableList<User> table = usersTable.getItems();
        table.remove(index);
        clearFields();
        toggleEditMode();
        clearSelection();

    }

    private void onClickSaveUsersButton() {
        Storage.writeToFile(usersTable.getItems());
        System.out.println("Módosítások elmentve");
    }

    private void onDoubleClickTable(MouseEvent e) {
        if(e.getClickCount() == 2) {
            try {
                User user = usersTable.getSelectionModel().getSelectedItem();
                usernameField.setText(user.getUsername());
                passwordField.setText(user.getPassword());
                roleField.setText(user.getRole());
                selectedUser = user;
                toggleEditMode();
            } catch (NullPointerException ex) {
                System.err.println("Figyelmeztetés: a kijelölt mező \"null\"");
            }
        }
    }

    private void startAdd() {
        if (!isValidFields()) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Hiba");
            alert.setContentText("A mezők nem lehetnek üresek!");
            alert.showAndWait();
            return;
        }
        User user = new User();
        user.setUsername(usernameField.getText());
        user.setPassword(passwordField.getText());
        user.setRole(roleField.getText());
        usersTable.getItems().add(user);
        clearFields();

    }

    private boolean isValidFields() {
        return !usernameField.getText().isEmpty() &&
                !passwordField.getText().isEmpty() &&
                !roleField.getText().isEmpty();
    }

    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        roleField.setText("");
    }

    private void clearSelection() {
        usersTable.setSelectionModel(null);
    }

    private void toggleEditMode() {
        // if(modifyButton.isDisable() && !usersTable.isDisable()) {
        //     modifyButton.setDisable(false);
        //     usersTable.setDisable(true);
        // } else {
        //     modifyButton.setDisable(true);
        //     usersTable.setDisable(false);
        // }
        modifyButton.setDisable(!modifyButton.isDisable());
        deleteButton.setDisable(!deleteButton.isDisable());
        usersTable.setDisable(!usersTable.isDisable());

    }
}

