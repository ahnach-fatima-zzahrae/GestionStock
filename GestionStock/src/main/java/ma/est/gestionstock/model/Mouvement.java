
package ma.est.gestionstock.model;

import java.time.LocalDateTime;

public class Mouvement {

    private int idMouvement;
    private int idProduit;
    private int idUtilisateur;
    private String typeMouvement;
    private int quantite;
    private LocalDateTime dateMouvement;
    private String motif;
    private String nomProduit;
	public int getIdMouvement() {
		return idMouvement;
	}
	public void setIdMouvement(int idMouvement) {
		this.idMouvement = idMouvement;
	}
	public int getIdProduit() {
		return idProduit;
	}
	public void setIdProduit(int idProduit) {
		this.idProduit = idProduit;
	}
	public String getNomProduit() {
	    return nomProduit;
	}

	public void setNomProduit(String nomProduit) {
	    this.nomProduit = nomProduit;
	}
	public int getIdUtilisateur() {
		return idUtilisateur;
	}
	public Mouvement(int idProduit, int idUtilisateur, String typeMouvement, int quantite, String motif) {
		super();
		this.idProduit = idProduit;
		this.idUtilisateur = idUtilisateur;
		this.typeMouvement = typeMouvement;
		this.quantite = quantite;
		this.motif = motif;
	}
	public void setIdUtilisateur(int idUtilisateur) {
		this.idUtilisateur = idUtilisateur;
	}
	public String getTypeMouvement() {
		return typeMouvement;
	}
	public void setTypeMouvement(String typeMouvement) {
		this.typeMouvement = typeMouvement;
	}
	public int getQuantite() {
		return quantite;
	}
	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}
	public LocalDateTime getDateMouvement() {
		return dateMouvement;
	}
	public void setDateMouvement(LocalDateTime dateMouvement) {
		this.dateMouvement = dateMouvement;
	}
	public String getMotif() {
		return motif;
	}
	public void setMotif(String motif) {
		this.motif = motif;
	}

}
