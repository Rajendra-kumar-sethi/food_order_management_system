package jsp.spring.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.spring.dao.CustomerDao;
import jsp.spring.dao.MenuItemDao;
import jsp.spring.dao.OrderDao;
import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.MenuItem;
import jsp.spring.entity.Order;
import jsp.spring.entity.OrderItem;
import jsp.spring.entity.OrderStstus;
import jsp.spring.entity.Payment;
import jsp.spring.exception.IdNotFoundException;

@Service
public class OrderService {
	
	@Autowired
	private CustomerDao customerDao;
	
	@Autowired
	private MenuItemDao menuItemDao;

	@Autowired
	private OrderDao orderDao;
	
//	//1.place order
//	public ResponseEntity<ResponseStructure<Order>> placeOrder(Order order){
//		ResponseStructure<Order> res=new ResponseStructure<Order>();
//		
//		//checking for ITEMs
//		if(order.getOrderItems()==null || order.getOrderItems().isEmpty()) {
//			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
//			res.setMessage("order must have one item");
//			return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.BAD_REQUEST);
//		}
//		//checking for Customer
//		if(order.getCustomer()==null || order.getCustomer().getCustomerId()==null) {
//			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
//			res.setMessage("customer is required");
//			return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.BAD_REQUEST);
//		}
//		//checking for payment
//		if(order.getPayment()==null) {
//			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
//			res.setMessage("Payment is required");
//			return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.BAD_REQUEST);
//		}
//		//total amount calculate based on item
//		double total=0;
//		for(OrderItem oi:order.getOrderItems()) {
//			MenuItem item = menuItemDao.getMenuItemById(oi.getMenuItem().getItemId()).get();
//			double sub=oi.getQuantity()*item.getPrice();
//			oi.setSubTotal(sub);
//			
//			total=total+sub;
//			oi.setOrder(order);
//			oi.setMenuItem(item);
//		}
//		order.setTotalAmount(total);
//		order.setStatus(OrderStstus.CREATED);
//		order.setOrderDateTime(LocalDateTime.now());
//		
//		//Save
//		res.setStatusCode(HttpStatus.OK.value());
//		res.setMessage("order placed success");
//		res.setData(orderDao.placeOrder(order));
//		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.OK);
//		
//		//
	
	
	    // 1️ Place Order
	    public ResponseEntity<ResponseStructure<Order>> placeOrder(Order order) {
	        ResponseStructure<Order> res = new ResponseStructure<>();
	        // 1. Check Order Items
	        if (order.getOrderItems() == null || order.getOrderItems().isEmpty()) {
	            res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	            res.setMessage("Order must have at least one item");
	            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
	        }
	        // 2. Check Customer
	        if (order.getCustomer() == null || order.getCustomer().getCustomerId() == null) {
	            res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	            res.setMessage("Customer is required");
	            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
	        }
	        // fetch the customer data into database
	        var customerOpt = customerDao.getCustomerById(order.getCustomer().getCustomerId());
	        if (customerOpt.isEmpty()) {
	            res.setStatusCode(HttpStatus.NOT_FOUND.value());
	            res.setMessage("Customer not found");
	            return new ResponseEntity<>(res, HttpStatus.NOT_FOUND);
	        }
	        order.setCustomer(customerOpt.get());
	        // 3. Check Payment
	        if (order.getPayment() == null) {
	            res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	            res.setMessage("Payment is required");
	            return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
	        }
	        order.getPayment().setOrder(order);
	        // 4. Total calculation
	        double total = 0;
	        for (OrderItem oi : order.getOrderItems()) {
	            if (oi.getMenuItem() == null || oi.getMenuItem().getItemId() == null) {
	                res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	                res.setMessage("MenuItem is required");
	                return new ResponseEntity<>(res, HttpStatus.BAD_REQUEST);
	            }
	            MenuItem item = menuItemDao
	                    .getMenuItemById(oi.getMenuItem().getItemId())
	                    .orElseThrow(() -> new RuntimeException("Menu item not found"));
	            double sub = oi.getQuantity() * item.getPrice();
	            oi.setSubTotal(sub);
	            total += sub;
	            oi.setOrder(order);
	            oi.setMenuItem(item);
	        }
	        // 5.Order fields
	        order.setTotalAmount(total);
	        order.setStatus(OrderStstus.CREATED);
	        order.setOrderDateTime(LocalDateTime.now());
	        
	        Payment payment = order.getPayment();
	        payment.setAmount(order.getTotalAmount());
	        payment.setOrder(order);
	        
	        // 6. Save
	        Order savedOrder = orderDao.placeOrder(order);
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Order placed successfully");
	        res.setData(savedOrder);
	        return new ResponseEntity<>(res, HttpStatus.OK);
	    }	
		
	    //////////////////////////////////////
	    
