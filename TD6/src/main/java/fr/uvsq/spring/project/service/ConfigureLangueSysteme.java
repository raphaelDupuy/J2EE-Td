package fr.uvsq.spring.project.service;

import fr.uvsq.spring.project.entity.Langue;
import fr.uvsq.spring.project.entity.Systeme;

public class ConfigureLangueSysteme implements Configure {

	Langue langue;
	Systeme systeme;
	
	public Langue getLangue() {
		return langue;
	}

	public void setLangue(Langue langue) {
		this.langue = langue;
	}

	public Systeme getSysteme() {
		return systeme;
	}

	public void setSysteme(Systeme systeme) {
		this.systeme = systeme;
	}

	public void affiche() {
		System.out.printf("Langue : ");
		System.out.print(langue.affiche());
		System.out.printf("\nSystème : ");
		System.out.print(systeme.affiche());
		System.out.print("\n");
	};
	
}
