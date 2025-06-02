package com.mycompany.app.controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;

import com.mycompany.app.services.DatabaseConnection;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Tooltip;

public class StatistiqueController {
	
	@FXML
	private RadioButton dailyRadioButton;
	@FXML
	private RadioButton weeklyRadioButton;
	@FXML
	private RadioButton monthlyRadioButton;
	@FXML
	private ToggleGroup periodToggleGroup;

    @FXML
    private Label totalCompaniesLabel;

    @FXML
    private PieChart topCompaniesChart;
    @FXML
    private Label nonDeliveredOrdersCount;

    @FXML
    private Label delayedOrdersCount;
    
    @FXML
    private Label nbvehicules;
    @FXML
    private BarChart<String, Number> cityOrdersChart;

    private Connection connection;

    @FXML
   
    public void initialize() {
        try {
            connection = DatabaseConnection.getConnection();
            loadTotalCompanies();
            loadTopCompanies();
            nonDeliveredOrdersCount.setText(String.valueOf(this.getNbCommandesLivrees()));
            delayedOrdersCount.setText(String.valueOf(this.getNbCommandesEnRetard()));
            nbvehicules.setText(String.valueOf(this.getNbVehicule()));
            loadCityOrderData();
            ToggleGroup periodToggleGroup = new ToggleGroup(); 
         // Set the default selection as "DAY" for daily data
         dailyRadioButton.setToggleGroup(periodToggleGroup);
       
         monthlyRadioButton.setToggleGroup(periodToggleGroup);
         weeklyRadioButton.setToggleGroup(periodToggleGroup);

         monthlyRadioButton.setSelected(true); // Set the default selection to "DAY"
         loadOrdersByPeriodData("MONTH"); // Load default data for "DAY"

         // Add listeners to radio buttons to load data accordingly
         dailyRadioButton.setOnAction(e -> loadOrdersByPeriodData("DAY"));
         monthlyRadioButton.setOnAction(e -> loadOrdersByPeriodData("MONTH"));
         weeklyRadioButton.setOnAction(e -> loadOrdersByPeriodData("WEEK"));
       

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadTotalCompanies() {
        String query = "SELECT COUNT(*) AS total FROM entreprises";

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                int total = resultSet.getInt("total");
                totalCompaniesLabel.setText(""+total);
            }
        } catch (Exception e) {
            e.printStackTrace();
            totalCompaniesLabel.setText("Erreur lors du chargement des données.");
        }
    }

