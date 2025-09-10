package com.projet.app.model;

public class Utilisateur {
    private int idUtilisateur;
    private String nom;
    private String email;
    private String adresse;
    private String tel;
    private String mdp;
    
    public int getIdUtilisateur(){
        return idUtilisateur;
    }
    public void setIdUtilisateur(int idUtilisateur){
        this.idUtilisateur = idUtilisateur;
    }
    public String getNom(){
        return nom;
    }
    public void setNom(String nom){
        this.nom = nom;
    }
    public String getEmail(){
        return email;
    }
     public void setEmail(String email){
        this.email = email;
    }
    public String getAdresse(){
        return adresse;
    }
    public void setAdresse(String adresse){
        this.adresse = adresse;
    }
    public String getTel(){
        return tel;
    }
    public void setTel(String tel){
        this.tel = tel;
    }
    public String getMdp(){
        return mdp;
    }
     public void setMdp(String mdp){
        this.mdp = mdp;
    }

}
