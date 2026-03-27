package jsp.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.spring.entity.Order;
import jsp.spring.entity.OrderStstus;
import jsp.spring.repository.OrderRepository;

@Repository
public class OrderDao {
	@Autowired
	private OrderRepository orderRepository;
	
	
	//place order
	public Order placeOrder(Order order) {
		return orderRepository.save(order);
	}
	
	//Get all order
	public List<Order> getAll(){
		return orderRepository.findAll();
	}
	
	//Get ByID
	public Optional<Order> getOrderById(Integer orderId){
		return orderRepository.findById(orderId);
	}
	
	//Get Order of customer 
	public List<Order> getOrderByCustomer(Integer customerId){
		return orderRepository.findByCustomerCustomerId(customerId);
	}
	
	//Update status
	public Order updateStatus(Order order){
		return orderRepository.save(order);
	}
	
	//cancel order
	public Order cancelOrder(Order order) {
		return orderRepository.save(order);
		}
	
	//Get order BYStatus
	public List<Order> getOrderByStatus(OrderStstus status){
		return orderRepository.findByStatus(status);
	}
	
	//Get order between totalAmountRange
	public List<Order> getTotalAmount(Double min,Double max){
		return orderRepository.findByTotalAmountBetween(min, max);
	}
	
	//get order of particular restaurant
	public List<Order> getOrderByRestaurant(Integer resturentId){
		return orderRepository.findByOrderItemsMenuItemRestaurantResturentId(resturentId);
				
	}
	
	
}
