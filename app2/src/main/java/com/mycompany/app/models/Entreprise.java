package com.mycompany.app.models;

public class Entreprise {
	
 	private String nom;
 	private int id;
    private String localisation;
    private String numTelephone;
    private String email;

    public Entreprise(int id ,String nom, String localisation, String numTelephone, String email) {
        this.nom = nom;
        this.id=id;
        this.localisation = localisation;
        this.numTelephone = numTelephone;
        this.email = email;
    }
    
    
    
    public Entreprise(String nom, String localisation, String numTelephone, String email) {
        this.nom = nom;
        this.localisation = localisation;
        this.numTelephone = numTelephone;
        this.email = email;
    }
    
    
    
    
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getLocalisation() {
        return localisation;
    }

    public void setLocalisation(String localisation) {
        this.localisation = localisation;
    }

    public String getNumTelephone() {
        return numTelephone;
    }

    public void setNumTelephone(String numTelephone) {
        this.numTelephone = numTelephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    
    
    
    
    
}

