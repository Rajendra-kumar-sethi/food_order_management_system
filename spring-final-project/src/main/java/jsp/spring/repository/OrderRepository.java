package jsp.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.spring.entity.Order;
import jsp.spring.entity.OrderStstus;

public interface OrderRepository extends JpaRepository<Order, Integer>{
	//Get order by customer
	List<Order> findByCustomerCustomerId(Integer customerId);
	
	//get Order by status
	List<Order> findByStatus(OrderStstus status);
	
	
	//Get order between total amount range
	List<Order> findByTotalAmountBetween(Double min,Double max);
	
	//get order of particular restaurant
	List<Order> findByOrderItemsMenuItemRestaurantResturentId(Integer resturentId);
	
}
