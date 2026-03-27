package jsp.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.Customer;
import jsp.spring.service.CustomerService;

@RestController
public class CustomerController {
	
	@Autowired
	private CustomerService customerService;
	
	 @PostMapping("/customer")
	    public ResponseEntity<ResponseStructure<Customer>> addData(@RequestBody Customer customer){
		 return customerService.createCustomer(customer);
	 }
	 
	 //fetch all the customer
	 @GetMapping("/customer")
	 public ResponseEntity<ResponseStructure<List<Customer>>> getData(){
		 return customerService.getAllCustomers();
	 }
	 
	 //Fetch data BYId
	 @GetMapping("/customer/{customerId}")
	 public ResponseEntity<ResponseStructure<Customer>> getById(@PathVariable Integer customerId){
		 return customerService.getCustomerById(customerId);
	 }
	 
	 //fetch data by Contact
	 @GetMapping("/customer/contact/{contact}")
	 public Customer getByContact(@PathVariable Long contact) {
		 return customerService.getCustomerByContact(contact);
	 }
	 
	 //Fetch bY email
	 @GetMapping("customer/email/{email}")
	 public Customer getByEmail(@PathVariable String email) {
		 return customerService.getCustomerByEmail(email);
	 }
	 
	 //update 
	 @PutMapping("/book")
	 public ResponseEntity<ResponseStructure<String>> updateCustomer(@RequestBody Customer customer){
		 return customerService.updatCustomer(customer);
	 }
	 
	 
	
	 
	 
	 
	 
	 
	 
}
