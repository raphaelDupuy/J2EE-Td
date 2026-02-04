import org.springframework.beans.factory.annotation.Value;

public class Pays {

	@Value("France")
	String nom;

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}
	
	public void debut() {
		System.out.println("Un nouveau pays a été crée : " + this.nom);
	}
	
}
