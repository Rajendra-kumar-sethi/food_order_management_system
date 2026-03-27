package jsp.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.spring.entity.Payment;
import jsp.spring.entity.PaymentMethod;
import jsp.spring.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{
	
	//Get Payment Status
	List<Payment> findByPaymentStatus(PaymentStatus paymentStatus);
	
	//Get paymentMethod
	List<Payment> findByPaymentMethod(PaymentMethod paymentMethod);
}
