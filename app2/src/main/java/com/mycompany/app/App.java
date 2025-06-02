package com.mycompany.app;



import java.io.BufferedReader;

import java.io.InputStreamReader;

import java.net.HttpURLConnection;

import java.net.URL;

import org.json.JSONObject; // Nécessite la bibliothèque JSON (ajoutez-la au projet)



public class App {

    public static String executeLocationTask() {

        try {

            // URL de l'API

            String apiUrl = "https://ipinfo.io/json";



            // Connexion HTTP

            URL url = new URL(apiUrl);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");



            // Lire la réponse

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));

            String inputLine;

            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {

                response.append(inputLine);

            }

            in.close();



            // Analyser le JSON

            JSONObject jsonResponse = new JSONObject(response.toString());

            String ip = jsonResponse.getString("ip");

            String city = jsonResponse.getString("city");

            String region = jsonResponse.getString("region");

            String country = jsonResponse.getString("country");

            String location = jsonResponse.getString("loc");



            // Créer une chaîne avec les résultats

            return "Adresse IP : " + ip + "\nVille : " + city + "\nRégion : " + region + "\nPays : " + country + "\nLocalisation : " + location;

        } catch (Exception e) {

            e.printStackTrace();

            return "Erreur lors de la récupération de la localisation.";

        }

    }

}





