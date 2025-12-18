<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Liste des demandes</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: "Poppins", sans-serif;
            background: #EEAECA;
            background: radial-gradient(circle, rgba(238,174,202,1) 0%, rgba(148,187,233,1) 100%);
            min-height: 100vh;
            padding-top: 40px;
            color: #111;
        }

        .container {
            width: 85%;
            margin: auto;
            background: rgba(255, 255, 255, 0.7);
            backdrop-filter: blur(10px);
            padding: 35px;
            border-radius: 20px;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
            animation: fadeIn 0.6s ease-out;
        }

        h1 {
            text-align: center;
            color: #d63384;
            margin-bottom: 25px;
            font-size: 32px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 15px;
            font-size: 17px;
        }

        th {
            background: #d63384;
            color: white;
            padding: 12px;
            border-radius: 5px;
        }

        td {
            padding: 12px;
            border-bottom: 1px solid rgba(0,0,0,0.2);
            color: #111;
        }

        tr:hover {
            background: rgba(214, 51, 132, 0.1);
        }

        .button {
            display: inline-block;
            margin-top: 25px;
            padding: 12px 25px;
            background: #d63384;
            color: white;
            text-decoration: none;
            border-radius: 30px;
            font-weight: bold;
            transition: 0.3s;
        }

        .button:hover {
            background: #b0256a;
            transform: scale(1.05);
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to   { opacity: 1; transform: translateY(0); }
        }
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
                <td>
                    <a href="detailDdc?ddcId=${d.numero}" style="color:#d63384; font-weight:bold;">
                        Voir détail
                    </a>
                </td>
            </tr>
        </c:forEach>

    </table>

    <a href="home" class="button">Retour à l'accueil</a>

</div>

</body>
</html>
