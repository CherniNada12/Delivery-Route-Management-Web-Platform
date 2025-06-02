package com.mycompany.app.controller;

import com.mycompany.app.services.UserService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import javafx.stage.Stage;

import java.io.IOException;

public class SignUpController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private PasswordField confirmPasswordField;

    @FXML
    private void handleSignUpButtonAction() {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        if (!password.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "Sign Up Failed", "Passwords do not match.");
            return;
        }

        UserService.addUser(username, password);
        showAlert(Alert.AlertType.INFORMATION, "Sign Up Successful", "Your account has been created.");
    }

    @FXML
    private void handleLoginButtonAction() throws IOException {
        loadNewScene("/com/mycompany/app/login.fxml", "Login");
    }

    @FXML
    private void handleForgotPasswordButtonAction() throws IOException {
        loadNewScene("/com/mycompany/app/forgot_password.fxml", "Forgot Password");
    }

    private void loadNewScene(String fxmlFile, String title) throws IOException {
        Stage stage = (Stage) usernameField.getScene().getWindow();
        Parent root = FXMLLoader.load(getClass().getResource(fxmlFile));
        stage.setTitle(title);
        stage.setScene(new Scene(root, 1530, 800));
    }

    private void showAlert(Alert.AlertType alertType, String title, String message) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
