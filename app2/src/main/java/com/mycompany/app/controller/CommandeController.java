package com.mycompany.app.controller;



import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.mycompany.app.models.Client;
import com.mycompany.app.models.Commande;
import com.mycompany.app.models.Entreprise;
import com.mycompany.app.services.ClientService;
import com.mycompany.app.services.CommandeService;
import com.mycompany.app.services.DatabaseConnection;
import com.mycompany.app.services.EntrepriseService;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Callback;
import javafx.util.StringConverter;







public class CommandeController {

	private Integer livraisonId=null; 

    @FXML private Button btnAjouter;

    @FXML private Button btnModifier;

    @FXML private Button btnSupprimer;

    

    @FXML private TableView<Commande> commandesTableView;

    

    @FXML private TableColumn<Commande, Integer> colId;

    @FXML private TableColumn<Commande, String> colClient;

    @FXML private TableColumn<Commande, String> colEntreprise;

    @FXML private TableColumn<Commande, String> colProduit;

    @FXML private TableColumn<Commande, Double> colPoids;

    @FXML private TableColumn<Commande, String> colEtat;

    @FXML private TableColumn<Commande, Boolean> colUrgent;

    @FXML private TableColumn<Commande, LocalDate> colDateLimite;



    @FXML private ComboBox<Client> clientComboBox;

    @FXML private ComboBox<Entreprise> entrepriseComboBox;

    @FXML private TextField produitField;

    @FXML private TextField poidsField;

   // @FXML private TextField etatField;

    @FXML private ToggleGroup etatToggleGroup;

    @FXML private RadioButton enAttenteRadioButton;

    @FXML private RadioButton enCoursRadioButton;

    @FXML private RadioButton livreRadioButton;

    



    @FXML private DatePicker dateLimitePicker;

    @FXML private CheckBox urgentCheckBox;

    @FXML private StackPane modalContainer;



    private ObservableList<Commande> commandes = FXCollections.observableArrayList();

    private CommandeService commandeService;

    private ClientService clientService;

    private EntrepriseService entrepriseService;

    private boolean isModifying = false;

    @FXML

    private StackPane contentArea;

    private boolean test=false;
    @FXML private Button btnGenererMap;



    @FXML

    public void initialize() {

        try {

            Connection connection = DatabaseConnection.getConnection();

            commandeService = new CommandeService(connection);

            clientService = new ClientService();

            entrepriseService = new EntrepriseService(connection);

        } catch (SQLException e) {

            showError("Erreur de connexion", "Impossible de se connecter à la base de données");

            e.printStackTrace();

        }

      

        if (etatToggleGroup == null) {

            etatToggleGroup = new ToggleGroup();  

        }

        enAttenteRadioButton.setToggleGroup(etatToggleGroup);

        enCoursRadioButton.setToggleGroup(etatToggleGroup);

        livreRadioButton.setToggleGroup(etatToggleGroup);

        enAttenteRadioButton.setSelected(true);

        

        setupTableColumns();

        loadCommandes();

        loadClientsAndEntreprises();

        setupComboBoxConverters();

    }



    private void setupTableColumns() {



        colId.setCellValueFactory(new PropertyValueFactory<>("id"));



        colId.setCellFactory(createCustomCellFactory());







        colClient.setCellValueFactory(data -> new SimpleStringProperty(clientService.getClientNameById(data.getValue().getIdClient())));



        colClient.setCellFactory(createCustomCellFactory());







        colEntreprise.setCellValueFactory(data -> new SimpleStringProperty(entrepriseService.getEntrepriseNameById(data.getValue().getIdEntreprise())));



        colEntreprise.setCellFactory(createCustomCellFactory());







        colDateLimite.setCellValueFactory(new PropertyValueFactory<>("dateLimite"));



        colDateLimite.setCellFactory(createCustomCellFactory());







        colProduit.setCellValueFactory(new PropertyValueFactory<>("produit"));



        colProduit.setCellFactory(createCustomCellFactory());







        colPoids.setCellValueFactory(new PropertyValueFactory<>("poids"));



        colPoids.setCellFactory(createCustomCellFactory());







        colEtat.setCellValueFactory(new PropertyValueFactory<>("etat"));



        colEtat.setCellFactory(createCustomCellFactory());







        colUrgent.setCellValueFactory(new PropertyValueFactory<>("urgent"));



        colUrgent.setCellFactory(createUrgentCellFactory());







        commandesTableView.setItems(commandes);



    }



  



