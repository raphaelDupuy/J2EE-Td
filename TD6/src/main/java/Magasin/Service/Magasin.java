package Magasin.Service;

import java.util.ArrayList;
import Magasin.Entity.Option;
import Magasin.Entity.Livraison;

public class Magasin {

	String nom;
	Livraison livraison;
	ArrayList<Option> options = new ArrayList<Option>();

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Livraison getLivraison() {
		return livraison;
	}

	public void setLivraison(Livraison livraison) {
		this.livraison = livraison;
	}

	public ArrayList<Option> getOptions() {
		return options;
	}

	public void setOptions(ArrayList<Option> options) {
		this.options = options;
	}

	public Magasin(String nom, Livraison livraison) {
		this.nom = nom;
		this.livraison = livraison;
	}
	
	public void livre() {
		System.out.print("Envoi " + this.nom + "\n - Livraison " + livraison.affiche() + "\n - Options : " + options.get(0).affiche() + ", " + options.get(1).affiche());
	}
	
}
