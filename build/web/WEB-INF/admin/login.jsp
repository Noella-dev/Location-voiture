<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Connecter Admin</title>
        <link href="${pageContext.request.contextPath}/bootstrap-5.0.2-dist/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
         <% if (request.getAttribute("erreur") != null){ %>
        <p style="color: red;"><%= request.getAttribute("erreur") %></p>
        <% }%>
         <section>
            <h1 id="titre">Connecter Admin</h1>
            <div class="container mt-5">
                <div class="row bordered-container">
                    <div class="col-md-4 image-container">
                        <img src="${pageContext.request.contextPath}/sary/1739848797948.jpg" alt="Image" class="img-fluid">
                    </div>
                    <div class="col-md-6">
                        <form  action="login_admin" method="post">
                            <div class="input-group mb-3">
                                <div class="input-group-prepend">
                                    <span class="input-group-text"><i class="fas fa-user"></i></span>
                                </div>
                                <input type="text" class="form-control" name="nomAdmin" placeholder="Nom :"  required="required">
                            </div>
                            <div class="input-group mb-3">
                                <div class="input-group-prepend">
                                    <span class="input-group-text"><i class="fas fa-pass"></i></span>
                                </div>
                                <input type="password" class="form-control" name="mdpAdmin" placeholder="Mot de passe"  required="required">
                            </div>
                            <button type="submit" class="bouton">Connecter</button>
                        </form>
                    </div>
                </div>
            </div>
        </section>

       
    </body>
</html>
