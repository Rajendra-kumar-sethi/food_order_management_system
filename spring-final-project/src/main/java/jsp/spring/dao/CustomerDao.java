package jsp.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.spring.entity.Customer;
import jsp.spring.repository.CustomerRepository;

@Repository
public class CustomerDao {
	@Autowired
	private CustomerRepository customerRepository;
	//1.add customer
	public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }
	//2.Get all Customer
    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }
    //3.getById
    public Optional<Customer> getCustomerById(Integer id){
        return customerRepository.findById(id);
    }
    //4.getByEmail
    public Optional<Customer> getCustomerByEmail(String email){
        return customerRepository.findByEmail(email);
    }
    //5.getByContact
    public Optional<Customer> getCustomerByContact(Long contact){
        return customerRepository.findByContact(contact);
    }
    
    //6.Delete
    public void deleteCustomer(Customer customer){
    	customerRepository.delete(customer);
    }
    
    //7.Update
	public Customer updateCustomer(Customer customer){
		return customerRepository.save(customer);
	}
}
