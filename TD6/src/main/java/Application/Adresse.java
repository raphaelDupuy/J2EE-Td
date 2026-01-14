package Application;

public class Adresse {

	String rue;
	String ville;
	
	public String getRue() {
		return rue;
	}
	public void setRue(String rue) {
		this.rue = rue;
	}
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}
	public String affiche() {
		return "Rue " + rue + ", " + ville;
	}
	
}
