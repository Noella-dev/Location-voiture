<%@ page import="java.util.List" %>
<%@ page import="com.projet.app.model.Chauffeur" %>
<%@ page import="com.projet.app.model.VoitureTrajet" %>
<%@ page import="java.sql.Time" %>
<%@ page import="java.sql.Date" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Page ajout_voiture</title>
        <link href="${pageContext.request.contextPath}/bootstrap-5.0.2-dist/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <h1>Ajouter une voiture</h1>
        <form action="ajouterVoitureServlet" method="post">
            <label>Ville de départ :</label>
            <input type="text" name="villeDepart" required><br>

            <label>Ville d'arrivée :</label>
            <input type="text" name="villeArrivee" required><br>

            <label>Heure de départ (HH:mm) :</label>
            <input type="time" name="heureDepart" required><br>

            <label>Nombre de places :</label>
            <input type="number" name="nombrePlaces" required><br>

            <label>Modèle :</label>
            <input type="text" name="modele" required><br>

            <label>Date de départ (yyyy-MM-dd) :</label>
            <input type="date" name="dateDepart" required><br>
            
            <label>Prix :</label>
            <input type="number" name="prix" required><br>
            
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
      
            <input type="submit" name="action" value="Ajouter">
        </form>
    
        <%
            // Recuperation de la liste de personne : 
            List<VoitureTrajet> voitures = (List<VoitureTrajet>) request.getAttribute("voitures");
        %>
        
        <% 
            for(VoitureTrajet vt : voitures) 
            {
        %>
            <div class="card shadow d-inline-flex justify-content-between mb-1">
                <div class="card-body p-2 flex-fill">
                        <p>Nom : <%= vt.getModele() %></p>
                        <p>Prénom : <%= vt.getVilleDepart() %></p>
                        <p>Age : <%= vt.getVilleArrivee() %></p>
                        <p>Id : <%= vt.getHeureDepart() %></p>
                        <p>Nom : <%= vt.getNombrePlaces() %></p>
                        <p>Prénom : <%= vt.getDateDepart() %></p>
                        <p>Age : <%= vt.getPrix() %></p>
                </div>
               
            </div>
        <% 
            }
        %>  
            
    </body>
</html>
