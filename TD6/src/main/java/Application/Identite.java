package Application;

public class Identite {

	Adresse Ad;

	public Adresse getAd() {
		return Ad;
	}

	public void setAd(Adresse ad) {
		Ad = ad;
	}
	
	public String affiche() {
		return Ad.affiche();
	}
}
