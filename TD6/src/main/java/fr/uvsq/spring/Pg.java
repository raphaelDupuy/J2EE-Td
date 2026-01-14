package fr.uvsq.spring;

import fr.uvsq.spring.project.service.Configure;
import fr.uvsq.spring.project.service.Fournisseur;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Pg {

	public static void main(String[] args) {
		
		ApplicationContext monContext = new ClassPathXmlApplicationContext("mesBeansAMoi.xml");		
		
		Configure conf  = (Configure) monContext.getBean("choixEnvironnement") ;
		conf.affiche() ;
		
		Fournisseur quest = (Fournisseur) monContext.getBean("titi");
		quest.genereQuestionnaire();
	}
	
	
}
