<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Créer une demande de congés</title>
    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: "Poppins", sans-serif;
            background: linear-gradient(to right, #6a11cb, #2575fc);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .card {
            background: #fff;
            padding: 40px;
            width: 500px;
            border-radius: 20px;
            box-shadow: 0 10px 25px rgba(0,0,0,0.2);
            text-align: center;
        }

        h2 {
            margin-bottom: 20px;
            color: #333;
        }

        label {
            display: block;
            text-align: left;
            margin-top: 15px;
            font-weight: bold;
            color: #555;
        }

        input, select {
            width: 100%;
            padding: 10px 15px;
            margin-top: 5px;
            border-radius: 8px;
            border: 1px solid #ccc;
            font-size: 14px;
        }

        input[type="submit"] {
            background-color: #2575fc;
            color: white;
            border: none;
            margin-top: 20px;
            cursor: pointer;
            font-size: 16px;
            font-weight: bold;
            transition: 0.3s;
        }

        input[type="submit"]:hover {
            background-color: #6a11cb;
            transform: scale(1.05);
        }

        .success-message {
            background-color: #d4edda;
            color: #155724;
            padding: 12px;
            border-radius: 10px;
            margin-bottom: 15px;
            border: 1px solid #c3e6cb;
            font-weight: bold;
        }

        .back-link {
            display: inline-block;
            margin-top: 15px;
            text-decoration: none;
            color: #2575fc;
            font-weight: bold;
        }

        .back-link:hover {
            color: #6a11cb;
        }
    </style>
</head>
<body>

<div class="card">
    <h2>Créer une demande de congés</h2>

    <c:if test="${not empty successMessage}">
        <div class="success-message">${successMessage}</div>
    </c:if>

    <form:form modelAttribute="demandeConge" method="post">
        <label>Type de congé :</label>
        <form:select path="type" items="${typeDdc}" />

        <form:input type="hidden" path="numero" />

        <label>Date début :</label>
        <form:input path="periode.dateDebut" />

        <label>Nombre de jours :</label>
        <form:input path="periode.nbJours" />

        <label>Prénom :</label>
        <form:input path="collaborateur.prenom" />

        <label>Nom :</label>
        <form:input path="collaborateur.nom" />

        <input type="submit" value="Valider" />
    </form:form>

    <form:errors path="demandeConge.*" cssClass="error" />

    <a href="${pageContext.request.contextPath}/home" class="back-link">← Retour à l'accueil</a>
</div>

</body>
</html>
