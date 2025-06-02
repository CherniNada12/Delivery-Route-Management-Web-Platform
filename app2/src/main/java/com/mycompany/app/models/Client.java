package com.mycompany.app.models;


public class Client {
    private int id;
    private String nom;
    private String telephone;
    private double x;
    private double y;

    private String ville; 

    public Client( String nom, String telephone , String ville, double x, double y) {
        this.nom = nom;
        this.telephone = telephone;
        this.x = x;
        this.y = y;
        this.ville = ville;
    }
public Client()
{}
    
    public Client(int id, String nom, String telephone , String ville, double x, double y) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
        this.x = x;
        this.y = y;
        this.ville = ville;
    }

    
    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }
        
  

    public Client(int id, String nom, String telephone,double x, double y) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
     
        this.x = x;
        this.y = y;
    }

    public Client(int id, String nom, String telephone, String ville, double[] coordinates) {
        this.id = id;
        this.nom = nom;
        this.telephone = telephone;
        this.ville = ville;
        this.x = coordinates[0];
        this.y = coordinates[1];
    }

    
    public Client(int int1, String nom, String tel, String v) {
		this.id=int1;
		this.nom=nom;
		this.telephone=tel;
		this.ville=v;
	}

	public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id=id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }



    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}