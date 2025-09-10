package com.projet.app.model;

import java.sql.Time;
import java.sql.Date;

public class VoitureTrajet {
    private int idVoiture;
    private String villeDepart;
    private String villeArrivee;
    private Time heureDepartStr;
    private int nombrePlaces;
    private String modele;
    private Date dateDepartStr;
    private int prix;
    private int chauffeur;
   
    public int getIdVoiture(){
        return idVoiture;
    }
    public void setIdVoiture(int idVoiture){
        this.idVoiture = idVoiture;
    }
    public String getVilleDepart(){
        return villeDepart;
    }
    public void setVilleDepart(String villeDepart){
        this.villeDepart = villeDepart;
    }
    public String getVilleArrivee(){
        return villeArrivee;
    }
    public void setVilleArrivee(String villeArrivee){
        this.villeArrivee = villeArrivee;
    }
    public Time getHeureDepart(){
        return heureDepartStr;
    }
    public void setHeureDepart(Time heureDepartStr){
        this.heureDepartStr = heureDepartStr;
    }
    public int getNombrePlaces(){
        return nombrePlaces;
    }
    public void setNombrePlaces(int nombrePlaces){
        this.nombrePlaces = nombrePlaces;
    }
    public String getModele(){
        return modele;
    }
    public void setModele(String modele){
        this.modele = modele;
    }
    public Date getDateDepart(){
        return dateDepartStr;
    }
    public void setDateDepart(Date dateDepartStr){
        this.dateDepartStr = dateDepartStr;
    }
    public int getPrix(){
        return prix;
    }
    public void setPrix(int Prix){
        this.prix = Prix;
    }
    public int getChauffeur(){
        return chauffeur;
    }
    public void setChauffeur(int chauffeur){
        this.chauffeur = chauffeur;
    }
    
}
