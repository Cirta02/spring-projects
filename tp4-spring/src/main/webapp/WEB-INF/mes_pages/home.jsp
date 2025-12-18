<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page isELIgnored="false" %>

<html>
<head>
    <title>Accueil</title>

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
            padding: 45px;
            width: 500px;
            border-radius: 25px;
            box-shadow: 0 12px 35px rgba(0,0,0,0.25);
            animation: fadeIn 0.7s ease-out;
            text-align: center;
        }

        h1 {
            font-size: 36px;
            margin-bottom: 15px;
            color: #d63384;
            text-shadow: 0 0 10px rgba(214,51,132,0.3);
        }

        p {
            font-size: 18px;
            margin-bottom: 30px;
            color: #111;
        }

        .button {
            display: inline-block;
            padding: 14px 28px;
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
    <h1>Bienvenue 🌸</h1>
    <p>Application de gestion des demandes de congés</p>

    <a href="listerDdc" class="button">Voir les demandes</a>
</div>

</body>
</html>
