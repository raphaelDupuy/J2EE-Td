package amis.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import amis.Entity.Login;

@Repository
public interface LoginDAO extends CrudRepository<Login, Long> {
	
	Login findByNom(String nom);
}