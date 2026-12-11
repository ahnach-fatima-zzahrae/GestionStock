
package ma.est.gestionstock.model;

public class Produit {

    private int id_produit;
    private String nom_produit;
    private String description;
    private double prix;
    private int stock_actuel;
    private int seuil_alerte;
    private int id_categorie;

    public Produit() {
    }

    public int getId_produit() {
        return id_produit;
    }

    public void setId_produit(int id_produit) {
        this.id_produit = id_produit;
    }

    public String getNom_produit() {
        return nom_produit;
    }

    public void setNom_produit(String nom_produit) {
        this.nom_produit = nom_produit;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public int getStock_actuel() {
        return stock_actuel;
    }

    public void setStock_actuel(int stock_actuel) {
        this.stock_actuel = stock_actuel;
    }

    public int getSeuil_alerte() {
        return seuil_alerte;
    }

    public void setSeuil_alerte(int seuil_alerte) {
        this.seuil_alerte = seuil_alerte;
    }

    public int getId_categorie() {
        return id_categorie;
    }

    public void setId_categorie(int id_categorie) {
        this.id_categorie = id_categorie;
    }
}
