package com.mycompany.app.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import com.mycompany.app.models.Vehicule;
import com.mycompany.app.services.DatabaseConnection;
import com.mycompany.app.services.VehiculeService;
import java.sql.Connection;
import java.sql.SQLException;

public class VehiculeController {
    @FXML private Button btnAjouter;
    @FXML private Button btnModifier;
    @FXML private Button btnSupprimer;
    @FXML private TableView<Vehicule> vehiculesTableView;
    @FXML
    private TableColumn<Vehicule, Integer> colId;
    @FXML private TableColumn<Vehicule, Integer> colCapacite;
    @FXML private TableColumn<Vehicule, Boolean> colDisponibilite;
    @FXML private TableColumn<Vehicule, String> colMatricule;
    @FXML private StackPane modalContainer;
    @FXML private TextField capaciteField;
    @FXML private CheckBox disponibiliteCheckBox; //select box
    @FXML private TextField matriculeField;

    private final ObservableList<Vehicule> vehicules = FXCollections.observableArrayList();
    private VehiculeService vehiculeService;
    private boolean isModifying = false;

    @FXML
    public void initialize() {
        try {
            Connection connection = DatabaseConnection.getConnection();
            vehiculeService = new VehiculeService(connection);
        } catch (SQLException e) {
            showError("Erreur de connexion", "Impossible de se connecter à la base de données");
            e.printStackTrace();
        }

        setupTableColumns();
        loadVehicules();
        setupTableSelection();
    }

    private void setupTableColumns() {
    	colId.setCellValueFactory(new PropertyValueFactory<>("idVehicule"));
        colCapacite.setCellValueFactory(new PropertyValueFactory<>("capacite"));
        colDisponibilite.setCellValueFactory(new PropertyValueFactory<>("disponibilite"));
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));
        vehiculesTableView.setItems(vehicules);
    }

    private void setupTableSelection() {
        vehiculesTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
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
        Vehicule selectedVehicule = vehiculesTableView.getSelectionModel().getSelectedItem();
        if (selectedVehicule != null) {
            populateFields(selectedVehicule);
            isModifying = true;
            modalContainer.setVisible(true);
        }
    }

    @FXML
    private void handleSupprimer() {
        Vehicule selectedVehicule = vehiculesTableView.getSelectionModel().getSelectedItem();
        if (selectedVehicule != null) {
            if (showConfirmation("Confirmation", "Voulez-vous vraiment supprimer ce véhicule ?")) {
                vehiculeService.deleteVehicule(selectedVehicule.getIdVehicule());
                vehicules.remove(selectedVehicule);
                showInfo("Succès", "Le véhicule a été supprimé avec succès");
            }
        }
    }

    @FXML
    private void handleValidate() {
        if (validateFields()) {
        	
			Vehicule vehicule = new Vehicule(
        		    Integer.parseInt(capaciteField.getText()),
        		    disponibiliteCheckBox.isSelected(), // added for select box
        		    matriculeField.getText()
        		);
            

            if (isModifying) {
                vehiculeService.updateVehicule(vehicule);
                Vehicule selectedVehicule = vehiculesTableView.getSelectionModel().getSelectedItem();
                if (selectedVehicule != null) {
                    selectedVehicule.setCapacite(vehicule.getCapacite());
                    selectedVehicule.setDisponibilite(vehicule.isDisponibilite());
                    selectedVehicule.setMatricule(vehicule.getMatricule());
                    vehiculesTableView.refresh();
                }

                showInfo("Succès", "Le véhicule a été modifié avec succès");
            } else {
                vehiculeService.addVehicule(vehicule);
                vehicules.add(vehicule);
                showInfo("Succès", "Le véhicule a été ajouté avec succès");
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
        capaciteField.clear();
        disponibiliteCheckBox.setSelected(false); // added for CheckBox
        matriculeField.clear();
    }


    private void populateFields(Vehicule vehicule) {
        capaciteField.setText(String.valueOf(vehicule.getCapacite()));
        disponibiliteCheckBox.setSelected(vehicule.isDisponibilite()); // added for check box
        matriculeField.setText(vehicule.getMatricule());
    }


    private boolean validateFields() { //modified for check box
        if (capaciteField.getText().isEmpty() || matriculeField.getText().isEmpty()) {
            showError("Erreur de validation", "Tous les champs sont obligatoires");
            return false;
        }
        try {
            // Ensure capaciteField contains a valid integer
            Integer.parseInt(capaciteField.getText());
        } catch (NumberFormatException e) {
            showError("Erreur de validation", "La capacité doit être un nombre valide");
            return false;
        }
        return true;
    }

    private void loadVehicules() {
        vehicules.clear();
        vehicules.addAll(vehiculeService.getAllVehicules());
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
