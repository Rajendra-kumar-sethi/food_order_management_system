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
import jsp.spring.entity.Payment;
import jsp.spring.entity.PaymentMethod;
import jsp.spring.entity.PaymentStatus;
import jsp.spring.service.PaymentService;

@RestController
public class PaymentController {
	@Autowired
	private PaymentService paymentService;
	
	//add
	@PostMapping("/payment")
    public ResponseEntity<ResponseStructure<Payment>> addPayment(
            @RequestBody Payment payment){

        return paymentService.addPayment(payment);
        
       /* {
        	  "paymentMethod": "UPI",
        	  "paymentStatus": "SUCCESS",
        	  "order": {
        	    "orderId": 1
        	  }
        	}*/
    }
	
	
	
	//get payment ById
	@GetMapping("/payment/{paymentId}")
	public ResponseEntity<ResponseStructure<Payment>> getById(@PathVariable Integer paymentId){
		return paymentService.getById(paymentId);
	}
	
	//Get PaymentStatus
	@GetMapping("/payment/status/{paymentStatus}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getByStatus(@PathVariable PaymentStatus paymentStatus){
		return paymentService.getByStatus(paymentStatus);
	}
	
	//Get Payment By Method
	@GetMapping("/payment/method/{paymentMethod}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getByMethod(@PathVariable PaymentMethod paymentMethod){
		return paymentService.getPaymentMethod(paymentMethod);
	}
	
	//update status
	@PutMapping("/payment/{id}/method")
	public ResponseEntity<ResponseStructure<Payment>> updateMethod(
	        @PathVariable Integer paymentId,
	        @RequestParam PaymentMethod paymentMethod){

	    return paymentService.updatePaymentMethod(paymentId, paymentMethod);
	}
	
}
