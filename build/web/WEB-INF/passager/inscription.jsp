<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Inscription Page</title>
    </head>
    <body>
        <form action="inscription" method="post">
            <label for="nom">Nom</label>
            <input type="text" name="nom" required="required"><br>
            <label for="email">Email</label>
            <input type="text" name="mail" required="required"><br>
            <label for="adresse">Adresse</label>
            <input type="text" name="adresse" required="required"><br>
            <label for="telephone">Telephone</label>
            <input type="number" name="tel" required="required"><br>
            <label for="mdp">Mot de passe</label>
            <input type="password" name="MotDePasse" required="required"><br>
            <input type="submit" value="s'inscrire">                            
        </form>
    </body>
</html>
