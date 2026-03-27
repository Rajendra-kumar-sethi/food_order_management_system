package jsp.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.OrderItem;
import jsp.spring.service.OrderItemService;
import jsp.spring.service.OrderService;

@RestController
public class OrderItemController {
	@Autowired
	private OrderItemService orderItemService;
	
	//add item to existing order
	@PostMapping("/orderitem")
	public ResponseEntity<ResponseStructure<OrderItem>> saveOrderItem(@RequestBody OrderItem item){
		return orderItemService.saveOrder(item);
		/*
		 "quantity":2,
		      "menuItem":{
		 	     "itemId":1
		 	   },
		 	 "order":{
		 	      "orderId":1
		 	 }
		 }
		 */
	}
	
	//update item quantity
	@PutMapping("/orderitem/quantity/{orderItemId}/{quantity}")
	public ResponseEntity<ResponseStructure<OrderItem>> updateQuantity(@PathVariable Integer orderItemId,@PathVariable Integer quantity){
		return orderItemService.updateItem(orderItemId, quantity);
	}
	
	//remove item from order
	@DeleteMapping("/orderitem/{orderItemId}")
	public ResponseEntity<ResponseStructure<String>> deleteItem(@PathVariable Integer orderItemId){
		return orderItemService.removeOrderItem(orderItemId);
	}
	
	//Get Order Item of an order
	@GetMapping("orderitem/order/{orderId}")
	public ResponseEntity<ResponseStructure<List<OrderItem>>> getOrderById(@PathVariable Integer orderId){
		return orderItemService.getOrderById(orderId);
	}
	
}
	

	
		 
	
