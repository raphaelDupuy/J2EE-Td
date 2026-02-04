import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan("java")
public class ConfigRegion {

	@Bean(name = "capitaleRegion")
	public Ville ConfigVille() {
		return new Ville();
	}

	@Bean(initMethod="debut")
	public Pays ConfigPays() {
		return new Pays();
	}

	@Bean(name = "megaPole")
	public Ville CongigMegapole() {
		return new Ville();
	}	

	@Bean
	Region ConfigMaRegion() {
		return new Region();
	}
		
	
}
