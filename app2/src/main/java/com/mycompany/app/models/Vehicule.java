package com.mycompany.app.models;

public class Vehicule {
    private int idVehicule;
    private int capacite;
    private boolean disponibilite;
    private String matricule;

    // Constructeur avec trois paramètres
    public Vehicule( int capacite, boolean disponibilite, String matricule) {
        
        this.capacite = capacite;
        this.disponibilite = disponibilite;
        this.matricule = matricule;
    }
    
    public Vehicule( int idVehicule,int capacite, boolean disponibilite, String matricule) {
        
    	this.idVehicule=idVehicule;
        this.capacite = capacite;
        this.disponibilite = disponibilite;
        this.matricule = matricule;
    }

    // Getters et setters
    public String getMatricule() {
        return matricule;
    }

    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }
    public int getIdVehicule() {
        return idVehicule;
    }

    public void setIdVehicule(int idVehicule) {
        this.idVehicule = idVehicule;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public boolean isDisponibilite() {
        return disponibilite;
    }

    public void setDisponibilite(boolean disponibilite) {
        this.disponibilite = disponibilite;
    }
}