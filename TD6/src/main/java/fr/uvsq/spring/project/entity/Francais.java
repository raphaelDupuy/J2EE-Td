package fr.uvsq.spring.project.entity;

public class Francais implements Langue {

	@Override
	public String affiche() {
		return "Français";
	}

}
