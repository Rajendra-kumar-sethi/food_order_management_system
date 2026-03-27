package jsp.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.Order;
import jsp.spring.entity.OrderStstus;
import jsp.spring.service.OrderService;

@RestController
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	
	//place order
	@PostMapping("/order")
	public ResponseEntity<ResponseStructure<Order>> addOrder(@RequestBody Order order) { 
		return orderService.placeOrder(order);
		/*
		 {
	  "customer": {
	    "customerId": 1
	  },
	  "orderItems": [
	    {
	      "quantity": 3,
	      "menuItem": {
	        "itemId": 1
	      }
	    },
	    {
	      "quantity": 3,
	      "menuItem": {
	        "itemId": 2
	      }
	    }
	  ],
	  "payment": {
	    "paymentMethod": "UPI",
	    "paymentStatus": "SUCCESS"
	  }
	}
		  */

	}
	
	//Get all Data
	@GetMapping("/order")
	public ResponseEntity<ResponseStructure<List<Order>>> getAll(){
		return orderService.getAll();
	}
	
	//Get order by customer
    @GetMapping("/order/customer/{customerId}")
    public ResponseEntity<ResponseStructure<List<Order>>> getOrderByCustomer(@PathVariable Integer customerId){
    	return orderService.getOrderByCustomer(customerId);
    }
    
    //Update Status
    @PutMapping("/order/{orderId}/status")
    public ResponseEntity<ResponseStructure<Order>> updateStatus(@PathVariable Integer orderId,@RequestParam OrderStstus status){
    	return orderService.updateStatus(orderId, status);
    }
    
    //Cancel status
    @PutMapping("order/{orderId}/cancel")
    public ResponseEntity<ResponseStructure<Order>> cancelStatus(@PathVariable Integer orderId){
    	return orderService.cancleOrder(orderId);
    }
    
    //get order By status
    @GetMapping("order/status")
    public ResponseEntity<ResponseStructure<List<Order>>> getOrderByStatus(@RequestParam OrderStstus status){
    	return orderService.getOrderByStatus(status);
    }
    
    //get TotalAmountBetween Range 
    @GetMapping("order/amount")
    public ResponseEntity<ResponseStructure<List<Order>>> getByAmount(@RequestParam Double min,@RequestParam Double max){
    	return orderService.getByAmountRange(min,max);
    }
    
    //get order of particular restaurant
    @GetMapping("/order/resturent/{resturentId}")
    public ResponseEntity<ResponseStructure<List<Order>>> getOrderByResturent(@PathVariable Integer resturentId){
    	return orderService.getOrderByResturent(resturentId);    
    }
    
    
    
    
    
}
