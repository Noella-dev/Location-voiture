package com.projet.app.servlet;

import com.projet.app.dao.VoitureTrajetDAO;
import com.projet.app.model.VoitureTrajet;
import java.io.IOException;
//import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ReservationServlet extends HttpServlet {
    private VoitureTrajetDAO voitureDAO = new VoitureTrajetDAO();

    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String villeDepart = request.getParameter("villeDepart");
            String villeArrivee = request.getParameter("villeArrivee");
            
            List<String> villesDepart = voitureDAO.getVillesDepart(); 
            List<String> villesArrivee = voitureDAO.getVillesArrivee();
            
            request.setAttribute("villesDepart", villesDepart);
            request.setAttribute("villesArrivee", villesArrivee);

            // Récupérer les voitures disponibles si les villes sont sélectionnées
            if (villesDepart != null && villesArrivee != null) {
                List<VoitureTrajet> voituresDisponibles = voitureDAO.getVoituresDisponibles(villeDepart, villeArrivee);
                request.setAttribute("voituresDisponibles", voituresDisponibles);
            }
 
            this.getServletContext().getRequestDispatcher("/WEB-INF/passager/reservation.jsp").forward(request, response);
        } catch (IOException | ServletException e) {
        }
    }
    
   
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            HttpSession session = request.getSession();

            int utilId = (int) session.getAttribute("utilId");
            String nomUtil = (String) session.getAttribute("nomUtil");
            int voitureId = Integer.parseInt(request.getParameter("voitureId"));
            String depart = request.getParameter("depart");
            String arrivee = request.getParameter("arrivee");
            
            voitureDAO.reserverVoiture(voitureId, utilId, nomUtil, depart, arrivee);

           this.getServletContext().getRequestDispatcher("/WEB-INF/passager/confirmation.jsp").forward(request, response);
        } catch (IOException | NumberFormatException | ServletException e) {}
    }
  
}



