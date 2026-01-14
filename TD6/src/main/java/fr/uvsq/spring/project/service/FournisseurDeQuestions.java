package fr.uvsq.spring.project.service;

import fr.uvsq.spring.project.entity.Question;

public class FournisseurDeQuestions implements Fournisseur {

	private Question lesQuestions;

	public Question getLesQuestions() {
		return lesQuestions;
	}

	public void setLesQuestions(Question lesQuestions) {
		this.lesQuestions = lesQuestions;
	}
	
	public void genereQuestionnaire() {
		System.out.print(lesQuestions.popLesQuestions());
	}	
}
