package jsp.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.spring.dao.OrderDao;
import jsp.spring.dao.PaymentDao;
import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.Order;
import jsp.spring.entity.Payment;
import jsp.spring.entity.PaymentMethod;
import jsp.spring.entity.PaymentStatus;

@Service
public class PaymentService {
	@Autowired
	private PaymentDao paymentDao;
	
	@Autowired
	private OrderDao orderDao;
	
	//save , check null , update .......
	public ResponseEntity<ResponseStructure<Payment>> addPayment(Payment payment){
	    ResponseStructure<Payment> res = new ResponseStructure<>();

	    // checking order
	    if(payment.getOrder() == null || payment.getOrder().getOrderId() == null){
	        res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	        res.setMessage("order is required");
	        return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
	    }

	    // check order exists yaa nehi 
	    Optional<Order> opt = orderDao.getOrderById(payment.getOrder().getOrderId());
	    if(opt.isEmpty()){
	        res.setStatusCode(HttpStatus.NOT_FOUND.value());
	        res.setMessage("order not found");
	        return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
	    }
	    Order order = opt.get();

	    // if order agar null nehi hee ta update karega 
	    if(order.getPayment() != null){
	        Payment existing = order.getPayment();
	        existing.setPaymentMethod(payment.getPaymentMethod());
	        existing.setPaymentStatus(payment.getPaymentStatus());
	        existing.setAmount(order.getTotalAmount());

	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("payment updated");
	        res.setData(paymentDao.save(existing));

	        return new ResponseEntity<>(res, HttpStatus.OK);
	    }

	    // if payment is new then add new payment
	    payment.setAmount(order.getTotalAmount());
	    payment.setOrder(order);

	    res.setStatusCode(HttpStatus.OK.value());
	    res.setMessage("payment added");
	    res.setData(paymentDao.save(payment));

	    return new ResponseEntity<>(res, HttpStatus.OK);
	}
	
	//Get payment ById
	public ResponseEntity<ResponseStructure<Payment>> getById(Integer paymentId){
		ResponseStructure<Payment> res=new ResponseStructure<Payment>();
		Optional<Payment> opt=paymentDao.getById(paymentId);
		if(opt.isEmpty()) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("ID not found");
			return new ResponseEntity<ResponseStructure<Payment>>(res,HttpStatus.NOT_FOUND);
		}
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("data fetched");
		res.setData(opt.get());
		return new ResponseEntity<ResponseStructure<Payment>>(res,HttpStatus.OK);
	}
	
	//Get payment status
	public ResponseEntity<ResponseStructure<List<Payment>>> getByStatus(PaymentStatus paymentStatus){
		ResponseStructure<List<Payment>> res=new ResponseStructure<List<Payment>>();
		List<Payment> list=paymentDao.getByStatus(paymentStatus);
		if(list.isEmpty()) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("status not found or exist");
			return new ResponseEntity<ResponseStructure<List<Payment>>>(res,HttpStatus.NOT_FOUND);
		}
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("status fetched ");
		res.setData(list);
		return new ResponseEntity<ResponseStructure<List<Payment>>>(res,HttpStatus.OK);
	}
	
	
	//Find by PaymentMethod
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentMethod(PaymentMethod paymentMethod){
		ResponseStructure<List<Payment>> res=new ResponseStructure<List<Payment>>();
		
		List<Payment> list=paymentDao.getPaymentMethod(paymentMethod);
		
		if(list.isEmpty()) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("method of payment not found");
			return new ResponseEntity<ResponseStructure<List<Payment>>>(res,HttpStatus.NOT_FOUND);
		}
		
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("data fetched");
		res.setData(list);
		return new ResponseEntity<ResponseStructure<List<Payment>>>(res,HttpStatus.OK);
	}
	
	
	//update status
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentMethod(
	        Integer paymentId,
	        PaymentMethod paymentMethod){

	    ResponseStructure<Payment> res = new ResponseStructure<>();

	    Optional<Payment> opt = paymentDao.getById(paymentId);

	    // if payment is not there
	    if(opt.isEmpty()){
	        res.setStatusCode(HttpStatus.NOT_FOUND.value());
	        res.setMessage("Payment not found");
	        return new ResponseEntity<ResponseStructure<Payment>>(res,HttpStatus.NOT_FOUND);
	    }

	    Payment payment = opt.get();

	    // if already is payment success then
	    if(payment.getPaymentStatus() == PaymentStatus.SUCCESS){
	        res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	        res.setMessage("Payment already completed, cannot change method");
	        return new ResponseEntity<ResponseStructure<Payment>>(res,HttpStatus.BAD_REQUEST);
	    }

	    // save method
	    payment.setPaymentMethod(paymentMethod);

	    res.setStatusCode(HttpStatus.OK.value());
	    res.setMessage("Payment method updated");
	    res.setData(paymentDao.save(payment));

	    return new ResponseEntity<ResponseStructure<Payment>>(res,HttpStatus.OK);
	}
	
	
	
	
	
	
	
}
