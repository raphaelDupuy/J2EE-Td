package Magasin.Entity;

public class LivraisonDrone implements Livraison {

	TypeLogement logement;

	@Override
	public String affiche() {
		return "par drone";
	}

	public TypeLogement getLogement() {
		return logement;
	}

	public void setLogement(TypeLogement logement) {
		this.logement = logement;
	}

}
