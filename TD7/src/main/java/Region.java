import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;

public class Region {
	
	@Value("île de france")
	String nomRegion;
	
	@Autowired
	Ville megaPole;
	
	@Autowired
	Pays pays;
	
	@Autowired
	Ville capitaleRegion;
	
	public Ville getMegaPole() {
		return megaPole;
	}


	public void setMegaPole(Ville megaPole) {
		this.megaPole = megaPole;
	}


	public String getNomRegion() {
		return nomRegion;
	}


	public void setNomRegion(String nomRegion) {
		this.nomRegion = nomRegion;
	}


	public Pays getPays() {
		return pays;
	}


	public void setPays(Pays pays) {
		this.pays = pays;
	}


	public Ville getCapitaleRegion() {
		return capitaleRegion;
	}


	public void setCapitaleRegion(Ville capitaleRegion) {
		this.capitaleRegion = capitaleRegion;
	}


	public void affiche() {
	System.out.print("La région " + this.nomRegion + " en " + this.pays.nom + " a pour capitale " + this.capitaleRegion.nom + " et pour mégapole " + this.megaPole.nom);
	}
	
	
}


