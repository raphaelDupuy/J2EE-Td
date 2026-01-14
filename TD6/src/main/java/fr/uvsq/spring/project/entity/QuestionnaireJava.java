package fr.uvsq.spring.project.entity;

public class QuestionnaireJava implements Question {

	@Override
	public String popLesQuestions() {
		return "Quel est le prénom de l'auteur de Java ? Ryan ou James ?";
	}

}
