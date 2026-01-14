package Application;

public class Application {

	Fournisseur fournisseur;
	Identite Id;
	
	public Fournisseur getFournisseur() {
		return fournisseur;
	}
	public void setFournisseur(Fournisseur fournisseur) {
		this.fournisseur = fournisseur;
	}
	public Identite getId() {
		return Id;
	}
	public void setId(Identite id) {
		Id = id;
	}
	public void display() {
		System.out.print("Fournisseur : " + fournisseur.affiche() + "\nIdentité : " + Id.affiche());
	}
	
}
