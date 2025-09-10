package com.projet.app.servlet;

import com.projet.app.beans.Bdd;
import com.projet.app.dao.AdminDAO;
import com.projet.app.model.Admin;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ConnexionAdminServlet extends HttpServlet {
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        this.getServletContext().getRequestDispatcher("/WEB-INF/admin/login.jsp").forward(request, response); 
    }

    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    String nom = request.getParameter("nomAdmin");
    String motDePasse = request.getParameter("mdpAdmin");
    Connection connection = null;    
    AdminDAO adminDAO = new AdminDAO();
    
    try{
        Bdd bdd = new Bdd();
        connection = bdd.getConnection();    
        
        Admin admin;
        admin = adminDAO.loginAdmin(nom, motDePasse, connection);
        if(admin != null){
            HttpSession session = request.getSession();
            session.setAttribute("admin",admin);
            this.getServletContext().getRequestDispatcher("/adminPage.jsp").forward(request, response); 
        }else{
            request.setAttribute("erreur", "Diso");
            this.getServletContext().getRequestDispatcher("/WEB-INF/admin/login.jsp").forward(request, response); 
        }
        }catch (ClassNotFoundException | SQLException e){
            request.setAttribute("erreur", "Incorrect e");
            this.getServletContext().getRequestDispatcher("/WEB-INF/admin/login.jsp").forward(request, response); 
        }finally{
            if(connection != null){
                try{
                    connection.close();
                }catch (SQLException e){
                }
            }
            
        }
   }
}
