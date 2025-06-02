package com.mycompany.app.models;



import java.time.LocalDate;



public class Commande {

    private int id;

    private int idClient;

    private String clientName; // Nom du client

    private int idEntreprise;

    private String entrepriseName; // Nom de l'entreprise

    private String produit;

    private double poids;

    private LocalDate dateLimite;

    private String etat;

    private boolean urgent;

private int id_livraison;

    // Constructeur avec tous les champs

    public Commande(int id, int idClient, String clientName, double poids, String etat, boolean urgent, int idEntreprise, String entrepriseName, String produit, LocalDate dateLimite) {

        this.id = id ;

        this.idClient = idClient;

        this.clientName = clientName;

        this.idEntreprise = idEntreprise;

        this.entrepriseName = entrepriseName;

        this.produit = produit;

        this.poids = poids;

        this.dateLimite = dateLimite;

        this.etat = etat;

        this.urgent = urgent;

    }

    

    public Commande(int idClient, int idEntreprise,String produit, double poids,LocalDate dateLimite, String etat, boolean urgent) {

				this.idClient = idClient;

		        this.idEntreprise = idEntreprise;

				this.produit = produit;

				this.poids = poids;

				this.dateLimite = dateLimite;

				this.etat = etat;

				this.urgent = urgent;

}

    public Commande(int idClient, int idEntreprise,String produit, double poids,LocalDate dateLimite, String etat, boolean urgent,int idliv) {

				this.idClient = idClient;

		        this.idEntreprise = idEntreprise;

				this.produit = produit;

				this.poids = poids;

				this.dateLimite = dateLimite;

				this.etat = etat;

				this.urgent = urgent;

				this.id_livraison=idliv;

}

    



	public int getId_livraison() {

		return id_livraison;

	}



	public void setId_livraison(int id_livraison) {

		this.id_livraison = id_livraison;

	}



	public Commande(int int1, int int2, String string, int int3, String string2, String string3, double double1,

			LocalDate localDate, String string4, boolean boolean1) {

		     this.id = int1;

	        this.idClient = int2;

	        this.clientName = string;

	        this.idEntreprise = int3;

	        this.entrepriseName = string2;

	        this.produit = string3;

	        this.poids = double1;

	        this.dateLimite = localDate;

	        this.etat = string4;

	        this.urgent = boolean1;

	

	}



	// Getters et Setters

    public int getId() {

        return id;

    }



    public void setId(int id) {

        this.id = id;

    }



    public int getIdClient() {

        return idClient;

    }



    public void setIdClient(int idClient) {

        this.idClient = idClient;

    }



    public String getClientName() {

        return clientName;

    }



    public void setClientName(String clientName) {

        this.clientName = clientName;

    }



    public int getIdEntreprise() {

        return idEntreprise;

    }



    public void setIdEntreprise(int idEntreprise) {

        this.idEntreprise = idEntreprise;

    }



    public String getEntrepriseName() {

        return entrepriseName;

    }



    public void setEntrepriseName(String entrepriseName) {

        this.entrepriseName = entrepriseName;

    }



    public String getProduit() {

        return produit;

    }



    public void setProduit(String produit) {

        this.produit = produit;

    }



    public double getPoids() {

        return poids;

    }



    public void setPoids(double poids) {

        this.poids = poids;

    }



    public LocalDate getDateLimite() {

        return dateLimite;

    }



    public void setDateLimite(LocalDate dateLimite) {

        this.dateLimite = dateLimite;

    }



    public String getEtat() {

        return etat;

    }



    public void setEtat(String etat) {

        this.etat = etat;

    }



    public boolean isUrgent() {

        return urgent;

    }



    public void setUrgent(boolean urgent) {

        this.urgent = urgent;

    }

}