package com.mycompany.app.controller;



import java.io.IOException;

import java.sql.Connection;

import java.sql.SQLException;

import java.util.Optional;



import com.mycompany.app.models.Livraison;

import com.mycompany.app.services.DatabaseConnection;

import com.mycompany.app.services.LivraisonService;


import javafx.beans.property.SimpleStringProperty;

import javafx.collections.FXCollections;

import javafx.collections.ObservableList;

import javafx.fxml.FXML;

import javafx.fxml.FXMLLoader;

import javafx.scene.Parent;

import javafx.scene.Scene;

import javafx.scene.control.Alert;

import javafx.scene.control.Button;

import javafx.scene.control.ButtonType;

import javafx.scene.control.TableColumn;

import javafx.scene.control.TableView;

import javafx.scene.control.cell.CheckBoxTableCell;

import javafx.scene.control.cell.PropertyValueFactory;

import javafx.scene.layout.StackPane;

import javafx.stage.Stage;

import javafx.scene.control.TableCell;





public class LivraisonController {



    @FXML private TableView<Livraison> livraisonsTableView;

    @FXML private TableColumn<Livraison, Integer> colId;

    @FXML private TableColumn<Livraison, String> colVéhicule;

    @FXML private TableColumn<Livraison, String> colEtat;

    @FXML private TableColumn<Livraison, Boolean> colCheck;

    @FXML

    private TableColumn<Livraison, Void> listCommande;



    @FXML private StackPane modalContainer;


    @FXML private Button btnModifier;

    boolean isModifying=false;


    private final ObservableList<Livraison> livraisons = FXCollections.observableArrayList();

    private LivraisonService livraisonService;
    @FXML private TableColumn<Livraison, Double> colTempsMoyen; // Nouvelle colonne
    @FXML private TableColumn<Livraison, Double> colDistance;   // Nouvelle colonne


    @FXML

    public void initialize() {

        try {

            Connection connection = DatabaseConnection.getConnection();

            livraisonService = new LivraisonService(connection);

        } catch (SQLException e) {

            e.printStackTrace();

        }



        setupTableColumns();

        loadLivraisons();

    }



    @FXML

    private void setupTableColumns() {

        // Configuration de la colonne ID

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));



        // Configuration de la colonne Véhicule

        colVéhicule.setCellValueFactory(cellData -> 

            new SimpleStringProperty("Véhicule numéro " + cellData.getValue().getId_véhicule())

        );



        // Configuration de la colonne État

        colEtat.setCellValueFactory(new PropertyValueFactory<>("etat"));


        colTempsMoyen.setCellValueFactory(new PropertyValueFactory<>("temps_moyen"));
        colDistance.setCellValueFactory(new PropertyValueFactory<>("distance"));
        // Configuration de la colonne CheckBox

        colCheck.setCellValueFactory(cellData -> cellData.getValue().checkProperty());
        
        colCheck.setEditable(true);

        colCheck.setCellFactory(tc -> {

            CheckBoxTableCell<Livraison, Boolean> cell = new CheckBoxTableCell<>();

            cell.setEditable(true);

            return cell;

        });



        colCheck.setOnEditCommit(event -> {

            boolean checked = event.getNewValue(); // Nouvel état de la case à cocher

            Livraison livraison = event.getRowValue(); // Élément associé à la ligne

            livraison.setCheck(checked);

            handleModifier(); // Appeler la méthode pour traiter l'événement

        });



        // Configuration de la colonne Liste Commandes

        listCommande.setCellFactory(column -> new TableCell<Livraison, Void>() {

            private final Button btn = new Button("Voir Commandes");



            @Override

            protected void updateItem(Void item, boolean empty) {

                super.updateItem(item, empty);

                if (empty) {

                    setGraphic(null);

                } else {

                    setGraphic(btn);

                    btn.setOnAction(event -> {

                        Livraison livraison = getTableView().getItems().get(getIndex());

                        handleListCommandesClick(livraison.getId());

                    });

                }

            }

        });



        // Rendre la table éditable et lui associer les données

        livraisonsTableView.setEditable(true);

        livraisonsTableView.setItems(livraisons);

    }



    private void handleListCommandesClick(int idLivraison) {

    	try {

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/app/commande.fxml"));

            Parent root = loader.load();



            CommandeController commandeController = loader.getController();

            commandeController.setLivraisonId(idLivraison);



            Stage stage = new Stage();

            stage.setScene(new Scene(root));

            stage.show();



        } catch (IOException e) {

            e.printStackTrace();

        }

    }



    

    @FXML

    private void handleModifier() {

        Livraison selected = livraisonsTableView.getSelectionModel().getSelectedItem();

        if (selected != null) {

        	Livraison updatedLivraison = new Livraison(
                    selected.getId(),
                    selected.getId_véhicule(),
                    selected.getEtat(),
                    selected.isCheck(),
                    selected.getTemps_moyen(),
                    selected.getDistance()
                );

            livraisonService.updateLivraison(updatedLivraison);

            isModifying = true;



            showInfo("Modification réussie", "La livraison a été modifiée avec succès.");



            loadLivraisons();

        } else {

            showError("Erreur", "Veuillez sélectionner une commande à modifier.");

        }

    }

    

    @FXML

    private void handleSupprimer() {

        Livraison selected = livraisonsTableView.getSelectionModel().getSelectedItem();

        if (selected != null) {

            if (showConfirmation("Confirmation", "Voulez-vous vraiment supprimer cette commande ?")) {

            	livraisonService.deletelivraison(selected.getId());

                showInfo("Succès", "La commande a été supprimée avec succès.");

                loadLivraisons();



            }

        } else {

            showError("Erreur", "Aucune commande sélectionnée à supprimer.");

        }

    }



    

  

    private void showInfo(String title, String content) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);

        alert.setContentText(content);

        

        // Ajouter un événement au bouton OK pour recharger la table après la fermeture de l'alerte

        alert.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                loadLivraisons();  // Rafraîchir les données de la table

            }

        });

    }



    

    

    

    private void loadLivraisons() {

        livraisons.clear();

        livraisons.addAll(livraisonService.getAllLivraisons());

        livraisonsTableView.setItems(livraisons);

    }

    

    

    

    private void showError(String title, String content) {

        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle(title);

        alert.setContentText(content);

        alert.showAndWait();

    }

    

    private boolean showConfirmation(String title, String content) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

        alert.setTitle(title);

        alert.setHeaderText(null);  

        alert.setContentText(content);



        ButtonType yesButton = new ButtonType("Oui");

        ButtonType noButton = new ButtonType("Non");

        alert.getButtonTypes().setAll(yesButton, noButton);



        Optional<ButtonType> result = alert.showAndWait();

        return result.isPresent() && result.get() == yesButton;

    }

    

  

    

    

    

    

}