package Application;

public class Fournisseur {

	String nom;
	Reference ref;
	
	Fournisseur(Reference ref) {
		this.ref = ref;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Reference getRef() {
		return ref;
	}

	public void setRef(Reference ref) {
		this.ref = ref;
	}
	
	public String affiche() {
		return nom + " - " + ref.affiche();
	}
	
}
