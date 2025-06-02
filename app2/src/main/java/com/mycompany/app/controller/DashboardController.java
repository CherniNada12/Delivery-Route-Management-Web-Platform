package com.mycompany.app.controller;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class DashboardController {

    @FXML
    private BorderPane rootPane;

    @FXML
    private Label contentLabel;
    
    @FXML
    private Label welcomeLabel;



    @FXML
    public void handleClientsClick() {
        try {
            Node clientsView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/clients.fxml"));
            rootPane.setCenter(clientsView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public void handleEntreprisesClick() {
        try {
            Node entreprisesView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/entreprises.fxml"));
            rootPane.setCenter(entreprisesView);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    // Véhicules button click
    public void handleVehiculesClick() {
    	System.out.println("Vehicules button clicked!");
        try {
            Node vehiculesView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/vehicules.fxml"));
            rootPane.setCenter(vehiculesView);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    
   
    @FXML
    public void handleCommandeClick() {
        try {
            Node commandeView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/commande.fxml"));
            rootPane.setCenter(commandeView);
        } catch (IOException e) {
            System.err.println("Error loading commande.fxml: " + e.getMessage());
            e.printStackTrace();
        }
    }
    @FXML
    public void handlemodelClick() {
        try {
            Node modView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/model.fxml"));
            rootPane.setCenter(modView);
        } catch (IOException e) {
            System.err.println("Error loading model.fxml: " + e.getMessage());
            e.printStackTrace();
        }
    } 
    
    public void handleStaistiqueClick() {
    	 try {
             Node statView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/statistiques.fxml"));
             rootPane.setCenter(statView);
         } catch (IOException e) {
             System.err.println("Error loading statistiques.fxml: " + e.getMessage());
             e.printStackTrace();
         }
    }
    public void handlelivraisonClick() {

        try {

            Node livraisonView = FXMLLoader.load(getClass().getResource("/com/mycompany/app/livraison.fxml"));

            rootPane.setCenter(livraisonView);

        } catch (IOException e) {

            System.err.println("Error loading commande.fxml: " + e.getMessage());

            e.printStackTrace();

        }

    } 
    
    public void handleLogoutClick() {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle("Confirmation de déconnexion");
        alert.setHeaderText(null);
        alert.setContentText("Voulez-vous vraiment vous déconnecter ?");

        ButtonType buttonTypeYes = new ButtonType("Oui");
        ButtonType buttonTypeNo = new ButtonType("Non");
        alert.getButtonTypes().setAll(buttonTypeYes, buttonTypeNo);

        alert.showAndWait().ifPresent(response -> {
            if (response == buttonTypeYes) {
                try {
                    Node log = FXMLLoader.load(getClass().getResource("/com/mycompany/app/login.fxml"));

                    rootPane.setCenter(log);

                    rootPane.setLeft(null);  // Supprimer la barre latérale
                    rootPane.setTop(null);   // Supprimer le header

                } catch (IOException e) {
                    System.err.println("Error loading login.fxml: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
    }

    public void closeLivraisonWindow() {

        Stage currentStage = (Stage) rootPane.getScene().getWindow();

      

        currentStage.close();

    }
    
    

    public void setUsername(String username) {
        welcomeLabel.setText("Bienvenue, " + username + "!");
    }
}
