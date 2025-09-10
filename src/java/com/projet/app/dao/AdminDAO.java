package com.projet.app.dao;

import com.projet.app.beans.Bdd;
import com.projet.app.model.Admin;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {
     public void insererAdmin(Admin admin) throws SQLException, ClassNotFoundException{
       Bdd bdd = new Bdd();
       Connection connection = bdd.getConnection();
       String Insert_util = "INSERT INTO admin(nom_adm, email_adm, mdp_adm) VALUES(?,?,?);";
       int result = 0;
       PreparedStatement preparedStatement = connection.prepareStatement(Insert_util);
       preparedStatement.setString(1,admin.getNomAdmin());
       preparedStatement.setString(2,admin.getEmailAdmin());
       preparedStatement.setString(3,admin.getMdpAdmin());
       
       System.out.println(preparedStatement);
       result = preparedStatement.executeUpdate();

    } 
     
    public Admin loginAdmin(String nom, String motDePasse, Connection connection)  throws SQLException, ClassNotFoundException{
        String login = "SELECT * FROM admin WHERE nom_adm = ? AND mdp_adm = ?";
        PreparedStatement statement = null;
        ResultSet resultSet = null;
       
        try{
        statement = connection.prepareStatement(login);
        statement.setString(1,nom);
        statement.setString(2,motDePasse);
        resultSet = statement.executeQuery();
        
        if (resultSet.next()){
            Admin admin = new Admin();
            admin.setIdAdmin(resultSet.getInt("id_admin"));
            admin.setNomAdmin(resultSet.getString("nom_adm"));
            admin.setMdpAdmin(resultSet.getString("mdp_adm"));
            return admin;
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
