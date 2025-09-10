package com.projet.app.servlet;

import com.projet.app.dao.ChauffeurDAO;
import com.projet.app.dao.VoitureTrajetDAO;
import com.projet.app.model.Chauffeur;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AjouterChauffeurServlet extends HttpServlet {
    public  ChauffeurDAO chauffeurDAO = new ChauffeurDAO();
    public   VoitureTrajetDAO voitureTrajetDAO = new VoitureTrajetDAO();
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nomChf = request.getParameter("nomChf");
        int telChf = Integer.parseInt(request.getParameter("telChf"));
       
        Chauffeur chauffeur = new Chauffeur();
        
        chauffeur.setNomChf(nomChf);
        chauffeur.setTelChf(telChf);
        try{
        chauffeurDAO.insererChauffeur(chauffeur);
        }catch(ClassNotFoundException e){
        } catch (SQLException ex) {
            Logger.getLogger(UtilisateurServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        List<Chauffeur> chauffeurss;
        try {
            chauffeurss = chauffeurDAO.getAllChauffeurs();
            request.setAttribute("chauffeurss", chauffeurss);
        } catch (SQLException ex) {
            Logger.getLogger(AjouterChauffeurServlet.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(AjouterChauffeurServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        this.getServletContext().getRequestDispatcher("/WEB-INF/admin/listeChf.jsp").forward(request, response); 
      
    }

}