	    //Get all Order
	    public ResponseEntity<ResponseStructure<List<Order>>> getAll(){
	    	ResponseStructure<List<Order>> res=new ResponseStructure<List<Order>>();
	    	res.setStatusCode(HttpStatus.OK.value());
	    	res.setMessage("all data fetched");
	    	res.setData(orderDao.getAll());
	    	
	    	return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.OK);
	    }
	    
	    // Get OrderById
	    public ResponseEntity<ResponseStructure<Order>> getOrderById(@PathVariable Integer orderId){
	    	ResponseStructure<Order> res=new ResponseStructure<Order>();
	    	Optional<Order> opt=orderDao.getOrderById(orderId);
	    	if(opt.isPresent()) {
	    		res.setStatusCode(HttpStatus.OK.value());
	    		res.setMessage("data fetched by ID");
	    		res.setData(opt.get());
	    		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.OK);
	    	}else
	    		throw new IdNotFoundException("Id Not found or not exist");
	    }
	    
	    //Get Order By customer
	    public ResponseEntity<ResponseStructure<List<Order>>> getOrderByCustomer(Integer customerId){
	    	ResponseStructure<List<Order>> res=new  ResponseStructure<List<Order>>();
	    	List<Order> list=orderDao.getOrderByCustomer(customerId);
	    	if(list.isEmpty()) {
	    		res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    		res.setMessage("customer id not exist in order details");
	    		throw new IdNotFoundException("id are not exist");
	    	}
	    	res.setStatusCode(HttpStatus.OK.value());
	    	res.setMessage("data fetched from the customer");
	    	res.setData(list);
	    	return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.OK);
	    }
	    
	    //Update Status
	    public ResponseEntity<ResponseStructure<Order>> updateStatus(Integer orderId,OrderStstus newStatus){
	    	ResponseStructure<Order> res=new ResponseStructure<Order>();
	    	Optional<Order> opt=orderDao.getOrderById(orderId);
	    	
	    	if(opt.isEmpty()) {
	    		res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    		res.setMessage("order not found");
	    		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.NOT_FOUND);
	    	}
	    	
	    	//if Order is already delivered you can not change/Update
	    	Order order=opt.get();
	    	
	    	if(order.getStatus()==OrderStstus.DELIVERED) {
	    		res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	    		res.setMessage("order are delivered you can not change it");
	    		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.BAD_REQUEST);
	    	}
	    	
	    	// Order can not cancel after preparing 
	    	if(newStatus==OrderStstus.CANCELLED || order.getStatus()==OrderStstus.PREPARING) {
	    		res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	    		res.setMessage("you can not cancel after order preparing");
	    		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.BAD_REQUEST);
	    	}
	    	
	    	//save/update
	    	order.setStatus(newStatus);
	    	res.setStatusCode(HttpStatus.OK.value());
	    	res.setMessage("updated successful");
	    	res.setData(orderDao.updateStatus(order));
	    	
	    	return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.OK);
	    }
	    
	    
	    //cancel Order
	    public ResponseEntity<ResponseStructure<Order>> cancleOrder(Integer orderId){
	    	ResponseStructure<Order> res=new ResponseStructure<Order>();
	    	
	    	Optional<Order> opt=orderDao.getOrderById(orderId);
	    	if(opt.isEmpty()) {
	    		res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    		res.setMessage("Order ID not found");
	    		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.NOT_FOUND);
	    	}
	    	//cannot be cancel after preparing
	    	Order order=opt.get();
	    	if(order.getStatus()==OrderStstus.PREPARING ||
	    		order.getStatus()==OrderStstus.OUT_FOR_DELIVERY ||
	    		order.getStatus()==OrderStstus.DELIVERED) {
	    		res.setStatusCode(HttpStatus.BAD_REQUEST.value());
	    		res.setMessage("order can not be canceled before preparing");
	    		return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.BAD_REQUEST);
	    	}
	    	order.setStatus(OrderStstus.CANCELLED);
	    	res.setStatusCode(HttpStatus.OK.value());
	    	res.setMessage("order cancled");
	    	res.setData(orderDao.cancelOrder(order));
	    	return new ResponseEntity<ResponseStructure<Order>>(res,HttpStatus.OK);
	    }
	    
	    
	    //get order By status
	    public ResponseEntity<ResponseStructure<List<Order>>> getOrderByStatus(OrderStstus status){
	    	ResponseStructure<List<Order>> res=new ResponseStructure<List<Order>>();
	    	List<Order> order=orderDao.getOrderByStatus(status);
	    	
	    	if(order.isEmpty()) {
	    		res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    		res.setMessage("Given status not found");
	    		return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.NOT_FOUND);
	    	}
	    	
	    	res.setStatusCode(HttpStatus.OK.value());
	    	res.setMessage("status fetched");
	    	res.setData(order);
	    	return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.OK);
	    }
	    
	    //get TotalAmountBetween 
	   public ResponseEntity<ResponseStructure<List<Order>>> getByAmountRange(Double min,Double max){
	    	ResponseStructure<List<Order>> res=new ResponseStructure<List<Order>>();
	    	
	    	List<Order> list=orderDao.getTotalAmount(min, max);
	    	if(list.isEmpty()) {
	    		res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    		res.setMessage("the price between range not found");
	    		return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.NOT_FOUND);
	    	}
	    	
	    	res.setStatusCode(HttpStatus.OK.value());
	    	res.setMessage("data fetched");
	    	res.setData(list);
	    	
	    	return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.OK);
	    }
	   
	   //Get Order Of Particular restaurant
	   public ResponseEntity<ResponseStructure<List<Order>>> getOrderByResturent(Integer resturentId){
		   ResponseStructure<List<Order>> res=new  ResponseStructure<List<Order>>();
		   
		   List<Order> list=orderDao.getOrderByRestaurant(resturentId);
		   
		   if(list.isEmpty()) {
			   res.setStatusCode(HttpStatus.NOT_FOUND.value());
			   res.setMessage("resturent not exist or fetched");
			   return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.NOT_FOUND);
		   }
		   
		   res.setStatusCode(HttpStatus.OK.value());
		   res.setMessage("resturent data fetched");
		   res.setData(list);
		   return new ResponseEntity<ResponseStructure<List<Order>>>(res,HttpStatus.OK);
				   
	   }
	   
	    
	    
	    
	    
	    
		
		
	}
	

