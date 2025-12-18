<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags" %>
<html>
<head>
    <title>Accueil</title>
</head>
<body>
    <h1>Bienvenue <sec:authentication property="principal.username"/> !</h1>

    <sec:authorize access="hasRole('ROLE_DIRECTION')">
        <p>Vous êtes membre de la direction et pouvez consulter les demandes de congé.</p>
    </sec:authorize>

    <sec:authorize access="hasRole('ROLE_USER')">
        <p>Vous avez accès aux fonctionnalités utilisateur.</p>
    </sec:authorize>

    <a href="<c:url value='/logout'/>">Déconnexion</a>
</body>
</html>
