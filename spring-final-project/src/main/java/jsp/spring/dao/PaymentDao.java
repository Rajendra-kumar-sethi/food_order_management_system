package jsp.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.spring.entity.Payment;
import jsp.spring.entity.PaymentMethod;
import jsp.spring.entity.PaymentStatus;
import jsp.spring.repository.PaymentRepository;

@Repository
public class PaymentDao {

	@Autowired
	private PaymentRepository paymentRepository;
	
	//save payment
	public Payment addPayment(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	//Get payment ById
	public Optional<Payment> getById(Integer paymentId) {
		return paymentRepository.findById(paymentId);
	}
	
	//get PaymentStatus
	public List<Payment> getByStatus(PaymentStatus paymentStatus){
		return paymentRepository.findByPaymentStatus(paymentStatus);
	}
	
	//Get payment Method
	public List<Payment> getPaymentMethod(PaymentMethod paymentMethod){
		return paymentRepository.findByPaymentMethod(paymentMethod);
	}
	
	//update status
	public Payment save(Payment payment){
	    return paymentRepository.save(payment);
	}
	
	
	
}
