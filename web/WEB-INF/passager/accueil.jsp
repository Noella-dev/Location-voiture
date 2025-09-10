<%@page import="com.projet.app.model.Utilisateur" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Accueil Page</title>
    </head>
    <body>
            <% Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");  %>
            <% if (utilisateur != null) {%>
                <h1>Bienvenu, <%=utilisateur.getNom() %></h1>
                <p>Telephone: <%= utilisateur.getTel() %></p>
            <% }else { %>   
                <h1>Vous n'etes pas connecte!</h1>
            <% } %>
        
        <h1>Bienvenu!veuillez faire votre reservation</h1>
        <form action="" method="post">
            <label for="villeDepart">Ville depart</label><br>
            <input type="text" name="nom" id="nom" required="required"><br>
            <label for="mdp">Mot de passe</label><br>
            <input type="password" name="motDePasse" required="required"><br>
            <input type="submit" value="connecter">
        </form>
    </body>
</html>
