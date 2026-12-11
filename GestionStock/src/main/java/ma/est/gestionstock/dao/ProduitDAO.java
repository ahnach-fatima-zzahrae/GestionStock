
package ma.est.gestionstock.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import ma.est.gestionstock.model.Produit;
import ma.est.gestionstock.dao.DBConnection;

public class ProduitDAO implements IProduitDAO {

    @Override
    public List<Produit> afficher() {

        List<Produit> produits = new ArrayList<>();

        String sql = "SELECT * FROM produit ORDER BY nom_produit";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Produit p = new Produit();

                p.setId_produit(rs.getInt("id_produit"));
                p.setNom_produit(rs.getString("nom_produit"));
                p.setDescription(rs.getString("description"));
                p.setPrix(rs.getDouble("prix"));
                p.setStock_actuel(rs.getInt("stock_actuel"));
                p.setSeuil_alerte(rs.getInt("seuil_alerte"));
                p.setId_categorie(rs.getInt("id_categorie"));

                produits.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return produits;
    }
}
