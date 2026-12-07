# Delivery Route Management Web Platform

**ENET'Com · Développement & Algorithmique · Mini-projet**

## Présentation du projet

Ce projet consiste à concevoir et développer une application de gestion et d'optimisation des itinéraires de livraison.

L'application vise à aider les livreurs à organiser leurs destinations et à optimiser leurs tournées grâce à des algorithmes de clustering et d'optimisation combinatoire. L'objectif est de réduire les distances parcourues, d'améliorer l'organisation des livraisons et de contribuer à la maîtrise des coûts logistiques.

## Objectifs du projet

- Organiser et gérer les destinations des livraisons.
- Regrouper les destinations à l'aide d'algorithmes de clustering.
- Optimiser les itinéraires en s'appuyant sur le problème du voyageur de commerce (*Travelling Salesman Problem – TSP*).
- Déterminer des parcours optimisés pour améliorer l'efficacité des tournées.
- Réduire les distances parcourues et les coûts liés aux déplacements.

## Fonctionnalités principales

### 1. Gestion des destinations

- Organisation des destinations à desservir.
- Structuration des informations nécessaires à la planification des livraisons.

### 2. Clustering des destinations

- Regroupement des destinations selon leur proximité.
- Organisation des points de livraison en groupes afin de faciliter la planification des tournées.

### 3. Optimisation des itinéraires

- Exploitation du problème du voyageur de commerce (TSP).
- Recherche de parcours permettant de limiter les distances parcourues.
- Optimisation de l'ordre de visite des destinations.

## Approche algorithmique

Le projet repose sur deux approches complémentaires :

- **Clustering** : regrouper les destinations pour organiser les tournées de livraison.
- **Travelling Salesman Problem (TSP)** : déterminer un ordre de visite optimisé des destinations d'une tournée.

La combinaison de ces approches permet d'aborder le problème de planification des itinéraires à différentes échelles : regroupement des destinations et optimisation des parcours.

## Technologies utilisées

| Domaine | Technologies |
|---|---|
| Langage de programmation | Java |
| Interface graphique | JavaFX |
| Développement Web | HTML, CSS, Bootstrap |
| Optimisation algorithmique | Travelling Salesman Problem (TSP) |
| Analyse et regroupement | Clustering |
| Gestion du projet | Maven |

## Structure du dépôt

Le dépôt contient le projet Java dans le dossier `app2`, avec ses sources, ses fichiers de configuration et les ressources associées.

```text
Delivery-Route-Management-Web-Platform/
│
└── app2/
    ├── .settings/
    ├── bin/
    ├── src/
    ├── target/
    ├── .classpath
    ├── .project
    ├── carte_vehicule.html
    ├── pom.xml
    └── script.py
```

## Environnement de développement

- Java
- JavaFX
- Maven
- HTML / CSS / Bootstrap
- Eclipse IDE
- Git & GitHub

## Accès au projet

Le code source est disponible sur GitHub :

[Delivery Route Management Web Platform](https://github.com/CherniNada12/Delivery-Route-Management-Web-Platform)

Pour consulter le projet, accéder au dépôt puis ouvrir le dossier `app2` et explorer le répertoire `src`.

## Auteur

**Nada Cherni**  
Ingénieure en Ingénierie des Données et des Systèmes Décisionnels — ENET'Com

- GitHub : [CherniNada12](https://github.com/CherniNada12)
- LinkedIn : [Nada Cherni](https://linkedin.com/in/cherni-nada-281820213/)
