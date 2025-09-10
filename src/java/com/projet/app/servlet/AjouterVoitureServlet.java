package com.projet.app.servlet;

import com.projet.app.beans.Bdd;
import com.projet.app.dao.ChauffeurDAO;
import com.projet.app.dao.VoitureTrajetDAO;
import com.projet.app.model.Chauffeur;
import com.projet.app.model.VoitureTrajet;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.List;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AjouterVoitureServlet extends HttpServlet {
    public  ChauffeurDAO chauffeurDAO = new ChauffeurDAO();
    public   VoitureTrajetDAO voitureTrajetDAO = new VoitureTrajetDAO();
   @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            try {
                Bdd bdd = new Bdd();
                Connection connection = bdd.getConnection();
                
                List<Chauffeur> chauffeurss;
                List<VoitureTrajet> voitures;
               voitures = voitureTrajetDAO.AfficherTout();
             

                // Vérifier s'il existe des trajets dans la table voiture_trajet
                if (voitureTrajetDAO.trajetsExistants(connection)) { 
                    // Récupérer les chauffeurs disponibles en fonction des paramètres de trajet
                    chauffeurss = chauffeurDAO.getChauffeursDisponibles(connection);
                    
                     request.setAttribute("chauffeurss", chauffeurss);
                
                    System.out.println("Nombre de chauffeur (AjouterVoitureServlet.java)  " + chauffeurss.size());
                    System.out.println(chauffeurss);
                } else {
                    chauffeurss = voitureTrajetDAO.getAllChauffeurs();
                    request.setAttribute("chauffeurss", chauffeurss);
                
                    System.out.println("Nombre de chauffeur (AjouterVoitureServlet.java)  " + chauffeurss.size());
                    System.out.println(chauffeurss);
            
                }
                
                
                request.setAttribute("voitures", voitures);
                request.setAttribute("chauffeurs", chauffeurss);
                
              
               
            } catch (SQLException | ClassNotFoundException e) {
                     
            }
            this.getServletContext().getRequestDispatcher("/WEB-INF/admin/voitures.jsp").forward(request, response);

    }
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       String action = request.getParameter("action");

        if ("Ajouter".equals(action)) {
            try {
                Bdd bdd = new Bdd();
                Connection connection;
                connection = bdd.getConnection();
                
                String villeDepart = request.getParameter("villeDepart");
                String villeArrivee = request.getParameter("villeArrivee");
                String heureDepartStr = request.getParameter("heureDepart");
                int nombrePlaces = Integer.parseInt(request.getParameter("nombrePlaces"));
                String modele = request.getParameter("modele");
                String dateDepartStr = request.getParameter("dateDepart");
                int prix =  Integer.parseInt(request.getParameter("prix"));
                int idChauffeur = Integer.parseInt(request.getParameter("chauffeur"));
                
                
                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm");
                SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
                Time heureDepart = new Time(timeFormat.parse(heureDepartStr).getTime());
                Date dateDepart = new Date(dateFormat.parse(dateDepartStr).getTime());

                VoitureTrajet voiture = new VoitureTrajet();
                voiture.setVilleDepart(villeDepart);
                voiture.setVilleArrivee(villeArrivee);
                voiture.setHeureDepart(heureDepart);
                voiture.setNombrePlaces(nombrePlaces);
                voiture.setModele(modele);
                voiture.setDateDepart(dateDepart);
                voiture.setPrix(prix);
                voiture.setChauffeur(idChauffeur);

                System.out.println("AjouterVoitureServlet : voiture.prix = " + voiture.getPrix());
                List<Chauffeur> chauffeurss = voitureTrajetDAO.getAllChauffeurs();
                request.setAttribute("chauffeurss", chauffeurss);

                voitureTrajetDAO.ajouterVoiture(connection, voiture, idChauffeur);
                response.sendRedirect(request.getContextPath() + "/ajouterVoitureServlet");
               
            } 
            catch (SQLException | ClassNotFoundException | ParseException e) {
                System.out.println("On arrive dans catch"); 
            }
        }
    }
}

