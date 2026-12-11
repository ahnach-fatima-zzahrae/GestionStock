
package ma.est.gestionstock.dao;

import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ma.est.gestionstock.model.Mouvement;

public class MouvementDAO {

    // Ajouter un mouvement et modifier le stock
    public void ajouterMouvement(Mouvement mouvement)
            throws SQLException {

        if (mouvement.getQuantite() <= 0) {
            throw new IllegalArgumentException(
                "La quantite doit etre superieure a zero."
            );
        }

        String sqlEntree =
            "UPDATE produit SET stock_actuel = stock_actuel + ? WHERE id_produit = ?";

        String sqlSortie =
            "UPDATE produit SET stock_actuel = stock_actuel - ? WHERE id_produit = ? AND stock_actuel >= ?";

        String sqlInsert =
            "INSERT INTO mouvement (id_produit, id_utilisateur, type_mouvement, quantite, motif) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            con.setAutoCommit(false);

            try {
                int lignesModifiees;

                if ("ENTREE".equals(mouvement.getTypeMouvement())) {

                    try (PreparedStatement ps =
                            con.prepareStatement(sqlEntree)) {

                        ps.setInt(1, mouvement.getQuantite());
                        ps.setInt(2, mouvement.getIdProduit());

                        lignesModifiees = ps.executeUpdate();
                    }

                } else if ("SORTIE".equals(mouvement.getTypeMouvement())) {

                    try (PreparedStatement ps =
                            con.prepareStatement(sqlSortie)) {

                        ps.setInt(1, mouvement.getQuantite());
                        ps.setInt(2, mouvement.getIdProduit());
                        ps.setInt(3, mouvement.getQuantite());

                        lignesModifiees = ps.executeUpdate();
                    }

                } else {
                    throw new IllegalArgumentException(
                        "Type de mouvement invalide."
                    );
                }

                if (lignesModifiees == 0) {
                    throw new SQLException(
                        "Produit introuvable ou stock insuffisant."
                    );
                }

                try (PreparedStatement ps =
                        con.prepareStatement(sqlInsert)) {

                    ps.setInt(1, mouvement.getIdProduit());
                    ps.setInt(2, mouvement.getIdUtilisateur());
                    ps.setString(3, mouvement.getTypeMouvement());
                    ps.setInt(4, mouvement.getQuantite());
                    ps.setString(5, mouvement.getMotif());

                    ps.executeUpdate();
                }

                con.commit();

            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        }
    }

    // Convertir une ligne SQL en objet Mouvement
    private Mouvement mapperMouvement(ResultSet rs)
            throws SQLException {

        Mouvement m = new Mouvement(
            rs.getInt("id_produit"),
            rs.getInt("id_utilisateur"),
            rs.getString("type_mouvement"),
            rs.getInt("quantite"),
            rs.getString("motif")
        );

        m.setIdMouvement(rs.getInt("id_mouvement"));

        // Nom du produit
        m.setNomProduit(rs.getString("nom_produit"));

        if (rs.getTimestamp("date_mouvement") != null) {
            m.setDateMouvement(
                rs.getTimestamp("date_mouvement").toLocalDateTime()
            );
        }

        return m;
    }

    // Afficher tous les mouvements
    public List<Mouvement> getAllMouvements()
            throws SQLException {

        List<Mouvement> mouvements = new ArrayList<>();

        String sql = "SELECT m.*, p.nom_produit "
                   + "FROM mouvement m "
                   + "JOIN produit p ON m.id_produit = p.id_produit "
                   + "ORDER BY m.date_mouvement DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                mouvements.add(mapperMouvement(rs));
            }
        }

        return mouvements;
    }

    // Afficher les mouvements d'un produit
    public List<Mouvement> getMouvementsByProduit(int idProduit)
            throws SQLException {

        List<Mouvement> mouvements = new ArrayList<>();

        String sql = "SELECT m.*, p.nom_produit "
                   + "FROM mouvement m "
                   + "JOIN produit p ON m.id_produit = p.id_produit "
                   + "WHERE m.id_produit = ? "
                   + "ORDER BY m.date_mouvement DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProduit);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    mouvements.add(mapperMouvement(rs));
                }
            }
        }

        return mouvements;
    }

    // Consulter le stock actuel
    public int getStockActuel(int idProduit)
            throws SQLException {

        String sql =
            "SELECT stock_actuel FROM produit WHERE id_produit = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProduit);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("stock_actuel");
                }
            }
        }

        return -1;
    }

    // Filtrer par type
    public List<Mouvement> getMouvementsByType(String type)
            throws SQLException {

        List<Mouvement> mouvements = new ArrayList<>();

        String sql = "SELECT m.*, p.nom_produit "
                   + "FROM mouvement m "
                   + "JOIN produit p ON m.id_produit = p.id_produit "
                   + "WHERE m.type_mouvement = ? "
                   + "ORDER BY m.date_mouvement DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, type);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    mouvements.add(mapperMouvement(rs));
                }
            }
        }

        return mouvements;
    }

    // Rechercher par nom du produit et filtrer par type
    public List<Mouvement> rechercherMouvements(
            String nomProduit, String type)
            throws SQLException {

        List<Mouvement> mouvements = new ArrayList<>();

        String sql = "SELECT m.*, p.nom_produit "
                   + "FROM mouvement m "
                   + "JOIN produit p ON m.id_produit = p.id_produit "
                   + "WHERE p.nom_produit LIKE ? "
                   + "AND (? = '' OR m.type_mouvement = ?) "
                   + "ORDER BY m.date_mouvement DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nomProduit + "%");
            ps.setString(2, type);
            ps.setString(3, type);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    mouvements.add(mapperMouvement(rs));
                }
            }
        }

        return mouvements;
    }
}
