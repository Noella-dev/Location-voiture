package com.projet.app.model;

public class Chauffeur {
    private int id_chauffeur;
    private String nom_chf;
    private int tel_chf;
    
    public int getIdChauffeur(){
        return id_chauffeur;
    }
    public void setIdChauffeur(int id_chauffeur){
        this.id_chauffeur = id_chauffeur;
    }
    public String getNomChf(){
        return nom_chf;
    }
    public void setNomChf(String nom_chf){
        this.nom_chf = nom_chf;
    }
    public int getTelChf(){
        return tel_chf;
    }
    public void setTelChf(int tel_chf){
        this.tel_chf = tel_chf;
    }
}
