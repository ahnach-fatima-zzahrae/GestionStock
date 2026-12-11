
package ma.est.gestionstock.service;

import java.sql.SQLException;

import ma.est.gestionstock.dao.MouvementDAO;
import ma.est.gestionstock.model.Mouvement;

public class MouvementService {

    private MouvementDAO mouvementDAO = new MouvementDAO();

    public void ajouterMouvement(Mouvement mouvement)
            throws SQLException {

        
        if (mouvement.getQuantite() <= 0) {
            throw new IllegalArgumentException(
                "La quantite doit etre superieure a zero."
            );
        }

       
        if (!"ENTREE".equals(mouvement.getTypeMouvement())
                && !"SORTIE".equals(mouvement.getTypeMouvement())) {

            throw new IllegalArgumentException(
                "Le type doit etre ENTREE ou SORTIE."
            );
        }

        
        mouvementDAO.ajouterMouvement(mouvement);
    }
}
