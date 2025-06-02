package com.mycompany.app.controller;

import com.mycompany.app.models.Client;
import com.mycompany.app.services.ClientService;

import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import netscape.javascript.JSObject;

public class ClientController {
    @FXML private TableView<Client> clientTableView;
    @FXML private TableColumn<Client, String> colNom;
    @FXML private TableColumn<Client, String> colTelephone;
    @FXML private TableColumn<Client, String> colVille;
    @FXML private TableColumn<Client, Number> colLatitude;
    @FXML private TableColumn<Client, Number> colLongitude;
   
    
   // @FXML private StackPane modalOverlay;
    @FXML private StackPane modalContainer;
    @FXML private TextField nomField;
    @FXML private TextField telephoneField;
    @FXML private WebView mapWebView;
    
    private final ClientService clientService;
    private WebEngine webEngine;
    private Client clientEnEdition;
    private boolean isNewClient;

    public ClientController() {
        this.clientService = new ClientService();
    }

    @FXML
    public void initialize() {
        setupTableColumns();
        setupMap();
        loadClients();
    }

    private void setupTableColumns() {
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colTelephone.setCellValueFactory(new PropertyValueFactory<>("telephone"));
        colVille.setCellValueFactory(new PropertyValueFactory<>("ville"));
        colLatitude.setCellValueFactory(new PropertyValueFactory<>("x"));
        colLongitude.setCellValueFactory(new PropertyValueFactory<>("y"));
    }

    private void setupMap() {
        webEngine = mapWebView.getEngine();
        String mapHtmlPath = getClass().getResource("/com/mycompany/app/map.html").toExternalForm();
        webEngine.load(mapHtmlPath);

        webEngine.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == javafx.concurrent.Worker.State.SUCCEEDED) {
                JSObject window = (JSObject) webEngine.executeScript("window");
                window.setMember("javaController", this);
            }
        });
    }

    private void loadClients() {
        clientTableView.setItems(clientService.getClients());
    }

    @FXML
    private void handleAjouter() {
    	isNewClient = true;
        clientEnEdition = new Client();

        clearFields();
      //  modalOverlay.setVisible(true); // Rendre le modalOverlay visible
        modalContainer.setVisible(true);
    }

    @FXML
    private void handleModifier() {
        clientEnEdition = clientTableView.getSelectionModel().getSelectedItem();
        if (clientEnEdition != null) {
            isNewClient = false;
            updateFormFields();
            modalContainer.setVisible(true);
        } 
    }

    @FXML
    private void handleSupprimer() {
        Client selectedClient = clientTableView.getSelectionModel().getSelectedItem();
        if (selectedClient != null) {
            clientService.supprimerClient(selectedClient);
        } 
    }


    @FXML
    private void handleOpenMap() {
        // Rendre le WebView visible
        mapWebView.setVisible(true);

        
        // Vous pouvez ajuster la taille de la modal pour qu'elle soit plus grande lorsque la carte est affichée
        modalContainer.setMinWidth(700);  // Élargir la largeur de la modal
        modalContainer.setMaxWidth(700);  // Fixer la largeur de la modal
        modalContainer.setMinHeight(700); // Augmenter la hauteur de la modal
        modalContainer.setMaxHeight(700); // Fixer la hauteur de la modal

        // Vérifiez si le client a des coordonnées de localisation et centrez la carte sur ces coordonnées
        if (clientEnEdition != null && clientEnEdition.getX() != 0) {
            // Appelez le script JavaScript pour centrer la carte avec les coordonnées du client
            webEngine.executeScript(String.format(
                "centerMap(%f, %f)", 
                clientEnEdition.getX(), 
                clientEnEdition.getY()
            ));
        }
    }


    public void updateCoordinates(double lat, double lng, String city) {
        if (clientEnEdition != null) {
            clientEnEdition.setX(lat);
            clientEnEdition.setY(lng);
            clientEnEdition.setVille(city);

        }
    }

    @FXML
    private void handleValidate() {
        if (validateInputs()) {
            updateClientData();
            saveClient();
            modalContainer.setVisible(false);
          //  modalOverlay.setVisible(false);
            mapWebView.setVisible(false);
        }
    }

    @FXML
    private void handleCancel() {
        modalContainer.setVisible(false);
        mapWebView.setVisible(false);
    }

    private void updateFormFields() {
        nomField.setText(clientEnEdition.getNom());
        telephoneField.setText(clientEnEdition.getTelephone());
    }

    private void updateClientData() {
        clientEnEdition.setNom(nomField.getText());
        clientEnEdition.setTelephone(telephoneField.getText());
        
    }

    private void saveClient() {
        if (isNewClient) {
        	
            clientService.ajouterClient(clientEnEdition);
        } else {
            clientService.modifierClient(clientTableView.getSelectionModel().getSelectedItem(), clientEnEdition);
        }
    }

    private boolean validateInputs() {
        if (nomField.getText().isEmpty() || telephoneField.getText().isEmpty()) {
            return false;
        }
        return true;
    }

    private void clearFields() {
        nomField.clear();
        telephoneField.clear();
    }
}