    private void loadTopCompanies() {
        String query = """
            SELECT e.nom, COUNT(c.id) AS nb_commandes
            FROM entreprises e
            JOIN commande c ON e.id = c.id_entreprise
            GROUP BY e.id, e.nom
            ORDER BY nb_commandes DESC
            LIMIT 3
        """;

        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {

            ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList();

            while (rs.next()) {
                String nomEntreprise = rs.getString("nom");
                int nbCommandes = rs.getInt("nb_commandes");

                pieChartData.add(new PieChart.Data(
                    nomEntreprise + "("+ nbCommandes +"commandes)",
                    nbCommandes
                ));
            }

            topCompaniesChart.setData(pieChartData);

            // Ajout des tooltips pour chaque section du PieChart
            pieChartData.forEach(data -> {
                Tooltip tooltip = new Tooltip(data.getName());
                Tooltip.install(data.getNode(), tooltip);
            });

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public int getNbCommandesEnRetard() {

        String query = """

            SELECT COUNT(*) AS nb_retard

            FROM commande

            WHERE etat != 'Livré' AND date_limite <= CURRENT_DATE

        """;



        try (PreparedStatement statement = DatabaseConnection.getConnection().prepareStatement(query);

             ResultSet resultSet = statement.executeQuery()) {



            if (resultSet.next()) {

                return resultSet.getInt("nb_retard");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }



        return 0;

    }



   

    public int getNbCommandesLivrees() {

        String query = """

            SELECT COUNT(*) AS nb_livree

            FROM commande

            WHERE etat = 'Livré'

        """;



        try (PreparedStatement statement = DatabaseConnection.getConnection().prepareStatement(query);

             ResultSet resultSet = statement.executeQuery()) {



            if (resultSet.next()) {

                return resultSet.getInt("nb_livree");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }



        return 0;

    }

   
    public int getNbVehicule() {

        String query = """

            SELECT COUNT(*) AS nb_veh

            FROM vehicules

           

        """;



        try (PreparedStatement statement = DatabaseConnection.getConnection().prepareStatement(query);

             ResultSet resultSet = statement.executeQuery()) {



            if (resultSet.next()) {

                return resultSet.getInt("nb_veh");

            }

        } catch (Exception e) {

            e.printStackTrace();

        }



        return 0;

    }

    
    private void loadCityOrderData() {

        Map<String, Integer> cityOrders = new HashMap<>();



      

        String query = """

            SELECT c.ville, COUNT(o.id) AS total

            FROM commande o

            INNER JOIN clients c ON o.id_client = c.id

            GROUP BY c.ville

            ORDER BY total DESC

            LIMIT 5;

        """;



        try (Connection connection = DatabaseConnection.getConnection(); 

             PreparedStatement preparedStatement = connection.prepareStatement(query);

             ResultSet resultSet = preparedStatement.executeQuery()) {



            while (resultSet.next()) {

                String city = resultSet.getString("ville");

                int totalOrders = resultSet.getInt("total");

                cityOrders.put(city, totalOrders);

            }



        } catch (Exception e) {

            e.printStackTrace();

            System.err.println("Erreur lors du chargement des données pour le graphe : " + e.getMessage());

        }



        updateCityOrdersChart(cityOrders);

    }



    private void updateCityOrdersChart(Map<String, Integer> cityOrders) {

        XYChart.Series<String, Number> series = new XYChart.Series<>();



        for (Map.Entry<String, Integer> entry : cityOrders.entrySet()) {

            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));

        }



        cityOrdersChart.getData().clear(); 

        cityOrdersChart.getData().add(series); 

    }
    
    //*******************************************************************************************
    
    


    private void loadOrdersByPeriodData(String period) {
        try {
            // Charger les données
            Map<String, Integer> orders = getOrdersGroupedBy(period);

            // Créer une nouvelle série pour le graphique
            XYChart.Series<String, Number> series = new XYChart.Series<>();
            series.setName("Commandes par " + period);

            // Ajouter les données à la série
            orders.forEach((periodLabel, total) -> {
                series.getData().add(new XYChart.Data<>(periodLabel, total));
            });

            // Effacer les anciennes données
            ordersByPeriodChart.getData().clear();

            // Ajouter la nouvelle série au graphique
            ordersByPeriodChart.getData().add(series);

            // Réinitialiser l'axe X avec les nouvelles catégories
            CategoryAxis xAxis = (CategoryAxis) ordersByPeriodChart.getXAxis();
            xAxis.getCategories().clear(); // Vider les catégories actuelles
            xAxis.setCategories(FXCollections.observableArrayList(orders.keySet())); // Définir les nouvelles

            // Forcer le redessin
            ordersByPeriodChart.layout(); // Forcer le redessin du graphique
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Erreur lors du chargement des données des périodes : " + e.getMessage());
        }
    }




 

    private Map<String, Integer> getOrdersGroupedBy(String period) throws Exception {
        String query = switch (period) {
            case "DAY" -> """
                SELECT DATE_FORMAT(date_limite, '%Y-%m-%d') AS period, COUNT(*) AS total
                FROM commande
                GROUP BY DATE(date_limite)
                ORDER BY DATE(date_limite)
            """;
            case "WEEK" -> """
                SELECT CONCAT(YEAR(date_limite), '-S', WEEK(date_limite)) AS period, COUNT(*) AS total
                FROM commande
                GROUP BY YEARWEEK(date_limite)
                ORDER BY YEARWEEK(date_limite)
            """;
            case "MONTH" -> """
                SELECT DATE_FORMAT(date_limite, '%Y-%m') AS period, COUNT(*) AS total
                FROM commande
                GROUP BY DATE_FORMAT(date_limite, '%Y-%m')
                ORDER BY DATE_FORMAT(date_limite, '%Y-%m')
            """;
            default -> throw new IllegalArgumentException("Période invalide : " + period);
        };

        Map<String, Integer> orders = new HashMap<>();
        try (PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                String periodLabel = resultSet.getString("period");
                int totalOrders = resultSet.getInt("total");
                
                // Print the data for debugging
                System.out.println("Période: " + periodLabel + " | Total Commandes: " + totalOrders);
                
                orders.put(periodLabel, totalOrders);
            }
        }
        return orders;
    }
    @FXML
    private LineChart<String, Number> ordersByPeriodChart;



   
}
