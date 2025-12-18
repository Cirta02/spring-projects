<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Détail de la demande</title>

    <style>
        body {
            margin: 0;
            padding: 0;
            font-family: "Poppins", sans-serif;
            background: #EEAECA;
            background: radial-gradient(circle, rgba(238,174,202,1) 0%, rgba(148,187,233,1) 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            color: #111;
        }

        .card {
            background: rgba(255, 255, 255, 0.75);
            backdrop-filter: blur(12px);
            padding: 40px;
            width: 520px;
            border-radius: 25px;
            box-shadow: 0 12px 35px rgba(0,0,0,0.25);
            animation: fadeIn 0.7s ease-out;
        }

        h1 {
            text-align: center;
            color: #d63384;
            margin-bottom: 25px;
            font-size: 32px;
            text-shadow: 0 0 10px rgba(214,51,132,0.3);
        }

        .info {
            margin-bottom: 18px;
            font-size: 18px;
        }

        .label {
            font-weight: bold;
            color: #d63384;
        }

        .button {
            display: block;
            margin-top: 30px;
            text-align: center;
            padding: 14px 25px;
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
            from { opacity: 0; transform: translateY(25px); }
            to   { opacity: 1; transform: translateY(0); }
        }
    </style>

</head>
<body>

<div class="card">

    <h1>Détail de la demande 🌸</h1>

    <div class="info">
        <span class="label">Numéro :</span>
        ${ddc.numero}
    </div>

    <div class="info">
        <span class="label">Collaborateur :</span>
        ${ddc.collaborateur.prenom} ${ddc.collaborateur.nom}
    </div>

    <div class="info">
        <span class="label">Date de début :</span>
        ${ddc.periode.dateDebut}
    </div>

    <div class="info">
        <span class="label">Nombre de jours :</span>
        ${ddc.periode.nbJours} jours
    </div>

    <a href="listerDdc" class="button">Retour à la liste</a>

</div>

</body>
</html>
