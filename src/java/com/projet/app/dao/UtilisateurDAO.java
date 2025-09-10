package com.projet.app.dao;

import com.projet.app.beans.Bdd;
import com.projet.app.model.Utilisateur;
import java.sql.*;
import java.sql.Connection;

public class UtilisateurDAO {
    public void enregistrerUtilisateur(Utilisateur utilisateur) throws SQLException, ClassNotFoundException{
       Bdd bdd = new Bdd();
       Connection connection = bdd.getConnection();
       String Insert_util = "INSERT INTO utilisateurs(nom, email, adresse, tel, mdp_p) VALUES(?,?,?,?,?);";
       int result = 0;
       PreparedStatement preparedStatement = connection.prepareStatement(Insert_util);
       preparedStatement.setString(1,utilisateur.getNom());
       preparedStatement.setString(2,utilisateur.getEmail());
       preparedStatement.setString(3,utilisateur.getAdresse());
       preparedStatement.setString(4,utilisateur.getTel());
       preparedStatement.setString(5,utilisateur.getMdp());
       
       System.out.println(preparedStatement);
       result = preparedStatement.executeUpdate();

    }  
    public Utilisateur verifierConnexion(String nom, String motDePasse, Connection connection)  throws SQLException, ClassNotFoundException{
        String verifier_util = "SELECT * FROM utilisateurs WHERE nom = ? AND mdp_p = ?";
        PreparedStatement statement = null;
        ResultSet resultSet = null;
       
        try{
        statement = connection.prepareStatement(verifier_util);
        statement.setString(1,nom);
        statement.setString(2,motDePasse);
        resultSet = statement.executeQuery();
        
        if (resultSet.next()){
            Utilisateur utilisateur = new Utilisateur();
            utilisateur.setIdUtilisateur(resultSet.getInt("id"));
            utilisateur.setNom(resultSet.getString("nom"));
            utilisateur.setMdp(resultSet.getString("mdp_p"));
            utilisateur.setTel(resultSet.getString("tel"));
            return utilisateur;
        }
        }finally{
            if(resultSet != null){
                resultSet.close();
            }
            if(statement != null){
                statement.close();
            }
        }
      return null;
    }
}
