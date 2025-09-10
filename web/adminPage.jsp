<%@page import="com.projet.app.model.Admin" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Page d'admin</title>
    </head>
    <body>
          <% Admin admin = (Admin) session.getAttribute("admin");  %>
            <% if (admin != null) {%>
                <h4><%=admin.getNomAdmin() %></h4>
            <% }else { %>   
                <h4>Vous n'etes pas connecte!</h4>
            <% } %>
        
        <h3>Bonjour!voici les fonctionnalites</h3>
        <a href="${pageContext.request.contextPath}/accederVoiture">Ajouter Voitures</a><br>
        <a href="${pageContext.request.contextPath}/accederChauffeur">Ajouter Chauffeur</a><br>
        <a href="${pageContext.request.contextPath}/validerReservation">Voir reservations</a>
    </body>
</html>
