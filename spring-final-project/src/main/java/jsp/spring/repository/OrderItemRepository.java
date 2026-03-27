package jsp.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.spring.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{
	
	//Get Order Item of an Order
	List<OrderItem> findByOrderOrderId(Integer orderId);
}
