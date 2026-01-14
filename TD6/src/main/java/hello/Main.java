package hello;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		ApplicationContext monContext = new ClassPathXmlApplicationContext("maConf.xml");		
		HelloWorld helloWorld = (HelloWorld) monContext.getBean("hW");
		helloWorld.display();

	}
	
}
