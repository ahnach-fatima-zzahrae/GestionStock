

package ma.est.gestionstock.controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.est.gestionstock.dao.UtilisateurDAO;
import ma.est.gestionstock.model.Utilisateur;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    private UtilisateurDAO utilisateurDAO;

    @Override
    public void init() {
        utilisateurDAO = new UtilisateurDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        Utilisateur utilisateur =
                utilisateurDAO.authentifier(email, motDePasse);

        System.out.println("Email reçu: " + email);
        System.out.println("Utilisateur trouvé: " + (utilisateur != null));

        if (utilisateur != null) {

            HttpSession session = request.getSession();
            session.setAttribute("utilisateur", utilisateur);

            response.sendRedirect("DashboardServlet");

        } else {

            request.setAttribute("erreur",
                    "Email ou mot de passe incorrect");

            request.getRequestDispatcher("/WEB-INF/jsp/Login.jsp")
                   .forward(request, response);
        }
    }
}
