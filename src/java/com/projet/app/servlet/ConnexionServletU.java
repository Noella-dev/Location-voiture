package com.projet.app.servlet;

import com.projet.app.beans.Bdd;
import com.projet.app.dao.UtilisateurDAO;
import com.projet.app.model.Utilisateur;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ConnexionServletU extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.getServletContext().getRequestDispatcher("/WEB-INF/passager/connecter.jsp").forward(request, response); 
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    String nom = request.getParameter("nom");
    String motDePasse = request.getParameter("motDePasse");
    Connection connection = null;    
    UtilisateurDAO utilisateurDAO = new UtilisateurDAO();
    
    try{
        Bdd bdd = new Bdd();
        connection = bdd.getConnection();    
        
        Utilisateur utilisateur;
        utilisateur = utilisateurDAO.verifierConnexion(nom, motDePasse, connection);
        if(utilisateur != null){
            HttpSession session = request.getSession();
            session.setAttribute("utilisateur",utilisateur);
            session.setAttribute("utilId",utilisateur.getIdUtilisateur());
            session.setAttribute("nomUtil",utilisateur.getNom());
            response.sendRedirect(request.getContextPath() + "/reservation");
        }else{
            request.setAttribute("erreur", "Diso");
            this.getServletContext().getRequestDispatcher("/WEB-INF/passager/connecter.jsp").forward(request, response); 
        }
        }catch (ClassNotFoundException | SQLException e){
            e.printStackTrace();
            request.setAttribute("erreur", "Incorrect e");
            this.getServletContext().getRequestDispatcher("/WEB-INF/passager/connecter.jsp").forward(request, response); 
        }finally{
            if(connection != null){
                try{
                    connection.close();
                }catch (SQLException e){
                    e.printStackTrace();
                }
            }
            
        }
   }
}
  