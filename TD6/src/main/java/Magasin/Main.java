package Magasin;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Magasin.Service.Magasin;

public class Main {

	public static void main(String[] args) {
		
		ApplicationContext monContext = new ClassPathXmlApplicationContext("magasinBean.xml");		
		Magasin monMagasin = (Magasin) monContext.getBean("magasin");
		monMagasin.livre();
		
	}
	
}
