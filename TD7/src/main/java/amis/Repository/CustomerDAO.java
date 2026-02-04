package amis.Repository;

import org.springframework.data.repository.CrudRepository;

import amis.Entity.Customer;

public interface CustomerDAO extends CrudRepository<Customer, Long> {
	
}
