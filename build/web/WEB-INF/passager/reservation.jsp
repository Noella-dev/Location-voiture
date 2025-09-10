<%@page import="com.projet.app.model.VoitureTrajet"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@page import="com.projet.app.model.Utilisateur" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Page reservation</title>
    </head>
    <body>
          <% Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");  %>
            <% if (utilisateur != null) {%>
                <h1><%=utilisateur.getIdUtilisateur() %></h1>
                <h1>Bienvenu, <%=utilisateur.getNom() %></h1>
                <p>Telephone: <%= utilisateur.getTel() %></p>
            <% }else { %>   
                <h1>Vous n'etes pas connecte!</h1>
            <% } %>
        
        <h2>Faire une réservation</h2>
        <form action="reservation" method="get">
            <label>Ville de départ :</label><br>
            <select name="villeDepart">
                <%
                    List<String> villesDepart = (List<String>) request.getAttribute("villesDepart");
                    if (villesDepart != null && !villesDepart.isEmpty()) {
                        for (String ville : villesDepart) {
                %>
                    <option value="<%= ville %>"><%= ville %></option>
                <%
                        }
                    }
                %>
            </select><br>

            <label>Ville d'arrivée :</label><br>
            <select name="villeArrivee">
                <%
                    List<String> villesArrivee = (List<String>) request.getAttribute("villesArrivee");
                    if (villesArrivee != null && !villesArrivee.isEmpty()) {
                        for (String ville : villesArrivee) {
                %>
                    <option value="<%= ville %>"><%= ville %></option>
                <%
                        }
                    }
                %>
            </select><br>
            
            <input type="submit" value="Voir voitures disponibles">
            <!--<input type="submit" value="Réserver">-->
        </form>

        <%
            List<VoitureTrajet> voituresDisponibles = (List<VoitureTrajet>) request.getAttribute("voituresDisponibles");
            if (voituresDisponibles != null && !voituresDisponibles.isEmpty()) {
        %>
        <h2>Voitures disponibles</h2>
        <table>
            <thead>
                <tr>
                    <th>Modèle</th>
                    <th>Prix</th>
                    <th>Heure depart</th>
                    <th>Nombre place</th>
                    <th>Date de départ</th>
                    <th>Chauffeur</th>
                    <th>Action</th> 
                </tr>
            </thead>
            <tbody>
                <%
                    for (VoitureTrajet voiture : voituresDisponibles) {
                %>
                    <tr>
                        <td><%= voiture.getModele() %></td>
                        <td><%= voiture.getPrix() %></td>
                        <td><%= voiture.getHeureDepart() %></td>
                        <td><%= voiture.getNombrePlaces() %></td>
                        <td><%= voiture.getDateDepart() %></td>
                        <td><%= voiture.getChauffeur() %></td>                        
                        <td>
                            <form action="reservation" method="post">
                                <input type="hidden" name="utilId" value="<%= utilisateur.getIdUtilisateur() %>">
                                <input type="hidden" name="nomUtil" value="<%= utilisateur.getNom() %>">
                                <input type="hidden" name="voitureId" value="<%= voiture.getIdVoiture() %>">
                                <input type="hidden" name="depart" value="<%= voiture.getVilleDepart() %>">
                                <input type="hidden" name="arrivee" value="<%= voiture.getVilleArrivee() %>">
                                <input type="submit" value="Réserver">
                            </form>
                        </td>
                    </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    <%
        } else if (request.getParameter("villeDepart") != null && request.getParameter("villeArrivee") != null) {
    %>
        <p>Aucune voiture disponible pour ce trajet.</p>
    <%
        }
    %>

    </body>
</html>
