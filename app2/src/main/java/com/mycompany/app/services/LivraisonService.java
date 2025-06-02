package com.mycompany.app.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.app.models.Livraison;

public class LivraisonService {
    private Connection connection;

    public LivraisonService(Connection connection) {
        this.connection = connection;
    }

    public List<Livraison> getAllLivraisons() {
        List<Livraison> livraisons = new ArrayList<>();
        String query = "SELECT id, id_véhicule, etat, check_box, temps_moyen, distance FROM livraison";

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Livraison livraison = new Livraison(
                        resultSet.getInt("id"),
                        resultSet.getInt("id_véhicule"),
                        resultSet.getString("etat"),
                        resultSet.getBoolean("check_box"),
                        resultSet.getDouble("temps_moyen"),
                        resultSet.getDouble("distance")
                );
                livraisons.add(livraison);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return livraisons;
    }

    public void updateLivraison(Livraison livraison) {
        String query = "UPDATE livraison SET check_box = ?, etat = ?, temps_moyen = ?, distance = ? WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            // Met à jour la case à cocher (check_box)
            statement.setBoolean(1, livraison.isCheck());
            
            // Met à jour l'état en fonction de la valeur de check
            String etat = livraison.isCheck() ? "Livré" : "En cours";
            statement.setString(2, etat);
            statement.setDouble(3, livraison.getTemps_moyen());
            statement.setDouble(4, livraison.getDistance());
            // Met à jour l'ID de la livraison
            statement.setInt(3, livraison.getId());
            
            int rowsUpdated = statement.executeUpdate();

            if (rowsUpdated > 0) {
                System.out.println("Livraison mise à jour avec succès.");
            } else {
                System.out.println("Aucune livraison mise à jour.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    
    
    public void deletelivraison(int id) {
        String query = "DELETE FROM livraison WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1,id);  // Set the id of the commande to delete
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    


}


