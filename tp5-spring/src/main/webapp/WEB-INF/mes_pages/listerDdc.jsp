<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Liste des demandes</title>
    <style>
        body { font-family: "Poppins", sans-serif; background: #f0f2f5; padding: 30px; }
        .container { max-width: 900px; margin: auto; background: #fff; padding: 30px; border-radius: 15px; box-shadow: 0 10px 20px rgba(0,0,0,0.1); }
        h1 { text-align: center; color: #2575fc; margin-bottom: 25px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }
        th { background: #2575fc; color: white; }
        tr:hover { background: #f1f1f1; }
        a { color: #2575fc; font-weight: bold; text-decoration: none; }
        a:hover { color: #6a11cb; }
        .button { display: inline-block; margin-top: 20px; padding: 10px 20px; background: #2575fc; color: #fff; border-radius: 25px; text-decoration: none; font-weight: bold; }
        .button:hover { background: #6a11cb; transform: scale(1.05); }
    </style>
</head>
<body>
<div class="container">
    <h1>Liste des demandes de congés</h1>
    <table>
        <tr>
            <th>Numéro</th>
            <th>Collaborateur</th>
            <th>Période</th>
            <th>Détail</th>
        </tr>
        <c:forEach var="d" items="${ddcs}">
            <tr>
                <td>${d.numero}</td>
                <td>${d.collaborateur.prenom} ${d.collaborateur.nom}</td>
                <td>${d.periode.dateDebut} (${d.periode.nbJours} jours)</td>
                <td><a href="detailDdc?ddcId=${d.numero}">Voir détail</a></td>
            </tr>
        </c:forEach>
    </table>
    <a href="home" class="button">Retour à l'accueil</a>
</div>
</body>
</html>