    private void loadClientsAndEntreprises() {

        clientComboBox.setItems(FXCollections.observableArrayList(clientService.getAllClients()));

        entrepriseComboBox.setItems(FXCollections.observableArrayList(entrepriseService.getAllEntreprises()));



        setupComboBoxCellFactories(clientComboBox, Client::getNom);

        setupComboBoxCellFactories(entrepriseComboBox, Entreprise::getNom);

    }



    private <T> void setupComboBoxCellFactories(ComboBox<T> comboBox, java.util.function.Function<T, String> mapper) {

        comboBox.setCellFactory(new javafx.util.Callback<ListView<T>, ListCell<T>>() {

            @Override

            public ListCell<T> call(ListView<T> param) {

                return new ListCell<T>() {

                    @Override

                    protected void updateItem(T item, boolean empty) {

                        super.updateItem(item, empty);

                        setText(empty || item == null ? null : mapper.apply(item));

                    }

                };

            }

        });



        comboBox.setButtonCell(new ListCell<T>() {

            @Override

            protected void updateItem(T item, boolean empty) {

                super.updateItem(item, empty);

                setText(empty || item == null ? null : mapper.apply(item));

            }

        });

    }



    private void setupComboBoxConverters() {

        clientComboBox.setConverter(new StringConverter<Client>() {

            @Override

            public String toString(Client client) {

                return client != null ? client.getNom() : "";

            }



            @Override

            public Client fromString(String string) {

                return null;

            }

        });



        entrepriseComboBox.setConverter(new StringConverter<Entreprise>() {

            @Override

            public String toString(Entreprise entreprise) {

                return entreprise != null ? entreprise.getNom() : "";

            }



            @Override

            public Entreprise fromString(String string) {

                return null;

            }

        });

    }

    @FXML

    private void handleSupprimer() {

        Commande selectedCommande = commandesTableView.getSelectionModel().getSelectedItem();

        if (selectedCommande != null) {

            if (showConfirmation("Confirmation", "Voulez-vous vraiment supprimer cette commande ?")) {

                commandeService.deleteCommande(selectedCommande.getId());

                commandes.remove(selectedCommande);

                showInfo("Succès", "La commande a été supprimée avec succès.");

            }

        } else {

            showError("Erreur", "Aucune commande sélectionnée à supprimer.");

        }

    }



    @FXML

    private void handleAjouter() {

        clearFields();

        isModifying = false;

        modalContainer.setVisible(true);


    }


    @FXML

    private void handleValidate() {

        if (validateFields()) {

            Commande commande = createCommandeFromFields();



            if (isModifying) {

                updateSelectedCommande(commande);

            } else {

                addNewCommande(commande);

            }



            clearFields();

            modalContainer.setVisible(false);

        }

    }



    private Commande createCommandeFromFields() {

    	if(livraisonId==null)

    	{

    		  return new Commande(

      		        clientComboBox.getValue().getId(),

      		        entrepriseComboBox.getValue().getId(),

      		        produitField.getText(),

      		        Double.parseDouble(poidsField.getText()),

      		        dateLimitePicker.getValue(),

      		        ((RadioButton) etatToggleGroup.getSelectedToggle()).getText(),

      		        urgentCheckBox.isSelected()

      		      

      		    );

    	}

    	else

    	{        	System.out.println("createcommand" +livraisonId );



    		  return new Commande(

      		        clientComboBox.getValue().getId(),

      		        entrepriseComboBox.getValue().getId(),

      		        produitField.getText(),

      		        Double.parseDouble(poidsField.getText()),

      		        dateLimitePicker.getValue(),

      		        ((RadioButton) etatToggleGroup.getSelectedToggle()).getText(),

      		        urgentCheckBox.isSelected(),

      		        livraisonId 

      		    );

    	}

    }



