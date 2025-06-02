import mysql.connector
import numpy as np
from sklearn.cluster import KMeans
import folium
from scipy.spatial.distance import euclidean
import tkinter as tk
from tkinter import messagebox

# Pour optimiser l'assignement des véhicules aux tournées
def show_alert(message):
    root = tk.Tk()
    root.withdraw()  
    messagebox.showwarning("Alerte de capacité", message)
    root.destroy()

def sort_vehicles_and_clusters(vehicules, clusters_weights): 
    # Trie les véhicules par capacité (décroissant)
    sorted_vehicles = dict(sorted(
        vehicules.items(),
        key=lambda x: x[1]['capacite'],
        reverse=True
    ))
    
    # Trie les clusters par poids total (décroissant)
    sorted_clusters = dict(sorted(
        clusters_weights.items(),
        key=lambda x: x[1],
        reverse=True
    ))
    
    return sorted_vehicles, sorted_clusters
    
def execute_code():
    try:
        conn = mysql.connector.connect(
            host="localhost",
            user="root",
            password="",
            database="mini_projet"
        )

        cursor = conn.cursor()

        # Récupérer les informations des clients
        cursor.execute(""" 
        SELECT c.id, c.nom, c.telephone, c.ville, c.x, c.y, com.poids, com.id as commande_id
		FROM commande com
		JOIN clients c ON c.id = com.id_client
		WHERE com.etat = 'En attente'
        """)
        clients_data = cursor.fetchall()
        

        clients = [
            {
                "id": row[0],
                "nom": row[1],
                "telephone": row[2],
                "ville": row[3],
                "location": [row[4], row[5]],
                "poids": row[6],
                "commande_id" : row[7]
                
            }
            for row in clients_data
        ]

        # Récupérer les véhicules disponibles et leur capacité
        cursor.execute("SELECT id_vehicule, capacite FROM vehicules WHERE disponibilite = 1")
        vehicules_data = cursor.fetchall()

        vehicules = {row[0] - 1: {"capacite": row[1], "clients": []} for row in vehicules_data}

        # Vérifier le nombre de véhicules disponibles
        nombre_vehicules = len(vehicules)
        nombre_clients = len(clients)
        if nombre_vehicules > nombre_clients:
            nombre_vehicules = nombre_clients

        # Coordonnées des clients
        coords_villes = np.array([client["location"] for client in clients])

        # Clustering des clients en fonction du nombre de véhicules
        nombre_clusters = min(nombre_vehicules, nombre_clients)
        kmeans = KMeans(n_clusters=nombre_clusters, random_state=0)
        kmeans.fit(coords_villes)
        clusters = kmeans.predict(coords_villes)

        # Répartir les clients entre les véhicules
        vehicules_villes = {i: [] for i in range(nombre_clusters)}
        for client, cluster in zip(clients, clusters):
            vehicules_villes[cluster].append(client)

        # Calculer le poids total de chaque cluster
        clusters_weights = {
            cluster: sum(client["poids"] for client in clients_cluster)
            for cluster, clients_cluster in vehicules_villes.items()
        }

        # Trier les véhicules et les clusters
        sorted_vehicles, sorted_clusters = sort_vehicles_and_clusters(vehicules, clusters_weights)

        # Réassigner les clusters aux véhicules de manière optimisée
        cluster_vehicle_mapping = {}
        alerts = []  # Pour collecter toutes les alertes
        
        for cluster_id, total_weight in sorted_clusters.items():
            assigned = False
            for vehicle_id, vehicle in sorted_vehicles.items():
                if vehicle_id not in cluster_vehicle_mapping.values():
                    cluster_vehicle_mapping[cluster_id] = vehicle_id
                    if total_weight > vehicle["capacite"]:
                        alert_message = f"Tournée {cluster_id + 1} dépasse la capacité du véhicule {vehicle_id + 1}\n"
                        alert_message += f"Poids total: {total_weight}kg, Capacité du véhicule: {vehicle['capacite']}kg"
                        alerts.append(alert_message)
                    assigned = True
                    break

        # Afficher toutes les alertes dans une seule fenêtre
        if alerts:
            full_message = "Alertes de dépassement de capacité:\n\n" + "\n\n".join(alerts)
            show_alert(full_message)

        # Fonction d'optimisation du trajet TSP
        def calculate_distance(route, locations):
            return sum(
                euclidean(locations[route[i]], locations[route[i + 1]]) for i in range(len(route) - 1)
            )

        def swap_algorithm(route, i, k):
            return np.concatenate((route[:i], route[k:i-1:-1], route[k+1:]))

        def optimize_tsp(locations, vehicule_capacity, clients_in_route):
            n = len(locations)
            route = np.arange(n)
            route = np.append(route, route[0])  # Retour au point de départ
            best_distance = calculate_distance(route, locations)
            improved = True

            while improved:
                improved = False
                for i in range(1, n - 1):
                    for k in range(i + 1, n):
                        new_route = swap_algorithm(route, i, k)
                        new_distance = calculate_distance(new_route, locations)

                        if new_distance < best_distance:
                            route = new_route
                            best_distance = new_distance
                            improved = True
            return route, best_distance

        # Coordonnée de l'entrepôt (Sfax)
        # Coordonnée de l'entrepôt (Sfax)
        entrepot = [34.7407, 10.7605]

        # Initialisation de la carte
        carte_principale = folium.Map(location=entrepot, zoom_start=7)
        folium.Marker(entrepot, popup="Entrepôt (Sfax)", icon=folium.Icon(color='black')).add_to(carte_principale)

        # Vitesse moyenne estimée en km/h
        vitesse_moyenne = 50

        # Couleurs des clusters
        cluster_colors = ['blue', 'green', 'purple', 'orange', 'pink', 'yellow', 'brown', 'gray']

        for cluster_id, vehicle_id in cluster_vehicle_mapping.items():
            villes_cluster = vehicules_villes[cluster_id]
            cluster_locations = [entrepot] + [client["location"] for client in villes_cluster]
           
            route, distance = optimize_tsp(cluster_locations, vehicules[vehicle_id]["capacite"], villes_cluster)

            # Calcul du temps en heures
            temps = distance / vitesse_moyenne  

            # Vérification de la capacité
            total_poids = sum(client["poids"] for client in villes_cluster)
            color = cluster_colors[cluster_id] if total_poids <= vehicules[vehicle_id]["capacite"] else "red"

            # Tracer le trajet optimisé
            route_coords = [cluster_locations[i] for i in route]
            for i in range(1, len(route_coords)):
                folium.PolyLine(
                    locations=[route_coords[i-1], route_coords[i]],
                    color=color, weight=2.5, opacity=1
                ).add_to(carte_principale)

            # Ajouter des marqueurs pour chaque client
            for i, index in enumerate(route[1:-1]):
                client = villes_cluster[index - 1]
                popup_text = f"Client {i+1}: {client['nom']} ({client['ville']}) - Poids: {client['poids']}kg"
                if total_poids > vehicules[vehicle_id]["capacite"]:
                    popup_text += f"\n⚠️ Tournée dépasse la capacité du véhicule ({total_poids}kg > {vehicules[vehicle_id]['capacite']}kg)"
                folium.Marker(
                    client["location"],
                    popup=popup_text,
                    icon=folium.Icon(color=color, icon="info-sign")
                ).add_to(carte_principale)

        # Insérer les livraisons
        for cluster_id, vehicle_id in cluster_vehicle_mapping.items():
            cursor.execute("""
            INSERT INTO livraison (id_véhicule, etat, temps_moyen, distance)
            VALUES (%s, %s, %s, %s)
            """, (vehicle_id + 1, 'En cours',temps, distance))
            conn.commit()
            id_livraison = cursor.lastrowid

            # Mettre à jour les commandes du cluster avec l'ID de livraison
            for client in vehicules_villes[cluster_id]:
                cursor.execute("""
                UPDATE commande
                SET id_livraison = %s, etat = %s
                WHERE id = %s
                """, (id_livraison, 'En cours', client["commande_id"]))
            conn.commit()    

        # Sauvegarder la carte
        output_path = "carte_vehicule.html"
        carte_principale.save(output_path)

        cursor.close()
        conn.close()

        print("Carte générée:", output_path)

    except Exception as e:
        print(f"Erreur: {e}")

if __name__ == "__main__":
    execute_code()
