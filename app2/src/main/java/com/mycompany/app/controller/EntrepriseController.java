package com.mycompany.app.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import com.mycompany.app.models.Entreprise;
import com.mycompany.app.services.*;
import java.sql.Connection;
import java.sql.SQLException;

public class EntrepriseController {
    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private TableView<Entreprise> entreprisesTableView;
    @FXML private TableColumn<Entreprise, String> colNom;
    @FXML private TableColumn<Entreprise, String> colLocalisation;
    @FXML private TableColumn<Entreprise, String> colNumTelephone;
    @FXML private TableColumn<Entreprise, String> colEmail;
    @FXML private StackPane modalContainer;
    @FXML private TextField nomField;
    @FXML private TextField localisationField;
    @FXML private TextField telephoneField;
    @FXML private TextField emailField;

    private final ObservableList<Entreprise> entreprises = FXCollections.observableArrayList();
    private EntrepriseService entrepriseService;
    private boolean isModifying = false;

    @FXML
    public void initialize() {
        try {
            Connection connection = DatabaseConnection.getConnection();
            entrepriseService = new EntrepriseService(connection);
        } catch (SQLException e) {
            showError("Erreur de connexion", "Impossible de se connecter à la base de données");
            e.printStackTrace();
        }

        setupTableColumns();
        loadEntreprises();
        setupTableSelection();
    }

    private void setupTableColumns() {
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colLocalisation.setCellValueFactory(new PropertyValueFactory<>("localisation"));
        colNumTelephone.setCellValueFactory(new PropertyValueFactory<>("numTelephone"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        entreprisesTableView.setItems(entreprises);
    }

    private void setupTableSelection() {
        entreprisesTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            btnModifier.setDisable(newSelection == null);
            btnSupprimer.setDisable(newSelection == null);
        });
    }

    @FXML
    private void handleAjouter() {
        clearFields();
        isModifying = false;
        modalContainer.setVisible(true);
    }

    @FXML
    private void handleModifier() {
        Entreprise selectedEntreprise = entreprisesTableView.getSelectionModel().getSelectedItem();
        if (selectedEntreprise != null) {
            populateFields(selectedEntreprise);
            isModifying = true;
            modalContainer.setVisible(true);
        }
    }

    @FXML
    private void handleSupprimer() {
        Entreprise selectedEntreprise = entreprisesTableView.getSelectionModel().getSelectedItem();
        if (selectedEntreprise != null) {
            if (showConfirmation("Confirmation", "Voulez-vous vraiment supprimer cette entreprise ?")) {
                entrepriseService.deleteEntreprise(selectedEntreprise.getNom());
                entreprises.remove(selectedEntreprise);
                showInfo("Succès", "L'entreprise a été supprimée avec succès");
            }
        }
    }

    @FXML
    private void handleValidate() {
        if (validateFields()) {
            Entreprise entreprise = new Entreprise(
                nomField.getText(),
                localisationField.getText(),
                telephoneField.getText(),
                emailField.getText()
            );

            if (isModifying) {
                entrepriseService.updateEntreprise(entreprise);
                Entreprise selectedEntreprise = entreprisesTableView.getSelectionModel().getSelectedItem();
                if (selectedEntreprise != null) {
                    selectedEntreprise.setLocalisation(entreprise.getLocalisation());
                    selectedEntreprise.setNumTelephone(entreprise.getNumTelephone());
                    selectedEntreprise.setEmail(entreprise.getEmail());
                 
                    entreprisesTableView.refresh();
                }
                
                showInfo("Succès", "L'entreprise a été modifiée avec succès");
            } else {
                entrepriseService.addEntreprise(entreprise);
                entreprises.add(entreprise);
                showInfo("Succès", "L'entreprise a été ajoutée avec succès");
            }

            clearFields();
            modalContainer.setVisible(false);
        }
    }


    @FXML
    private void handleCancel() {
        modalContainer.setVisible(false);
        clearFields();
    }

    private void clearFields() {
        nomField.clear();
        localisationField.clear();
        telephoneField.clear();
        emailField.clear();
    }

    private void populateFields(Entreprise entreprise) {
        nomField.setText(entreprise.getNom());
        localisationField.setText(entreprise.getLocalisation());
        telephoneField.setText(entreprise.getNumTelephone());
        emailField.setText(entreprise.getEmail());
    }

    private boolean validateFields() {
        if (nomField.getText().isEmpty() || localisationField.getText().isEmpty() ||
            telephoneField.getText().isEmpty() || emailField.getText().isEmpty()) {
            showError("Erreur de validation", "Tous les champs sont obligatoires");
            return false;
        }
        return true;
    }

    private void loadEntreprises() {
        entreprises.clear();
        entreprises.addAll(entrepriseService.getAllEntreprises());
    }

    private void showError(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showInfo(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private boolean showConfirmation(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle(title);
        alert.setContentText(content);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }
}