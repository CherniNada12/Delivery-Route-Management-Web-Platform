package com.mycompany.app.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.app.models.Client;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class ClientService {
    private  ObservableList<Client> clients = FXCollections.observableArrayList();
    public ObservableList<Client> getClients() {
    	clients=this.getAllClients();
        return clients;
    }


    public void ajouterClient(Client client) {
        if (this.ajouterClientData(client)) {
            clients.add(client);
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setHeaderText(null);
            alert.setContentText("Client ajouté avec succès !");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Echec de l'ajout du client. Veuillez réessayer.");
            alert.showAndWait();
        }
    }

    public  boolean ajouterClientData(Client client) {
   		 String insertClientQuery = "INSERT INTO clients (nom, telephone, x, y,ville) VALUES (?, ?, ?, ?,?)";
   	            try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(insertClientQuery, Statement.RETURN_GENERATED_KEYS)) {
   	                stmt.setString(1, client.getNom());
   	                stmt.setString(2, client.getTelephone());
   	                stmt.setDouble(3, client.getX());
   	                stmt.setDouble(4, client.getY());
   	                stmt.setString(5, client.getVille());

   	                int affectedRows = stmt.executeUpdate();

   	                if (affectedRows > 0) {
   	                  
   	                        return true;
   	                    
   	                
   	                }
   	                else {return false;}
   	        } catch (SQLException e) {
   	            e.printStackTrace();
   	   	        return false;

   	        }
   	    }

    

public void modifierClient(Client ancienClient, Client nouveauClient) {
    int index = clients.indexOf(ancienClient);
    
    if (index >= 0) {
        if (modifierClientData(nouveauClient)) {
            clients.set(index, nouveauClient);
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setHeaderText(null);
            alert.setContentText("Client modifié avec succès !");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Échec de la modification du client. Veuillez réessayer.");
            alert.showAndWait();
        }
    }
    
}
    public  boolean modifierClientData(Client client) {
            String updateClientQuery = "UPDATE clients SET nom = ?, telephone = ?, x = ?, y = ? , ville = ? WHERE id = ?";
            try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(updateClientQuery)) {
                stmt.setString(1, client.getNom());
                stmt.setString(2, client.getTelephone());
                stmt.setDouble(3, client.getX());
                stmt.setDouble(4, client.getY());
                stmt.setString(5, client.getVille());

                stmt.setInt(6, client.getId());
                stmt.executeUpdate();
            

         

            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
       
    }

    public void supprimerClient(Client client) {
        if (this.supprimerClientData(client.getId())) {
            clients.remove(client);
            Alert alert = new Alert(AlertType.INFORMATION);
            alert.setTitle("Succès");
            alert.setHeaderText(null);
            alert.setContentText("Client supprimé avec succès !");
            alert.showAndWait();
        } else {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Erreur");
            alert.setHeaderText(null);
            alert.setContentText("Échec de la suppression du client. Veuillez réessayer.");
            alert.showAndWait();
        }
    }
    public  boolean supprimerClientData(int clientId) {
            String deleteClientQuery = "DELETE FROM clients WHERE id = ?";
            try (PreparedStatement stmtAssoc = DatabaseConnection.getConnection().prepareStatement(deleteClientQuery )) {
                stmtAssoc.setInt(1, clientId);
                stmtAssoc.executeUpdate();
            return true;

           
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public ObservableList<Client> getAllClients() {
        ObservableList<Client> clientslist = FXCollections.observableArrayList();
        String query = "SELECT * FROM clients";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Client client = new Client(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("telephone"),
                    rs.getString("ville"),
                    rs.getDouble("x"),
                    rs.getDouble("y")
                );
                clientslist.add(client);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        for (Client c: clientslist)
        {System.out.println(c.getVille()+" ");}
        return clientslist;
    }
    
    
    
    
    
    public List<String> getAllClientsNames() {
        List <String> Names = new ArrayList<>();
        String query = "SELECT nom FROM clients";

        try (Connection conn = DatabaseConnection.getConnection();
        	PreparedStatement statement = conn.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                       String n= resultSet.getString("nom");
                       Names.add(n);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Names;
    }

    public String getClientNameById(int clientId) {
        String sql = "SELECT nom FROM clients WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
        	PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, clientId);
            ResultSet resultSet = stmt.executeQuery();
            
            if (resultSet.next()) {
                return resultSet.getString("nom");  
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Client not found";  // Si l'ID n'existe pas
    }

    
    public Client getClientById(int idClient) {
        String query = "SELECT * FROM clients WHERE id = ?";
        Client client = null;

        try (Connection conn = DatabaseConnection.getConnection();
        	PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, idClient);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    client = new Client(
                        resultSet.getInt("id"),
                        resultSet.getString("nom"),
                        resultSet.getString("telephone"), 
                        resultSet.getString("ville")
                    );
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return client;
    }


    
    
    
    
    
    
}
