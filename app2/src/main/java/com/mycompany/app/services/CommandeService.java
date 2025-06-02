package com.mycompany.app.services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mycompany.app.models.Commande;

public class CommandeService {
    private Connection connection;

    public CommandeService(Connection connection) {
        this.connection = connection;
    }

    // Récupérer toutes les commandes avec les noms des clients et entreprises
    public List<Commande> getAllCommandes() {
        List<Commande> commandes = new ArrayList<>();
        String query = """
            SELECT c.id, c.id_client, cl.nom AS client_name, c.id_entreprise, e.nom AS entreprise_name,
                   c.produit, c.poids, c.date_limite, c.etat, c.urgent
            FROM commande c
            JOIN clients cl ON c.id_client = cl.id
            JOIN entreprises e ON c.id_entreprise = e.id
        """;

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                Commande commande = new Commande(
                        resultSet.getInt("id"),
                        resultSet.getInt("id_client"),
                        resultSet.getString("client_name"),
                        resultSet.getInt("id_entreprise"),
                        resultSet.getString("entreprise_name"),
                        resultSet.getString("produit"),
                        resultSet.getDouble("poids"),
                        resultSet.getDate("date_limite").toLocalDate(),
                        resultSet.getString("etat"),
                        resultSet.getBoolean("urgent")
                );
                commandes.add(commande);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return commandes;
    }

    // Ajouter une nouvelle commande
    public void addCommande(Commande commande) {
        String query = "INSERT INTO commande (id_client, id_entreprise, produit, poids, date_limite, etat, urgent) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS)) {
            // Remplissage des paramètres de la requête
            statement.setInt(1, commande.getIdClient());
            statement.setInt(2, commande.getIdEntreprise());
            statement.setString(3, commande.getProduit());
            statement.setDouble(4, commande.getPoids());
            statement.setDate(5, java.sql.Date.valueOf(commande.getDateLimite()));
            statement.setString(6, commande.getEtat());
            statement.setBoolean(7, commande.isUrgent());

            // Exécution de la requête
            statement.executeUpdate();

            // Récupération des clés générées (ID)
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) { // Utilisez 'statement' au lieu de 'stmt'
                if (generatedKeys.next()) {
                    commande.setId(generatedKeys.getInt(1)); // Met à jour l'objet Commande avec l'ID généré
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void addCommandebyIdLiv(Commande commande,int id ) {
        String queryCheckLivraison = "SELECT COUNT(*) FROM livraison WHERE id = ?";
        String queryInsertCommande = "INSERT INTO commande (id_client, id_entreprise, produit, poids, date_limite, etat, urgent, id_livraison) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement checkStatement = connection.prepareStatement(queryCheckLivraison)) {
            checkStatement.setInt(1, id);
            ResultSet rs = checkStatement.executeQuery();
           
            if (rs.next() && rs.getInt(1) > 0) {
                try (PreparedStatement statement = connection.prepareStatement(queryInsertCommande, PreparedStatement.RETURN_GENERATED_KEYS)) {
                    statement.setInt(1, commande.getIdClient());
                    statement.setInt(2, commande.getIdEntreprise());
                    statement.setString(3, commande.getProduit());
                    statement.setDouble(4, commande.getPoids());
                    statement.setDate(5, java.sql.Date.valueOf(commande.getDateLimite()));
                    statement.setString(6, "En cours");
                    statement.setBoolean(7, commande.isUrgent());
                    statement.setInt(8, id);

                    statement.executeUpdate();

                   
                }
            } else {
                System.out.println("L'id_livraison spécifié n'existe pas dans la table 'livraison'."+id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


   
   
   
    // modifier une  commande
   
    public void updateCommande(Commande commande) {
        String query = "UPDATE commande SET id_client = ?, id_entreprise = ?, produit = ?, poids = ?, date_limite = ?, etat = ?, urgent = ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, commande.getIdClient());
            statement.setInt(2, commande.getIdEntreprise());
            statement.setString(3, commande.getProduit());
            statement.setDouble(4, commande.getPoids());
            statement.setDate(5, java.sql.Date.valueOf(commande.getDateLimite()));
            statement.setString(6, commande.getEtat());
            statement.setBoolean(7, commande.isUrgent());
            statement.setInt(8, commande.getId());
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

 // Supprimer une commande
    public void deleteCommande(int commandeId) {
        String query = "DELETE FROM commande WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, commandeId);  // Set the id of the commande to delete
            statement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
   
    public List<Commande> getCommandesByLivraisonId(int idLivraison) {
        List<Commande> commandes = new ArrayList<>();
        String query = """
            SELECT c.id, c.id_client, cl.nom AS client_name, c.id_entreprise, e.nom AS entreprise_name,
                   c.produit, c.poids, c.date_limite, c.etat, c.urgent
            FROM commande c
            JOIN clients cl ON c.id_client = cl.id
            JOIN entreprises e ON c.id_entreprise = e.id
            WHERE c.id_livraison = ?
        """;
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idLivraison);
            ResultSet resultSet = stmt.executeQuery();
            while (resultSet.next()) {
                commandes.add(new Commande(
                    resultSet.getInt("id"),
                    resultSet.getInt("id_client"),
                    resultSet.getString("client_name"),
                    resultSet.getInt("id_entreprise"),
                    resultSet.getString("entreprise_name"),
                    resultSet.getString("produit"),
                    resultSet.getDouble("poids"),
                    resultSet.getDate("date_limite").toLocalDate(),
                    resultSet.getString("etat"),
                    resultSet.getBoolean("urgent")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return commandes;
    }




}