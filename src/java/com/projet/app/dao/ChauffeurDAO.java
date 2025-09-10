package com.projet.app.dao;

import com.projet.app.beans.Bdd;
import com.projet.app.model.Chauffeur;
import java.sql.*;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ChauffeurDAO {
    public void insererChauffeur(Chauffeur chauffeur) throws SQLException, ClassNotFoundException{
       Bdd bdd = new Bdd();
       Connection connection = bdd.getConnection();
       String Insert_chf = "INSERT INTO chauffeurs(nom_chf, tel_chf) VALUES(?,?);";
       PreparedStatement preparedStatement = connection.prepareStatement(Insert_chf);
       preparedStatement.setString(1,chauffeur.getNomChf());
       preparedStatement.setInt(2,chauffeur.getTelChf());
       
       System.out.println(preparedStatement);
       preparedStatement.executeUpdate();
    } 
    
      public List<Chauffeur> getAllChauffeurs() throws SQLException, ClassNotFoundException
    {
        List<Chauffeur> chauffeurs = new ArrayList<>();
        Bdd bdd = new Bdd();
        Connection connection=  bdd.getConnection(); 
        
        if(connection == null) {
            System.out.println("La connexion a la base de donnee ne fonctionne pas"); 
        }
        else 
        {
            String sql_select = "SELECT id_chf, nom_chf, tel_chf FROM chauffeurs"; 
            Statement statement = connection.createStatement();
            ResultSet resultSet; 
            
            try {
                resultSet = statement.executeQuery(sql_select);
                
                while (resultSet.next()) {
                    Chauffeur chauffeur = new Chauffeur();
                    chauffeur.setIdChauffeur(resultSet.getInt("id_chf"));
                    chauffeur.setNomChf(resultSet.getString("nom_chf"));
                    chauffeur.setTelChf(resultSet.getInt("tel_chf"));
                    chauffeurs.add(chauffeur);
                }
                
            } catch (SQLException ex) {
                Logger.getLogger(VoitureTrajetDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
            
            
        }
         return chauffeurs; 
        
    }
    
    /* methode pour recuperer les chauffeurs disponibles*/
   public List<Chauffeur> getChauffeursDisponibles(Connection connection) throws SQLException {
    List<Chauffeur> chauffeurs = new ArrayList<>();
    String sql = "SELECT c.* FROM chauffeurs c WHERE c.id_chf NOT IN (SELECT DISTINCT v.id_chauffeur FROM voiture_trajet v)";
    PreparedStatement statement = null;
    ResultSet resultSet = null;
    System.out.println("Requete SQL:(ChauffeurDAO.java)  "+ sql);
    try {
        statement = connection.prepareStatement(sql);
        resultSet = statement.executeQuery();
        while (resultSet.next()) {
            Chauffeur chauffeur = new Chauffeur();
            chauffeur.setIdChauffeur(resultSet.getInt("id_chf"));
            chauffeur.setNomChf(resultSet.getString("nom_chf"));
            chauffeur.setTelChf(resultSet.getInt("tel_chf"));
            chauffeurs.add(chauffeur);
            
            System.out.println("Chauffeur recupere:(ChauffeurDAO.java)  "+ resultSet.getString("nom_chf"));
        }
    }finally {
           if (resultSet != null) {
               resultSet.close();
           }
           if (statement != null) {
               statement.close();
           }
    }
    return chauffeurs;
    }


}
