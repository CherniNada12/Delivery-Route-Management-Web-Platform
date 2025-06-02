package com.mycompany.app.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;



import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import javafx.stage.Stage;

import java.io.IOException;

import com.mycompany.app.services.UserService;



public class ForgotPasswordController {
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField newPasswordField;
    @FXML
    private PasswordField confirmNewPasswordField;

    @FXML
    private void handleSubmitButtonAction() { 
    	String email = emailField.getText(); 
    	String newPassword = newPasswordField.getText();
    	
    	String confirmNewPassword = confirmNewPasswordField.getText();
    	if (!newPassword.equals(confirmNewPassword)) { 
    		showAlert(Alert.AlertType.ERROR, "Password Reset Failed", "Passwords do not match."); 
    		return; 
    		}
    	boolean success = UserService.resetPassword(email, newPassword); 
    	if (success) 
    	{ showAlert(Alert.AlertType.INFORMATION, "Password Reset", "Password has been reset successfully."); 
    	}
    	else {
    		showAlert(Alert.AlertType.ERROR, "Password Reset Failed", "Failed to reset password. Please try again."); 
    		}
    	}

    @FXML
    private void handleLoginButtonAction() throws IOException {
        loadNewScene("/com/mycompany/app/login.fxml", "Login");
    }

    @FXML

    private void handleSignUpButtonAction() throws IOException {

        loadNewScene("/com/mycompany/app/signup.fxml", "Sign Up");

    }

    private void loadNewScene(String fxmlFile, String title) throws IOException {
        Stage stage = (Stage) emailField.getScene().getWindow();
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
