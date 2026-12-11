
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.est.gestionstock.model.Mouvement" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.est.gestionstock.model.Produit" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Gestion des mouvements</title>

<style>
* {
    box-sizing: border-box;
}

body {
    margin: 0;
    padding: 30px;
    font-family: Arial, sans-serif;
    background: #f4f6f9;
    color: #263445;
}

.container {
    max-width: 1200px;
    margin: auto;
}

.header {
    background: #243b55;
    color: white;
    padding: 25px;
    border-radius: 12px;
    margin-bottom: 25px;
}

.header h1 {
    margin: 0 0 8px;
}

.header p {
    margin: 0;
    color: #dce6f1;
}

.card {
    background: white;
    padding: 22px;
    border-radius: 12px;
    box-shadow: 0 3px 12px rgba(0,0,0,0.06);
}

table {
    width: 100%;
    border-collapse: collapse;
    margin-top: 15px;
}

th {
    background: #edf1f5;
    color: #34495e;
    padding: 14px 10px;
    text-align: left;
}

td {
    padding: 13px 10px;
    border-bottom: 1px solid #eee;
}

tr:hover {
    background: #f8fafc;
}

.entree {
    color: #16834a;
    background: #e4f6ec;
    padding: 6px 12px;
    border-radius: 20px;
    font-weight: bold;
}

.sortie {
    color: #c0392b;
    background: #fde9e7;
    padding: 6px 12px;
    border-radius: 20px;
    font-weight: bold;
}

.empty {
    text-align: center;
    padding: 25px;
    color: #777;
}

@media(max-width: 800px) {
    body {
        padding: 12px;
    }

    .card {
        overflow-x: auto;
    }

    table {
        min-width: 750px;
    }
}
</style>
</head>

<body>

<%
    String success = (String) session.getAttribute("success");
    String erreur = (String) session.getAttribute("erreur");

    if (success != null) {
%>
    <p style="color: green; font-weight: bold;">
        <%= success %>
    </p>
<%
        session.removeAttribute("success");
    }

    if (erreur != null) {
%>
    <p style="color: red; font-weight: bold;">
        <%= erreur %>
    </p>
<%
        session.removeAttribute("erreur");
    }
%>


<div class="container">

    <div class="header">
        <h1>Historique des mouvements</h1>
        <form action="mouvements" method="get">

    <label>Rechercher par produit :</label>

    <input type="text"
           name="nomProduit"
           placeholder="Ex: Ordinateur HP"
           value="<%= request.getParameter("nomProduit") != null
               ? request.getParameter("nomProduit") : "" %>">

    <label>Filtrer par type :</label>

    <select name="type">
        <option value="">Tous les mouvements</option>

        <option value="ENTREE"
            <%= "ENTREE".equals(request.getParameter("type")) ? "selected" : "" %>>
            ENTREE
        </option>

        <option value="SORTIE"
            <%= "SORTIE".equals(request.getParameter("type")) ? "selected" : "" %>>
            SORTIE
        </option>
    </select>

    <button type="submit">Rechercher</button>
    <a href="mouvements">Réinitialiser</a>

</form>

<h2>Ajouter un mouvement</h2>

<form action="mouvements" method="post">

    <label>Produit :</label>
    <select name="idProduit" required>
        <option value="">-- Choisir un produit --</option>

        <% 
            List<Produit> produits =
                (List<Produit>) request.getAttribute("produits");

            if (produits != null) {
                for (Produit p : produits) {
        %>

            <option value="<%= p.getId_produit() %>">
                <%= p.getNom_produit() %>
                (Stock : <%= p.getStock_actuel() %>)
            </option>

        <%
                }
            }
        %>
    </select>

    <label>Type de mouvement :</label>
    <select name="typeMouvement" required>
        <option value="ENTREE">ENTREE</option>
        <option value="SORTIE">SORTIE</option>
    </select>

    <label>Quantité :</label>
    <input type="number" name="quantite" min="1" required>

    <label>Motif :</label>
    <input type="text" name="motif" required>

    <button type="submit">Enregistrer</button>

</form>

        <p>Suivi des entrées et sorties du stock</p>
    </div>

    <div class="card">

        <h2>Liste des mouvements</h2>

        <%
            List<Mouvement> mouvements =
                (List<Mouvement>) request.getAttribute("mouvements");
        %>

        <table>
            <tr>
                <th>ID</th>
<th>Nom du produit</th>
<th>ID Utilisateur</th>
<th>Type</th>
<th>Quantité</th>
<th>Date</th>
<th>Motif</th>
            </tr>

            <%
                if (mouvements != null && !mouvements.isEmpty()) {
                    for (Mouvement m : mouvements) {
            %>

            <tr>
                <td><%= m.getIdMouvement() %></td>
                <td><%= m.getNomProduit() %></td>
                <td><%= m.getIdUtilisateur() %></td>

                <td>
                    <% if ("ENTREE".equals(m.getTypeMouvement())) { %>
                        <span class="entree">ENTREE</span>
                    <% } else { %>
                        <span class="sortie">SORTIE</span>
                    <% } %>
                </td>

                <td><%= m.getQuantite() %></td>
                <td><%= m.getDateMouvement() %></td>
                <td><%= m.getMotif() %></td>
            </tr>

            <%
                    }
                } else {
            %>

            <tr>
                <td colspan="7" class="empty">
                    Aucun mouvement trouvé.
                </td>
            </tr>

            <% } %>

        </table>

    </div>
</div>

</body>
</html>
