package com.projet.app.servlet;

import com.projet.app.dao.ReservationDAO;
import com.projet.app.model.Reservation;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ValiderReserve extends HttpServlet {
     public ReservationDAO reservationDao = new ReservationDAO();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            List<Reservation> reservations = reservationDao.AfficherReservations();
            request.setAttribute("reservations", reservations);
            request.getRequestDispatcher("/WEB-INF/admin/validation.jsp").forward(request, response);
        } catch (SQLException | ClassNotFoundException e) {
        }
    }

    
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        int idReservation = Integer.parseInt(request.getParameter("idReservation"));
        
        System.out.println("idReservation(Servelt) " + idReservation);

        try {
            reservationDao.validerReservation(idReservation);
            
            request.setAttribute("message", "Réservation validée avec succès !");
            response.sendRedirect(request.getContextPath() + "/validerReservation");
        } catch (SQLException e) {
            request.setAttribute("erreur", "Erreur lors de la validation de la réservation.");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ValiderReserve.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}

