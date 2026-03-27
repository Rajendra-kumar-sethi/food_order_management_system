package jsp.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.spring.entity.OrderItem;
import jsp.spring.repository.OrderItemRepository;

@Repository
public class OrderItemDao  {
	@Autowired
	private OrderItemRepository orderItemRepository;
	
	//Add item to Existing order
	public OrderItem saveOrderItem(OrderItem item) {
		return orderItemRepository.save(item);
	}
	
	public Optional<OrderItem> getById(Integer orderItemId) {
		return orderItemRepository.findById(orderItemId);
	}
	
	public void deleteItem(OrderItem item) {
		 orderItemRepository.delete(item);
	}
	
	public List<OrderItem> getByOrderId(Integer orderId){
		return orderItemRepository.findByOrderOrderId(orderId);
	}
}