    private void updateSelectedCommande(Commande commande) {

        Commande selectedCommande = commandesTableView.getSelectionModel().getSelectedItem();

        if (selectedCommande != null) {

            commande.setId(selectedCommande.getId());

            commandeService.updateCommande(commande);

            updateCommandeInTable(selectedCommande, commande);

            showInfo("Succès", "Commande modifiée avec succès.");

        }

    }



    private void addNewCommande(Commande commande) {

    	if(livraisonId==null)

    	{ commandeService.addCommande(commande);

        commandes.add(commande);

        showInfo("Succès", "Commande ajoutée avec succès.");}

    	else

    	{

    		System.out.println("add new Commande"+livraisonId);

    		commandeService.addCommandebyIdLiv(commande,livraisonId);

            commandes.add(commande);

            showInfo("Succès", "Commande ajoutée avec succès.");

    	}

    }



    private void updateCommandeInTable(Commande existing, Commande updated) {

        existing.setIdClient(updated.getIdClient());

        existing.setIdEntreprise(updated.getIdEntreprise());

        existing.setProduit(updated.getProduit());

        existing.setPoids(updated.getPoids());

        existing.setDateLimite(updated.getDateLimite());

        existing.setEtat(updated.getEtat());

        existing.setUrgent(updated.isUrgent());

        commandesTableView.refresh();

    }



    @FXML

    private void handleModifier() {

        Commande selectedCommande = commandesTableView.getSelectionModel().getSelectedItem();

        if (selectedCommande != null) {

            populateFieldsWithCommande(selectedCommande);

            isModifying = true;

            modalContainer.setVisible(true);

        } else {

            showError("Erreur", "Veuillez sélectionner une commande à modifier.");

        }

    }



    private void populateFieldsWithCommande(Commande commande) {

        clientComboBox.getSelectionModel().select(clientService.getClientById(commande.getIdClient()));

        entrepriseComboBox.getSelectionModel().select(entrepriseService.getEntrepriseById(commande.getIdEntreprise()));

        produitField.setText(commande.getProduit());

        poidsField.setText(String.valueOf(commande.getPoids()));

        dateLimitePicker.setValue(commande.getDateLimite());

        urgentCheckBox.setSelected(commande.isUrgent());



        // Sélectionne le bouton radio correspondant à l'état

        switch (commande.getEtat()) {

            case "En attente":

                etatToggleGroup.selectToggle(enAttenteRadioButton);

                break;

            case "En cours":

                etatToggleGroup.selectToggle(enCoursRadioButton);

                break;

            case "Livré":

                etatToggleGroup.selectToggle(livreRadioButton);

                break;

            default:

                etatToggleGroup.selectToggle(enAttenteRadioButton); // Par défaut, "En attente"

        }

    }





    @FXML

    private void handleCancel() {

        modalContainer.setVisible(false);

        clearFields();

    }



  



    private void clearFields() {

        produitField.clear();

        poidsField.clear();

        etatToggleGroup.selectToggle(null);

        enAttenteRadioButton.setSelected(true);

        dateLimitePicker.setValue(null);

        urgentCheckBox.setSelected(false);

        clientComboBox.getSelectionModel().clearSelection();

        entrepriseComboBox.getSelectionModel().clearSelection();

    }



