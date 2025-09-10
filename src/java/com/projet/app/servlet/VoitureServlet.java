package com.projet.app.servlet;

import com.projet.app.dao.ChauffeurDAO;
import com.projet.app.beans.Bdd;
import com.projet.app.dao.VoitureTrajetDAO;
import com.projet.app.model.Chauffeur;
import com.projet.app.model.VoitureTrajet;
//import com.projet.app.model.Chauffeur;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
//import java.text.ParseException;
import java.util.List;
//import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class VoitureServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        VoitureTrajetDAO voitureTrajetDAO = new VoitureTrajetDAO();
        ChauffeurDAO chauffeurDAO = new ChauffeurDAO();
         Bdd bdd = new Bdd();
        Connection connection = null;
        try {
            connection = bdd.getConnection();
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(VoitureServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        List<Chauffeur> chauffeurss;
         List<VoitureTrajet> voitures;
                
        try {
            if (voitureTrajetDAO.trajetsExistants(connection)) { 
                    // Récupérer les chauffeurs disponibles en fonction des paramètres de trajet
                chauffeurss = chauffeurDAO.getChauffeursDisponibles(connection);
                System.out.println("Nombre de chauffeur : " + chauffeurss.size()); 
                request.setAttribute("chauffeurs", chauffeurss);
                   
            } else {
                chauffeurss = voitureTrajetDAO.getAllChauffeurs();
                request.setAttribute("chauffeurss", chauffeurss);
                
            }
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(VoitureServlet.class.getName()).log(Level.SEVERE, null, ex);
        } 
      
        try {
            voitures = voitureTrajetDAO.AfficherTout();
             request.setAttribute("voitures", voitures);
        } catch (SQLException ex) {
            Logger.getLogger(VoitureServlet.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(VoitureServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        
        String servletPath = request.getServletPath();
        switch (servletPath) {
            case "/accederVoiture" -> response.sendRedirect(request.getContextPath() + "/ajouterVoitureServlet");
            case "/accederChauffeur" -> this.getServletContext().getRequestDispatcher("/WEB-INF/admin/chauffeur.jsp").forward(request, response);
            case "/validerReservation" -> this.getServletContext().getRequestDispatcher("/WEB-INF/admin/validation.jsp").forward(request, response);
           
            default -> response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
       
