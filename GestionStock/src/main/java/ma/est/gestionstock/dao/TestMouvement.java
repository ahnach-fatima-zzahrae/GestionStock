package ma.est.gestionstock.dao;
import ma.est.gestionstock.service.MouvementService;
import ma.est.gestionstock.model.Mouvement;
import ma.est.gestionstock.dao.MouvementDAO;

public class TestMouvement {

    public static void main(String[] args) {

        MouvementService service = new MouvementService();
        MouvementDAO dao = new MouvementDAO();

        try {
            // Stock avant les tests
            System.out.println("Stock initial : "
                    + dao.getStockActuel(1));

            // Test ENTREE
            Mouvement entree =
                    new Mouvement(1, 1, "ENTREE", 5, "Test entree valide");

            service.ajouterMouvement(entree);

            System.out.println("ENTREE ajoutee avec succes !");
            System.out.println("Stock apres ENTREE : "
                    + dao.getStockActuel(1));

            // Test SORTIE
            Mouvement sortie =
                    new Mouvement(1, 1, "SORTIE", 5, "Test sortie valide");

            service.ajouterMouvement(sortie);

            System.out.println("SORTIE ajoutee avec succes !");
            System.out.println("Stock final : "
                    + dao.getStockActuel(1));

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
            e.printStackTrace();
        }
    }
}