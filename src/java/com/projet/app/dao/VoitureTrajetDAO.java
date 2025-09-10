package com.projet.app.dao;

import com.projet.app.beans.Bdd;
import com.projet.app.model.Chauffeur;
import com.projet.app.model.VoitureTrajet;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class VoitureTrajetDAO {
    public static boolean trajetsExistants(Connection connection) throws SQLException {
        String sql = "SELECT COUNT(*) FROM voiture_trajet";
        PreparedStatement statement = null;
        ResultSet resultSet = null;
        int count = 0; 

        try {
            statement = connection.prepareStatement(sql);
            resultSet = statement.executeQuery();

            if (resultSet.next()) {
                count = resultSet.getInt(1);
                return count > 0;
            }
        } finally {
           if (resultSet != null) {
               resultSet.close();
           }
           if (statement != null) {
               statement.close();
           }
        }

        return false;
    }
    
    public void ajouterVoiture(Connection connection, VoitureTrajet voiture, int idChauffeur) throws SQLException {
     String sql = "INSERT INTO voiture_trajet (ville_depart, ville_arrivee, nombre_place, prix, modele, date_depart, heure_depart, id_chauffeur) VALUES(?, ?, ?, ?, ?, ?, ?, ?);";
       try (PreparedStatement statement = connection.prepareStatement(sql)) {
         statement.setString(1, voiture.getVilleDepart());
         statement.setString(2, voiture.getVilleArrivee());
         statement.setInt(3, voiture.getNombrePlaces());
         statement.setInt(4, voiture.getPrix());
         statement.setString(5, voiture.getModele());
         statement.setDate(6, voiture.getDateDepart());
         statement.setTime(7, voiture.getHeureDepart());
         statement.setInt(8, idChauffeur);
         
         System.out.println("VoitureTrajetDAO : prix : " + voiture.getPrix()); 
         System.out.println("Statement : " + statement);
         
         statement.executeUpdate();
         System.out.println("La voiture a été ajouté avec succès"); 

       }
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
                
                System.out.println("Nombre de chauffeurs obetenu (VoitureTrajetDAO.java) " + chauffeurs.size()); 
                
                
            } catch (SQLException ex) {
                Logger.getLogger(VoitureTrajetDAO.class.getName()).log(Level.SEVERE, null, ex);
            }
            
        }
         return chauffeurs; 
        
       }
    
    public List<String> getVillesArrivee() {
        List<String> villes = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            Bdd bdd = new Bdd();
            connection = bdd.getConnection();
            statement = connection.createStatement();
            
            String sql_select_arrivee = "SELECT DISTINCT ville_arrivee " + "FROM voiture_trajet";
            resultSet = statement.executeQuery(sql_select_arrivee);

            while (resultSet.next()) {
                villes.add(resultSet.getString("ville_arrivee"));
            }

             
        } catch (SQLException | ClassNotFoundException e) {
            System.out.println("Catch (VoitureTrajetDAO.java : " + e.getMessage());
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
            }
        }
        System.out.println("Ville arrivé (VoitureTrajetDAO.java) : " + villes.size());
        return villes;
    }
    
    public List<String> getVillesDepart() {
        List<String> villes = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            Bdd bdd = new Bdd();
            connection = bdd.getConnection();
            statement = connection.createStatement();
            String sql_select_depart = "SELECT DISTINCT ville_depart " + "FROM voiture_trajet";
            resultSet = statement.executeQuery(sql_select_depart);

            while (resultSet.next()) {
                villes.add(resultSet.getString("ville_depart")); 
            }

        } catch (SQLException | ClassNotFoundException e) {
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
            }
        }
        return villes;
    }
    
    public List<VoitureTrajet> getVoituresDisponibles(String villesDepart, String villesArrivee) {
        List<VoitureTrajet> voitures = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Bdd bdd = new Bdd();
            connection=  bdd.getConnection(); 
        
            String sql_select = "SELECT * FROM voiture_trajet WHERE ville_depart = ? AND ville_arrivee = ?";
            preparedStatement = connection.prepareStatement(sql_select);
            preparedStatement.setString(1, villesDepart);
            preparedStatement.setString(2, villesArrivee);

            resultSet = preparedStatement.executeQuery();
 
            while (resultSet.next()) {
                VoitureTrajet voiture = new VoitureTrajet();
                voiture.setIdVoiture(resultSet.getInt("id_voiture"));
                voiture.setModele(resultSet.getString("modele"));
                voiture.setPrix(resultSet.getInt("prix"));
                voiture.setHeureDepart(resultSet.getTime("heure_depart"));
                voiture.setDateDepart(resultSet.getDate("date_depart"));
                voiture.setVilleDepart(resultSet.getString("ville_depart"));
                voiture.setVilleArrivee(resultSet.getString("ville_arrivee"));
                voiture.setNombrePlaces(resultSet.getInt("nombre_place"));
                //voiture.setImmatriculation(resultSet.getString("immatriculation"));
                voiture.setChauffeur(resultSet.getInt("id_chauffeur"));
           
                voitures.add(voiture);
            }
           
        } catch (SQLException | ClassNotFoundException e) {
       } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
            }
        }

        return voitures;
    }

    public void reserverVoiture(int voitureId, int utilId, String nomUtil, String depart, String arrivee) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
            Bdd bdd = new Bdd();
            connection=  bdd.getConnection(); 
            
            //recuperer la date et l'heure de depart de la voiture
            String sql_select = "SELECT date_depart,heure_depart FROM voiture_trajet WHERE id_voiture = ?";
            preparedStatement = connection.prepareStatement(sql_select);
            preparedStatement.setInt(1, voitureId);
            resultSet = preparedStatement.executeQuery();
            
            if (resultSet.next()){
                Date dateDepart = resultSet.getDate("date_depart");
                Time heureDepart = resultSet.getTime("heure_depart");
                
                Timestamp timestampHeureDepart = new Timestamp(heureDepart.getTime());
                
                //inserer la reservation avec la date et heure de depart de la voiture;
                String sql_reserve = "INSERT INTO reservations (util_id, Nom_util, voiture_id, Depart, Arrivee, Date, Heure, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                preparedStatement = connection.prepareStatement(sql_reserve);
                preparedStatement.setInt(1, utilId);
                preparedStatement.setString(2, nomUtil);
                preparedStatement.setInt(3, voitureId);
                preparedStatement.setString(4, depart);
                preparedStatement.setString(5, arrivee);
                preparedStatement.setDate(6, new java.sql.Date(dateDepart.getTime())); 
                preparedStatement.setTimestamp(7, timestampHeureDepart);
                preparedStatement.setString(8, "en attente"); // Statut par défaut

                preparedStatement.executeUpdate();
            }
        } catch (SQLException | ClassNotFoundException e) {
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
            }
        }
    }

    public List<VoitureTrajet> AfficherTout() throws SQLException, ClassNotFoundException
    {
        Bdd bdd = new Bdd();
        Connection connection = null;
        connection=  bdd.getConnection(); 
            
        String sql = "SELECT * FROM voiture_trajet"; 
        List<VoitureTrajet> voiture = new ArrayList<VoitureTrajet>();
        Statement st = connection.createStatement(); 
        ResultSet rs = st.executeQuery(sql); 
        
        while(rs.next())
        {
            VoitureTrajet vt = new VoitureTrajet(); 
            vt.setIdVoiture(rs.getInt("id_voiture"));
            vt.setModele(rs.getString("modele"));
            vt.setVilleDepart(rs.getString("ville_depart"));
            vt.setVilleArrivee(rs.getString("ville_arrivee"));
            vt.setDateDepart(rs.getDate("date_depart"));
            vt.setHeureDepart(rs.getTime("heure_depart"));
            vt.setPrix(rs.getInt("prix"));
            vt.setNombrePlaces(rs.getInt("nombre_place"));
            vt.setChauffeur(rs.getInt("id_chauffeur"));
            voiture.add(vt);
        }
        
        return voiture; 
    }
    

}


