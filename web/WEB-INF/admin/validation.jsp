<%@page import="com.projet.app.model.Reservation"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
         <link href="${pageContext.request.contextPath}/bootstrap-5.0.2-dist/css/bootstrap.min.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <div class="container">
        <h1>Liste des Réservations</h1>
        <table class="table">
            <thead>
            <tr>
                <th>ID</th>
                <th>Utilisateur</th>
                <th>Voiture</th>
                <th>Date</th>
                <th>Statut</th>
                <th>Action</th>
            </tr>
            </thead>
            <tbody>
            <%
                List<Reservation> reservations = (List<Reservation>) request.getAttribute("reservations");
                if (reservations != null) {
                    for (Reservation reservation : reservations) {
            %>
            <tr>
                <td><%= reservation.getId() %></td>
                <td><%= reservation.getIdUtilisateur() %></td>
                <td><%= reservation.getIdVoiture() %></td>
                <td><%= reservation.getDateReservation() %></td>
                <td><%= reservation.getStatut() %></td>
                <td>
                    <% if ("en attente".equals(reservation.getStatut())) { %>
                        <form action="validerReservation" method="post">
                            <input type="hidden" name="idReservation" value="<%= reservation.getId() %>">
                            <button type="submit" class="btn btn-success">Valider</button>
                        </form>
                    <% } else { %>
                        Réservation validée
                    <% } %>
                </td>
            </tr>
            <%
                    }
                }
            %>
            </tbody>
        </table>
    </div>

    </body>
</html>
