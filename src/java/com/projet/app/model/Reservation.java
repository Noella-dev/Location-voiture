package com.projet.app.model;

import java.util.Date;

public class Reservation {
    private int id;
    private int idUtilisateur;
    private int idVoiture;
    private Date dateReservation;
    private String statut;

    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    public int getIdUtilisateur() {
        return idUtilisateur;
    }
    public void setIdUtilisateur(int idUtilisateur) { 
        this.idUtilisateur = idUtilisateur;
    }

    public int getIdVoiture() { 
        return idVoiture; 
    }
    public void setIdVoiture(int idVoiture) {
        this.idVoiture = idVoiture;
    }

    public Date getDateReservation() {
        return dateReservation; 
    }
    public void setDateReservation(Date dateReservation) {
        this.dateReservation = dateReservation;
    }

    public String getStatut() {
        return statut; 
    }
    public void setStatut(String statut) {
        this.statut = statut;
    }
}


