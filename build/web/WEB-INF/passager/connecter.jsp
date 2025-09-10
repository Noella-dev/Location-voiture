<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Connecter passager</title>
    </head>
    <body>
        <h1>Connexion utilisateur</h1>
        <% if (request.getAttribute("erreur") != null){ %>
        <p style="color: red;"><%= request.getAttribute("erreur") %></p>
        <% }%>
        <form action="connecter" method="post">
            <label for="nom">Nom</label><br>
            <input type="text" name="nom" id="nom" required="required"><br>
            <label for="mdp">Mot de passe</label><br>
            <input type="password" name="motDePasse" required="required"><br>
            <input type="submit" value="connecter">
        </form>
            
  
    </body>
</html>
