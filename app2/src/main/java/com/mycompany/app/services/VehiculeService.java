package com.mycompany.app.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.app.models.Vehicule;

public class VehiculeService {
    private Connection connection;

    public VehiculeService(Connection connection) {
        this.connection = connection;
    }

    // Récupérer tous les véhicules
    public List<Vehicule> getAllVehicules() {
        List<Vehicule> vehicules = new ArrayList<>();
        String query = "SELECT * FROM vehicules";

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Vehicule vehicule = new Vehicule(
                        resultSet.getInt("id_vehicule"),
                        resultSet.getInt("capacite"),
                        resultSet.getBoolean("disponibilite"),
                        resultSet.getString("matricule")
                );
                vehicules.add(vehicule);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return vehicules;
    }

    // Ajouter un véhicule
    public void addVehicule(Vehicule vehicule) {
        String query = "INSERT INTO vehicules (capacite, disponibilite, matricule) VALUES (?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, vehicule.getCapacite());
            statement.setBoolean(2, vehicule.isDisponibilite());
            statement.setString(3, vehicule.getMatricule());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Supprimer un véhicule par ID
    public void deleteVehicule(int idVehicule) {
        String query = "DELETE FROM vehicules WHERE id_vehicule = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, idVehicule);
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Mettre à jour un véhicule
    public void updateVehicule(Vehicule vehicule) {
        String query = "UPDATE vehicules SET capacite = ?, disponibilite = ?, matricule = ? WHERE id_vehicule = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, vehicule.getCapacite());
            statement.setBoolean(2, vehicule.isDisponibilite());
            statement.setString(3, vehicule.getMatricule());
            statement.setInt(4, vehicule.getIdVehicule());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Méthode pour obtenir l'ID suivant
    public int getNextId() {
        String query = "SELECT MAX(id_vehicule) FROM vehicules";
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                return resultSet.getInt(1) + 1; // L'ID suivant est le maximum + 1
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 1; // Retourne 1 si aucune donnée n'est présente
    }
}