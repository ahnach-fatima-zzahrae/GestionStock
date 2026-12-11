
package ma.est.gestionstock.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.est.gestionstock.dao.DBConnection;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("utilisateur") == null) {

            response.sendRedirect("Login.jsp");
            return;
        }

        int totalProduits = 0;
        int totalCategories = 0;
        int stockFaible = 0;
        int totalMouvements = 0;

        try (Connection conn = DBConnection.getConnection()) {

            String sqlProduits = "SELECT COUNT(*) FROM produit";

            try (PreparedStatement ps =
                     conn.prepareStatement(sqlProduits);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalProduits = rs.getInt(1);
                }
            }

            String sqlCategories = "SELECT COUNT(*) FROM categorie";

            try (PreparedStatement ps =
                     conn.prepareStatement(sqlCategories);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalCategories = rs.getInt(1);
                }
            }

            String sqlStock =
                "SELECT COUNT(*) FROM produit WHERE stock_actuel <= seuil_alerte";

            try (PreparedStatement ps =
                     conn.prepareStatement(sqlStock);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    stockFaible = rs.getInt(1);
                }
            }

            String sqlMouvements =
                "SELECT COUNT(*) FROM mouvement";

            try (PreparedStatement ps =
                     conn.prepareStatement(sqlMouvements);
                 ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    totalMouvements = rs.getInt(1);
                }
            }

        } catch (Exception e) {
            throw new ServletException(
                "Erreur lors du chargement du Dashboard", e);
        }

        request.setAttribute("totalProduits", totalProduits);
        request.setAttribute("totalCategories", totalCategories);
        request.setAttribute("stockFaible", stockFaible);
        request.setAttribute("totalMouvements", totalMouvements);

        request.getRequestDispatcher("/WEB-INF/jsp/Dashboard.jsp")
               .forward(request, response);
    }
}
