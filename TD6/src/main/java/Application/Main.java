package Application;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		ApplicationContext monContext = new ClassPathXmlApplicationContext("appliBean.xml");		
		Application monApp = (Application) monContext.getBean("app");
		monApp.display();
		
	}
}
