package jsp.spring.service;

import java.net.http.HttpClient;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.spring.dao.MenuItemDao;
import jsp.spring.dao.OrderItemDao;
import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.MenuItem;
import jsp.spring.entity.OrderItem;

@Service
public class OrderItemService {
	@Autowired
	private OrderItemDao orderItemDao;
	
	@Autowired
	private MenuItemDao manuItemDao;
	
	//Add item to existing order
	public ResponseEntity<ResponseStructure<OrderItem>> saveOrder(OrderItem item){
		ResponseStructure<OrderItem> res=new ResponseStructure<OrderItem>();
		
		//if quantity is less then one Then
		if(item.getQuantity()==null || item.getQuantity()<1) {
			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
			res.setMessage("quantity must be grater then 1");
			return new ResponseEntity<ResponseStructure<OrderItem>>(res,HttpStatus.BAD_REQUEST);
		}
		//Save and fetch order-menu item
		MenuItem menu=manuItemDao.getMenuItemById(item.getMenuItem().getItemId()).get();
		
		Double subT=item.getQuantity()*menu.getPrice();
		item.setSubTotal(subT);
		
		item.setMenuItem(menu);
		
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("data add successfully");
		res.setData(orderItemDao.saveOrderItem(item));
		return new ResponseEntity<ResponseStructure<OrderItem>>(res,HttpStatus.OK);
	}
	
	//Update item quantity
	public ResponseEntity<ResponseStructure<OrderItem>> updateItem(Integer orderItemId,Integer quantity){
		ResponseStructure<OrderItem> res=new ResponseStructure<OrderItem>();
		Optional<OrderItem> opt=orderItemDao.getById(orderItemId);
		//checking for item ID
		if(opt.isEmpty()) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("item ID not found");
			return new ResponseEntity<ResponseStructure<OrderItem>>(res,HttpStatus.NOT_FOUND);
		}
		//checking for quantity
		if(quantity<1) {
			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
			res.setMessage("quantity must be grater then 1");
			return new ResponseEntity<ResponseStructure<OrderItem>>(res,HttpStatus.BAD_GATEWAY);
		}
		OrderItem item=opt.get();
		Double subT=quantity*item.getMenuItem().getPrice();
		
		item.setQuantity(quantity);
		item.setSubTotal(subT);
		
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Update successfully");
		res.setData(orderItemDao.saveOrderItem(item));
		return new ResponseEntity<ResponseStructure<OrderItem>> (res,HttpStatus.OK);
	}
	
	//remove item from order item
	public ResponseEntity<ResponseStructure<String>> removeOrderItem(Integer orderItemId){
		ResponseStructure<String> res=new ResponseStructure<String>();
		Optional<OrderItem> opt=orderItemDao.getById(orderItemId);
		if(opt.isEmpty()) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("id not found");
			return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.NOT_FOUND);
		}
		
		orderItemDao.deleteItem(opt.get());
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("item deleted successfully");
		res.setData("deleted");
		return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.OK); 
	}
	
	//Get orderItem of an Order
	public ResponseEntity<ResponseStructure<List<OrderItem>>> getOrderById(Integer OrderId){
		ResponseStructure<List<OrderItem>> res=new ResponseStructure<List<OrderItem>>();
		List<OrderItem> list=orderItemDao.getByOrderId(OrderId);
		if(list.isEmpty()) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("id not found in order");
			return new ResponseEntity<ResponseStructure<List<OrderItem>>>(res,HttpStatus.NOT_FOUND);
		}
		
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("dtaa fetched");
		res.setData(list);
		return new ResponseEntity<ResponseStructure<List<OrderItem>>>(res,HttpStatus.OK);
		
	}
	
	
	
	
	
	
	
}
