package jsp.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.spring.dao.CustomerDao;
import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.Customer;
import jsp.spring.exception.IdNotFoundException;
import jsp.spring.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerDao customerDao;
	
	@Autowired
	private CustomerRepository customerRepository;
	
	
	//1. Add Customer into Database
	public ResponseEntity<ResponseStructure<Customer>> createCustomer(Customer customer){

        ResponseStructure<Customer> res = new ResponseStructure<>();

        if(String.valueOf(customer.getContact()).length()!=10){
            throw new RuntimeException("Contact must be 10 digits");
        }
        Optional<Customer> emailCheck = customerDao.getCustomerByEmail(customer.getEmail());
        if(emailCheck.isPresent()){
            throw new RuntimeException("Email already exists");
        }
        Optional<Customer> contactCheck = customerDao.getCustomerByContact(customer.getContact());
        if(contactCheck.isPresent()){
            throw new RuntimeException("Contact already exists");
        }
        res.setStatusCode(201);
        res.setMessage("Customer Created Successfully");
        res.setData(customerDao.saveCustomer(customer));
        return new ResponseEntity<ResponseStructure<Customer>>(res,HttpStatus.OK);
    }
	
	
	//2.Fetch all data from customer
	 public ResponseEntity<ResponseStructure<List<Customer>>> getAllCustomers(){
		 ResponseStructure<List<Customer>> res=new ResponseStructure<List<Customer>>();
		 res.setStatusCode(HttpStatus.FOUND.value());
		 res.setMessage("all Customer data fetched");
		 res.setData(customerDao.getAllCustomers());
	        return new ResponseEntity<ResponseStructure<List<Customer>>>(res,HttpStatus.FOUND);
	    }
	 //3.Fetch data getCustomerById
	    public ResponseEntity<ResponseStructure<Customer>> getCustomerById(Integer id){
	        ResponseStructure<Customer> res=new ResponseStructure<Customer>();
	        Optional<Customer> opt=customerDao.getCustomerById(id);
	       if(opt.isPresent()) {
	    	   res.setStatusCode(HttpStatus.OK.value());
	    	   res.setMessage("data fetched by id");
	    	   res.setData(opt.get());
	    	   return new ResponseEntity<ResponseStructure<Customer>>(res,HttpStatus.OK);
	       }else
	        throw new IdNotFoundException("id is avaliable or not exist");
	    }
	    //4.getCustomerByContact
	    public Customer getCustomerByContact(Long contact){
	        return customerDao.getCustomerByContact(contact).orElseThrow(
	                () -> new RuntimeException("Customer Not Found"));
	    }
	    
	    //5.getCustomerByEmail
	    public Customer getCustomerByEmail(String email) {
	    	return customerDao.getCustomerByEmail(email).orElseThrow(
	    			()->new IdNotFoundException("email not found"));
	    }
	    
	    //6.update
		@PutMapping("/book")
		public ResponseEntity<ResponseStructure<String>> updatCustomer(Customer customer) {
			ResponseStructure<String> res=new ResponseStructure<String>();
			if(customer.getCustomerId()==null) {
				res.setStatusCode(HttpStatus.NOT_FOUND.value());
				res.setMessage("data not found");
				res.setData("unsuccess");
				return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.NOT_FOUND);
			}
			Optional<Customer> opt=customerRepository.findById(customer.getCustomerId());
			 if(opt.isPresent()) {
//				 customerRepository.save(customer);
				 customerDao.updateCustomer(customer);
				res.setStatusCode(HttpStatus.OK.value());
				res.setMessage("data found");
				res.setData("success");
				return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.OK);
			}else
				 res.setStatusCode(HttpStatus.NOT_FOUND.value());
		        res.setMessage("book not found");
		        res.setData("unsuccess");
		        return new ResponseEntity<ResponseStructure<String>>(res, HttpStatus.NOT_FOUND);	
		        }

//	    public void deleteCustomer(int id){
//
//	        Customer customer = getCustomerById(id);
//
//	        customerDao.deleteCustomer(customer);
//	    }
	
	
}
