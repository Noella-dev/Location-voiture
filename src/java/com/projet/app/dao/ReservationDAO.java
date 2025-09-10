package com.projet.app.dao;

import com.projet.app.beans.Bdd;
import com.projet.app.model.Reservation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ReservationDAO {
    public List<Reservation> AfficherReservations() throws SQLException, ClassNotFoundException {
        List<Reservation> reservations = new ArrayList<>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;

        try {
             Bdd bdd = new Bdd();
             connection = bdd.getConnection();
             String sql = "SELECT * FROM reservations";
             preparedStatement = connection.prepareStatement(sql);
             resultSet = preparedStatement.executeQuery();
             
            while (resultSet.next()) {
                Reservation reservation = new Reservation();
                reservation.setId(resultSet.getInt("id_reserve"));
                reservation.setIdUtilisateur(resultSet.getInt("util_id"));
                reservation.setIdVoiture(resultSet.getInt("voiture_id"));
                reservation.setDateReservation(resultSet.getDate("Date"));
                reservation.setStatut(resultSet.getString("statut"));
                reservations.add(reservation);
            }
        }
        catch (SQLException | ClassNotFoundException e) {
       } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (preparedStatement != null) preparedStatement.close();
                if (connection != null) connection.close();
            } catch (SQLException e) {
            }
        }

        return reservations;
    }


    
    public void validerReservation(int idReservation) throws SQLException, ClassNotFoundException {
        Bdd bdd = new Bdd();
        Connection connection = bdd.getConnection();
        String sql_valide = "UPDATE reservations SET statut = 'confirmee' WHERE id_reserve = ?";
        System.out.println("idReservation " + idReservation);
        PreparedStatement preparedStatement = null;
         ResultSet resultSet = null;
        try {
            preparedStatement = connection.prepareStatement(sql_valide);
            preparedStatement.setInt(1, idReservation);
            System.out.println(preparedStatement);
            preparedStatement.executeUpdate();
            //resultSet = preparedStatement.executeUpdate();
            
        }
        catch (SQLException ex) {
            Logger.getLogger(VoitureTrajetDAO.class.getName()).log(Level.SEVERE, null, ex);
        }     
    }
}


