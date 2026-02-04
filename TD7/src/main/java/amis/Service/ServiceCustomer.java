package amis.Service;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import amis.Entity.Customer;
import amis.Repository.CustomerDAO;

@Service("customerService")
public class ServiceCustomer implements InterfaceServiceCustomer {
	
	@Autowired
	CustomerDAO customerDao;
	
	public void sauve(Customer customer) {
		customerDao.save(customer);
	}
	
	public List<Customer> findAll() {
		List<Customer> list = new ArrayList<>();
		customerDao.findAll().forEach(list::add);
		return list;
	}
	
	public Customer get(Long id) {
		return customerDao.findById(id).orElse(null);
	}
	
	public void delete(Long id) {
		customerDao.deleteById(id);
	}
	
	public CustomerDAO getCustomerDao() {
		return customerDao;
	}
	
	public void setCustomerDao(CustomerDAO customerDao) {
		this.customerDao = customerDao;
	}
}