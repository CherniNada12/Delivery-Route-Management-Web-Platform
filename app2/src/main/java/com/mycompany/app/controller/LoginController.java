package com.mycompany.app.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

import java.io.IOException;

import com.mycompany.app.services.UserService;



public class LoginController {
    @FXML
    private TextField usernameField;
    @FXML
    private PasswordField passwordField;
    
    

    @FXML
    private void handleLoginButtonAction() {
        String username = usernameField.getText();
        String password = passwordField.getText();

        if (UserService.authenticateUser(username, password)) {
        	
        	try {
        	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/app/Dashboard.fxml"));
        	    Parent root = loader.load();
        	    
        	    DashboardController controller = loader.getController();
                controller.setUsername(username); 
                
        	    Stage dashboardStage = new Stage();
        	    //Scene scene = new Scene(root);
        	   // dashboardStage.setScene(scene);
        	    dashboardStage.setTitle("Dashboard");
        	    dashboardStage.setScene(new Scene(root, 1530, 800));
        	    
        	    //dashboardStage.setFullScreen(true); 
        	    //dashboardStage.setFullScreenExitHint(""); 
        	    //dashboardStage.setFullScreenExitKeyCombination(null); 
        	    dashboardStage.show();

        	    ((Stage) usernameField.getScene().getWindow()).close();
        	} catch (Exception e) {
        	    e.printStackTrace();
        	    System.out.println("Erreur lors du chargement du fichier FXML : " + e.getMessage());
        	}

        	
            //showAlert(Alert.AlertType.INFORMATION, "Login Successful", "Welcome " + username + "!");
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username or password.");
        }
    }

    @FXML
    private void handleForgotPassword(MouseEvent event) throws IOException {
        loadNewScene("/com/mycompany/app/forgot_password.fxml", "Forgot Password");
    }

    @FXML
    private void handleSignUp(MouseEvent event) throws IOException {
    	loadNewScene("/com/mycompany/app/signup.fxml", "Sign Up");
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
