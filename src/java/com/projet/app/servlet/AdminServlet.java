package com.projet.app.servlet;

import com.projet.app.dao.AdminDAO;
import com.projet.app.model.Admin;
import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class AdminServlet extends HttpServlet {
    public  AdminDAO adminDAO = new AdminDAO();
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.getServletContext().getRequestDispatcher("/WEB-INF/admin/inscrit_admin.jsp").forward(request, response); 
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String nom = request.getParameter("nomAdmin");
        String email = request.getParameter("emailAdmin");
        String mdp = request.getParameter("mdpAdmin");
        
        Admin admin = new Admin();
        
        admin.setNomAdmin(nom);
        admin.setEmailAdmin(email);
        admin.setMdpAdmin(mdp);
        try{
        adminDAO.insererAdmin(admin);
        }catch(ClassNotFoundException e){
        } catch (SQLException ex) {
            Logger.getLogger(UtilisateurServlet.class.getName()).log(Level.SEVERE, null, ex);
        }
        this.getServletContext().getRequestDispatcher("/WEB-INF/admin/login.jsp").forward(request, response); 
    }

}
