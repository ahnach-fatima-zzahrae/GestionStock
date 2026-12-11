package ma.est.gestionstock.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import ma.est.gestionstock.dao.IProduitDAO;
import ma.est.gestionstock.model.Produit;
import ma.est.gestionstock.dao.MouvementDAO;
import ma.est.gestionstock.model.Mouvement;
import ma.est.gestionstock.dao.ProduitDAO;
import ma.est.gestionstock.model.Produit;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/mouvements")
public class MouvementServlet extends HttpServlet {

    private MouvementDAO mouvementDAO;
    private ProduitDAO produitDAO;

    @Override
    public void init() throws ServletException {
        mouvementDAO = new MouvementDAO();
        produitDAO = new ProduitDAO();
    }


@Override
protected void doGet(HttpServletRequest request,
                     HttpServletResponse response)
        throws ServletException, IOException {

    try {
        String type = request.getParameter("type");
        String nomProduit = request.getParameter("nomProduit");

        if (type == null) type = "";
        if (nomProduit == null) nomProduit = "";

        List<Mouvement> mouvements;

        if (!nomProduit.trim().isEmpty()) {
            mouvements = mouvementDAO.rechercherMouvements(
                nomProduit.trim(), type.trim()
            );
        } else if (!type.trim().isEmpty()) {
            mouvements = mouvementDAO.getMouvementsByType(type.trim());
        } else {
            mouvements = mouvementDAO.getAllMouvements();
        }

        
        List<Produit> produits = produitDAO.afficher();

        request.setAttribute("mouvements", mouvements);
        request.setAttribute("produits", produits);
        request.setAttribute("typeSelectionne", type);
        request.setAttribute("nomProduit", nomProduit);

        request.getRequestDispatcher("/mouvements.jsp")
               .forward(request, response);

    } catch (Exception e) {
        throw new ServletException(
            "Erreur lors du chargement des mouvements", e
        );
    }
}

@Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    try {
        int idProduit = Integer.parseInt(
            request.getParameter("idProduit")
        );

        int quantite = Integer.parseInt(
            request.getParameter("quantite")
        );

        String type = request.getParameter("typeMouvement");
        String motif = request.getParameter("motif");

        // ID utilisateur temporaire: Admin
        int idUtilisateur = 1;

        Mouvement mouvement = new Mouvement(
            idProduit,
            idUtilisateur,
            type,
            quantite,
            motif
        );

        try {
            mouvementDAO.ajouterMouvement(mouvement);

            request.getSession().setAttribute(
                "success",
                "Mouvement enregistré avec succès !"
            );

        } catch (SQLException e) {

            request.getSession().setAttribute(
                "erreur",
                "Stock insuffisant ! Quantité demandée supérieure au stock disponible."
            );
        }

        response.sendRedirect(
            request.getContextPath() + "/mouvements"
        );
    } catch (Exception e) {
        throw new ServletException(
            "Erreur lors de l'ajout du mouvement", e
        );
    }
}

}