    private boolean validateFields() {

        if (clientComboBox.getValue() == null || entrepriseComboBox.getValue() == null || produitField.getText().isEmpty() ||

            poidsField.getText().isEmpty() || etatToggleGroup.getSelectedToggle() == null || dateLimitePicker.getValue() == null) {

            showError("Erreur de validation", "Tous les champs sont obligatoires");

            return false;

        }

        return true;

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

        alert.setHeaderText(null);  // Optional: you can set a header text, or leave it as null

        alert.setContentText(content);



        // Show the dialog and wait for a response

        ButtonType yesButton = new ButtonType("Oui");

        ButtonType noButton = new ButtonType("Non");

        alert.getButtonTypes().setAll(yesButton, noButton);



        // Capture the user's response

        Optional<ButtonType> result = alert.showAndWait();

        return result.isPresent() && result.get() == yesButton;

    }



    @FXML

    private void handleGenerateMap() {

        try {

            // Load the model.fxml layout

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/mycompany/app/model.fxml"));

            Parent mapPage = loader.load();

            

            // Get reference to the ModelController

            ModelController modelController = loader.getController();

            

            // Optionally pass data if needed

            modelController.generateMap();



            // Replace content in the content area

            contentArea.getChildren().clear();

            contentArea.getChildren().add(mapPage);

            test=true;

        } catch (IOException e) {

            e.printStackTrace(); 

            

        }

    }



    private <T> Callback<TableColumn<Commande, T>, TableCell<Commande, T>> createCustomCellFactory() {



        return column -> new TableCell<Commande, T>() {



            @Override



            protected void updateItem(T item, boolean empty) {



                super.updateItem(item, empty);



                if (empty || item == null) {



                    setText(null);



                    setStyle("");



                } else {



                    setText(item.toString()); 



                    Commande commande = getTableView().getItems().get(getIndex());



                    LocalDate dateLimite = commande.getDateLimite();



                    if (dateLimite != null && (dateLimite.isEqual(LocalDate.now()) || dateLimite.isBefore(LocalDate.now()))) {



                       



                   	 setTextFill(Color.RED); 



                        setFont(Font.font(getFont().getFamily(), FontWeight.BOLD, getFont().getSize()));







                    } else {



                        setTextFill(Color.BLACK);



                        setFont(Font.font(getFont().getFamily(), FontWeight.NORMAL, getFont().getSize()));







                    }



                }



            }



        };



    }



    private Callback<TableColumn<Commande, Boolean>, TableCell<Commande, Boolean>> createUrgentCellFactory() {



   	    return column -> new TableCell<Commande, Boolean>() {



   	        @Override



   	        protected void updateItem(Boolean urgent, boolean empty) {



   	            super.updateItem(urgent, empty);



   	            if (empty || urgent == null) {



   	                setText(null);



   	                setStyle("");



   	            } else {



   	                setText(urgent ? "Urgent" : "Non urgent");



   	                Commande commande = getTableView().getItems().get(getIndex());



   	                LocalDate dateLimite = commande.getDateLimite();



   	                if (dateLimite != null && (dateLimite.isEqual(LocalDate.now()) || dateLimite.isBefore(LocalDate.now()))) {



   	                    setTextFill(Color.RED); 



   	                    setFont(Font.font(getFont().getFamily(), FontWeight.BOLD, getFont().getSize()));







   	                } else {



   	                    setTextFill(Color.BLACK); 



   	                    setFont(Font.font(getFont().getFamily(), FontWeight.NORMAL, getFont().getSize()));







   	                }



   	            }



   	        }



   	    };



   	}

    public void setLivraisonId(Integer livraisonId) {

        this.livraisonId = livraisonId;
        

        if (livraisonId != null) {

        	System.out.println("LivraisonId" +livraisonId );


            loadCommandesByLivraisonId(livraisonId);
            btnGenererMap.setVisible(false);

        } else {

            loadCommandes();

        }

    }

    private void loadCommandes() {

        commandes.clear();

       

        commandes.addAll(commandeService.getAllCommandes());

    }



  

    public void loadCommandesByLivraisonId(int idLivraison) {

        commandes.clear(); 

        List<Commande> commandesList = commandeService.getCommandesByLivraisonId(idLivraison); 

        commandes.addAll(commandesList); 

    }

    

    public boolean gettest()

    {return test;}    

}