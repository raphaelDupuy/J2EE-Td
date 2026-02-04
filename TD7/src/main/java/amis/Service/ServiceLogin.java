package amis.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import amis.Entity.Login;
import amis.Repository.LoginDAO;

@Service
public class ServiceLogin {
	
	@Autowired
	private LoginDAO loginDao;
	
	public void creerLogin(String nom, String pass) {
		Login login = new Login(nom, pass);
		loginDao.save(login);
	}
	
	public boolean authenticate(String nom, String pass) {
		Login login = loginDao.findByNom(nom);
		if (login != null && login.getPass().equals(pass)) {
			return true;
		}
		return false;
	}
	
	public boolean loginExists(String nom) {
		return loginDao.findByNom(nom) != null;
	}
}