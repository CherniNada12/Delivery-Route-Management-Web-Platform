package com.mycompany.app.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.layout.StackPane;
import javafx.scene.web.WebView;

public class ModelController {
    @FXML private WebView mapView;
    @FXML private ProgressIndicator spinner;
    CommandeController cmd= new CommandeController();
    @FXML
    private StackPane contentArea;
    
    
    @FXML
   
    public void initialize() {
        if (cmd.gettest() == false) {
            this.generateMap2();
        } else {
        mapView = null;
            this.generateMap();
           
        }
    }

    @FXML
    public void generateMap() {
        // Show the spinner
        spinner.setVisible(true);

        new Thread(() -> {
            try {
                ProcessBuilder pb = new ProcessBuilder("python","script.py");
                pb.redirectErrorStream(true);
                Process process = pb.start();

                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
                process.waitFor();

                Thread.sleep(10000);

                Platform.runLater(() -> {
                    spinner.setVisible(false);
                   
                    String projectPath = System.getProperty("user.dir"); // Par défaut, pointe vers `my-app`
                   
                    // Construire le chemin relatif vers carte_vehicule.html
                    String mapHtmlPath = "file:///" + projectPath + "/carte_vehicule.html";
                   
                    // Charger la carte dans le WebView
                    mapView.getEngine().load(mapHtmlPath);
                   
                   
                   
                   
                });
            } catch (Exception e) {
                e.printStackTrace();
                Platform.runLater(() -> spinner.setVisible(false));
            }
        }).start();
    }
   
    public void generateMap2() {
        new Thread(() -> {
            try {
                String projectPath = System.getProperty("user.dir");
                String mapHtmlPath = "file:///" + projectPath + "/carte_vehicule.html";                
                Platform.runLater(() -> {
                    mapView.getEngine().load(mapHtmlPath);
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }
    @FXML
    private void redirectToLivraison() {
        try {
            // Load the livraison.fxml layout
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/app/livraison.fxml"));
            Parent livraisonPage = loader.load();

            // Replace content in the content area
            contentArea.getChildren().clear();
            contentArea.getChildren().add(livraisonPage);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    

   
     
}