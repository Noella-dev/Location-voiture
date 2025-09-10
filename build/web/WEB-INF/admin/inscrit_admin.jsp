<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Inscription Admin</title>
        <link rel="stylesheet" href="connecter.css">
        <link rel="stylesheet" href="${pageContext.request.contextPath}/node_modules/boxicons/css/boxicons.min.css">
        <link href="${pageContext.request.contextPath}/bootstrap-5.0.2-dist/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <form  action="inscription_admin" method="post">
          <section>
              <div class="imgBox">
                  <div class="tableau">
                      <div class="FormBox">
                          <h2>Inscription Admin</h2>
                          <div class="logo">
                              <img src="./sary/1739849915733.png" alt="" srcset="">
                          </div>
                          <div class="inputBox">
                              <input type="text" name="nomAdmin" required="required">
                              <span>Nom</span>
                              <i></i>
                          </div>
                          <div class="inputBox">
                              <input type="password" name="emailAdmin" required="required">
                              <span>Email</span>
                              <i></i>
                          </div>
                          <div class="inputBox">
                              <input type="password" name="mdpAdmin" required="required">
                              <span>Mot de passe</span>
                              <i></i>
                          </div>

                          <button type="submit" class="bouton"><i class="bx bx-log-in">Ajouter</i></button>

                      </div>
                  </div>
              </div>
          </section>

      </form>
    </body>
</html>
