<%@page import="com.projet.app.model.Chauffeur"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h1>Ajouter un chauffeur</h1>
        <form action="ajouterChauffeur" method="post">
            <label>Nom :</label>
            <input type="text" name="nomChf" required><br>

            <label>Telephone :</label>
            <input type="number" name="telChf" required><br>
            
            <input type="submit" value="Ajouter">
        </form>
       
    </body>
</html>
