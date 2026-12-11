
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Gestion de Stock</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #eef2f7;
            margin: 0;
        }

        header {
            background: #243b55;
            color: white;
            padding: 20px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        .container {
            padding: 30px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(2, 1fr);
            gap: 20px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 10px rgba(0,0,0,0.08);
        }

        .card h3 {
            color: #555;
        }

        .number {
            font-size: 30px;
            font-weight: bold;
            color: #243b55;
        }

        .logout {
            background: #e74c3c;
            color: white;
            padding: 10px 18px;
            text-decoration: none;
            border-radius: 6px;
        }
    </style>
</head>

<body>

    <header>
        <h2>Gestion de Stock</h2>

        <a class="logout"
           href="${pageContext.request.contextPath}/LogoutServlet">
            Déconnexion
        </a>
    </header>

    <div class="container">

        <h2>Tableau de Bord</h2>

        <p>
            Bienvenue,
            ${sessionScope.utilisateur.nom}
        </p>

        <div class="cards">

            <div class="card">
                <h3>Total Produits</h3>
                <p class="number">${totalProduits}</p>
            </div>

            <div class="card">
                <h3>Total Catégories</h3>
                <p class="number">${totalCategories}</p>
            </div>

            <div class="card">
                <h3>Stock Faible</h3>
                <p class="number">${stockFaible}</p>
            </div>

            <div class="card">
                <h3>Total Mouvements</h3>
                <p class="number">${totalMouvements}</p>
            </div>

        </div>

    </div>

</body>
</html>
