package com.mycompany.app.models;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;

public class Livraison {
    private int id;
    private int id_véhicule;
    private String etat;
    private BooleanProperty check;
    private DoubleProperty temps_moyen;  // Temps moyen de livraison
    private DoubleProperty distance;  //

    public Livraison(int id, int id_véhicule, String etat, boolean check) {
        this.id = id;
        this.id_véhicule = id_véhicule;
        this.etat = etat;
        this.check = new SimpleBooleanProperty(check);
        
    }
    public Livraison(int id, int id_vehicule, String etat, boolean check_box, double temps_moyen, double distance) {
        this.id = id;
        this.id_véhicule = id_vehicule;
        this.etat = etat;
        this.check = new SimpleBooleanProperty(check_box);
        this.temps_moyen = new SimpleDoubleProperty(temps_moyen);
        this.distance = new SimpleDoubleProperty(distance);
    }
    public Livraison(int id, String etat, boolean check_box, double temps_moyen, double distance) {
        this.id = id;
        this.etat = etat;
        this.check = new SimpleBooleanProperty(check_box);
        this.temps_moyen = new SimpleDoubleProperty(temps_moyen);
        this.distance = new SimpleDoubleProperty(distance);
    }

    
    
    public Livraison(int id,boolean check) {
        this.id = id;
        this.check = new SimpleBooleanProperty(check);
    }
    
    
    
    
    
    public int getId() {
        return id;
    }
       
    public int setId(int id) {
        return this.id=id;
    }
    
    public int getId_véhicule() {
        return id_véhicule;
    }

    public String getEtat() {
        return etat;
    }

    public boolean isCheck() {
        return check.get();
    }

    public void setCheck(boolean check) {
        this.check.set(check);
    }

    public BooleanProperty checkProperty() {
        return check;
    }
    public double getTemps_moyen() {
        return temps_moyen.get();
    }

    public void setTemps_moyen(double temps_moyen) {
        this.temps_moyen.set(temps_moyen);
    }

    public DoubleProperty temps_moyenProperty() {
        return temps_moyen;
    }

    public double getDistance() {
        return distance.get();
    }

    public void setDistance(double distance) {
        this.distance.set(distance);
    }

    public DoubleProperty distanceProperty() {
        return distance;
    }
}
