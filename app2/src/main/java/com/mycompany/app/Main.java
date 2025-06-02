package com.mycompany.app;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws IOException {
    	
    	
    	
    	// Ensure the path is correctly specified
    	Parent root = FXMLLoader.load(getClass().getResource("/com/mycompany/app/login.fxml")); 
    	primaryStage.setTitle("Login Application"); 
    	primaryStage.setScene(new Scene(root, 700, 700));
    	
        primaryStage.setFullScreen(true); // Forcer le plein écran
        primaryStage.setFullScreenExitHint(""); // Supprimer l'indication de sortie
        primaryStage.setFullScreenExitKeyCombination(null); // Désactiver la sortie
        
        
    	primaryStage.show();
    	
       /* // Créer un bouton
        Button btn = new Button("Afficher la Position Actuelle");
        Label label = new Label();

        // Appliquer un style au bouton
        btn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 14px;");

        // Définir l'action du bouton
        btn.setOnAction(event -> {
            // Appeler la méthode pour obtenir la position
            String location = App.executeLocationTask();
            label.setText(location);

            // Afficher une alerte avec la position
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Position Actuelle");
            alert.setHeaderText(null);
            alert.setContentText(location);
            alert.showAndWait();
        });

        // Créer une mise en page verticale
        VBox root = new VBox(20);
        root.setStyle("-fx-padding: 20; -fx-alignment: center; -fx-background-color: #f0f0f0;");
        root.getChildren().addAll(btn, label);

        // Créer et définir la scène
        Scene scene = new Scene(root, 400, 300);
        primaryStage.setTitle("JavaFX Application");
        primaryStage.setScene(scene);
        primaryStage.show();*/
    	
    
    	        
    	    


    }

    public static void main(String[] args) {
        launch(args);
    }
}
