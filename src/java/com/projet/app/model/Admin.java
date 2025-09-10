package com.projet.app.model;

public class Admin {
    private int idAdmin;
    private String nom_admin;
    private String email_admin;
    private String mdp_admin;
    
    public int getIdAdmin(){
        return idAdmin;
    }
    public void setIdAdmin(int idAdmin){
        this.idAdmin = idAdmin;
    }
    public String getNomAdmin(){
        return nom_admin;
    }
    public void setNomAdmin(String nom_admin){
        this.nom_admin = nom_admin;
    }
    public String getEmailAdmin(){
        return email_admin;
    }
    public void setEmailAdmin(String email_admin){
        this.email_admin = email_admin;
    }
    public String getMdpAdmin(){
        return mdp_admin;
    }
    public void setMdpAdmin(String mdp_admin){
        this.mdp_admin = mdp_admin;
    }
}
