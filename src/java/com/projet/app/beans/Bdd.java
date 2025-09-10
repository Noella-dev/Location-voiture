package com.projet.app.beans;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Bdd {

    public Connection getConnection() throws ClassNotFoundException, SQLException 
    {   
        String url = "jdbc:mysql://localhost:3306/projetjava"; 
        String utilisateur = "root"; 
        String motDePasse = ""; 
        Connection connexion = null; 
        
        try
        { 
            // Chargement du pilote 
            Class.forName("com.mysql.jdbc.Driver"); 
            
            // Ouverture d'une connexion
            connexion = DriverManager.getConnection(url, utilisateur, motDePasse);
            System.out.println("La connexion a la base de donnee a fonctionne"); 
        }
        catch(SQLException e)
        {
            System.err.println("Erreur de la connexion a la base de donnees : " + e.getMessage()); 
            throw e;
        }catch (ClassNotFoundException e){
            System.err.println("Erreur:Pilote JDBC non trouve.");
            throw e;
        }
        
        return connexion;
    }
}