<%@ page import="java.util.List" %>
<%@ page import="com.projet.app.model.Chauffeur" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Page liste</title>
    </head>
    <body>
        
         <label for="chauffeur">Chauffeur :</label>
            <select name="chauffeur" id="chauffeur">
                <% List<Chauffeur> chauffeurss = (List<Chauffeur>) request.getAttribute("chauffeurss"); 
                if (chauffeurss != null && !chauffeurss.isEmpty()){
                    for (Chauffeur chauffeur : chauffeurss) { %>

                    <option value="<%= chauffeur.getIdChauffeur() %>"><%= chauffeur.getNomChf() %></option>

                    <% }
                        }else {
                        %>
                        <option value="">Aucun chauffeur disponible</option>
                        <%
                    }
                    %>
            </select><br>
        <h1>les listes des chauffeurs!</h1>
    </body>
</html>
