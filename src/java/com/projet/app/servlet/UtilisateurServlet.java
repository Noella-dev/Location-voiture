//servlet pour l'inscription de l'utilisateur
package com.projet.app.servlet;

import com.projet.app.dao.UtilisateurDAO;
import com.projet.app.model.Utilisateur;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class UtilisateurServlet extends HttpServlet { 
    public  UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.getServletContext().getRequestDispatcher("/WEB-INF/passager/inscription.jsp").forward(request, response); 
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nom");
        String email = request.getParameter("mail");
        String adresse = request.getParameter("adresse");
        String tel = request.getParameter("tel");
        String mdp = request.getParameter("MotDePasse");
        
        Utilisateur utilisateur = new Utilisateur();
        
        utilisateur.setNom(nom);
        utilisateur.setEmail(email);
        utilisateur.setAdresse(adresse);
        utilisateur.setTel(tel);
        utilisateur.setMdp(mdp);
        try{
        utilisateurDAO.enregistrerUtilisateur(utilisateur);
        }catch(ClassNotFoundException e){
        } catch (SQLException ex) {
            Logger.getLogger(UtilisateurServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        this.getServletContext().getRequestDispatcher("/WEB-INF/passager/connecter.jsp").forward(request, response); 
    }

}

   


