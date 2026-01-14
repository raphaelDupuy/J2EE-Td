package Magasin.Entity;

public class OptionRetour implements Option {

	int duree;

	public int getDuree() {
		return duree;
	}

	public void setDuree(int duree) {
		this.duree = duree;
	}

	@Override
	public String affiche() {
		return "Retour sous " +duree + " jours";
	}
	
}
