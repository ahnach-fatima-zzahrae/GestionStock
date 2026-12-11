package ma.est.gestionstock.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ma.est.gestionstock.model.Mouvement;

public class MouvementDAO {

    public void ajouterMouvement(Mouvement mouvement) throws SQLException {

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

                    try (PreparedStatement ps = con.prepareStatement(sqlEntree)) {
                        ps.setInt(1, mouvement.getQuantite());
                        ps.setInt(2, mouvement.getIdProduit());
                        lignesModifiees = ps.executeUpdate();
                    }

                } else if ("SORTIE".equals(mouvement.getTypeMouvement())) {

                    try (PreparedStatement ps = con.prepareStatement(sqlSortie)) {
                        ps.setInt(1, mouvement.getQuantite());
                        ps.setInt(2, mouvement.getIdProduit());
                        ps.setInt(3, mouvement.getQuantite());
                        lignesModifiees = ps.executeUpdate();
                    }

                } else {
                    throw new IllegalArgumentException("Type de mouvement invalide.");
                }

                if (lignesModifiees == 0) {
                    throw new SQLException("Produit introuvable ou stock insuffisant.");
                }

                try (PreparedStatement ps = con.prepareStatement(sqlInsert)) {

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

public java.util.List<Mouvement> getAllMouvements() throws SQLException {

    java.util.List<Mouvement> mouvements = new java.util.ArrayList<>();

    String sql = "SELECT * FROM mouvement ORDER BY date_mouvement DESC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         java.sql.ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

            Mouvement m = new Mouvement(
                rs.getInt("id_produit"),
                rs.getInt("id_utilisateur"),
                rs.getString("type_mouvement"),
                rs.getInt("quantite"),
                rs.getString("motif")
            );

            m.setIdMouvement(rs.getInt("id_mouvement"));

            java.sql.Timestamp date = rs.getTimestamp("date_mouvement");

            if (date != null) {
                m.setDateMouvement(date.toLocalDateTime());
            }

            mouvements.add(m);
        }
    }

    return mouvements;
}

public java.util.List<Mouvement> getMouvementsByProduit(int idProduit)
        throws SQLException {

    java.util.List<Mouvement> mouvements = new java.util.ArrayList<>();

    String sql = "SELECT * FROM mouvement WHERE id_produit = ? ORDER BY date_mouvement DESC";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setInt(1, idProduit);

        try (java.sql.ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Mouvement m = new Mouvement(
                    rs.getInt("id_produit"),
                    rs.getInt("id_utilisateur"),
                    rs.getString("type_mouvement"),
                    rs.getInt("quantite"),
                    rs.getString("motif")
                );

                m.setIdMouvement(rs.getInt("id_mouvement"));

                java.sql.Timestamp date = rs.getTimestamp("date_mouvement");

                if (date != null) {
                    m.setDateMouvement(date.toLocalDateTime());
                }

                mouvements.add(m);
            }
        }
    }

    return mouvements;
}

}
