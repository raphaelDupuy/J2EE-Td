package Magasin.Entity;

public class LivraisonClassique implements Livraison {

	int delai;
	
	@Override
	public String affiche() {
		return "Classique, sous " + delai + " jours ouvré";
	}

	public int getDelai() {
		return delai;
	}

	public void setDelai(int delai) {
		this.delai = delai;
	}

}
