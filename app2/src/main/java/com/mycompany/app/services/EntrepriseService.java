package com.mycompany.app.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.mycompany.app.models.Entreprise;

public class EntrepriseService {
    private Connection connection;

    public EntrepriseService(Connection connection) {
        this.connection = connection;
    }
    
    public List<Entreprise> getAllEntreprises() {
        List<Entreprise> entreprises = new ArrayList<>();
        String query = "SELECT * FROM entreprises";

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Entreprise entreprise = new Entreprise(
                		resultSet.getInt("id"),
                        resultSet.getString("nom"),
                        resultSet.getString("localisation"),
                        resultSet.getString("num_telephone"),
                        resultSet.getString("email")
                );
                entreprises.add(entreprise);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return entreprises;
    }

    public void addEntreprise(Entreprise entreprise) {
        String query = "INSERT INTO entreprises (nom, localisation, num_telephone, email) VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, entreprise.getNom());
            statement.setString(2, entreprise.getLocalisation());
            statement.setString(3, entreprise.getNumTelephone());
            statement.setString(4, entreprise.getEmail());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEntreprise(String nom) {
        String query = "DELETE FROM entreprises WHERE nom = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, nom);
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateEntreprise(Entreprise entreprise) {
        String query = "UPDATE entreprises SET localisation = ?, num_telephone = ?, email = ? WHERE nom = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, entreprise.getLocalisation());
            statement.setString(2, entreprise.getNumTelephone());
            statement.setString(3, entreprise.getEmail());
            statement.setString(4, entreprise.getNom());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   
public String getEntrepriseNameById(int entrepriseId) {
        String sql = "SELECT nom FROM entreprises WHERE id = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, entrepriseId);
            ResultSet resultSet = stmt.executeQuery();
            
            if (resultSet.next()) {
                return resultSet.getString("nom"); 
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return "Entreprise not found"; 
    }
    
    



		public Entreprise getEntrepriseById(int idEntreprise) {
		    String query = "SELECT * FROM entreprises WHERE id = ?";
		    Entreprise entreprise = null;
		
		    try (PreparedStatement statement = connection.prepareStatement(query)) {
		        statement.setInt(1, idEntreprise);
		        try (ResultSet resultSet = statement.executeQuery()) {
		            if (resultSet.next()) {
		                entreprise = new Entreprise(
		                    resultSet.getInt("id"),
		                    resultSet.getString("nom"),
		                    resultSet.getString("localisation"),
		                    resultSet.getString("num_telephone"),
		                    resultSet.getString("email")
		                );
		            }
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		    }
		
		    return entreprise;
		}





















       
    
}

