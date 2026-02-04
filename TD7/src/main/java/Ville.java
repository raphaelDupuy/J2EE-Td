import org.springframework.beans.factory.annotation.Value;


public class Ville {

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	@Value("Paris")
	String nom;
	
}
