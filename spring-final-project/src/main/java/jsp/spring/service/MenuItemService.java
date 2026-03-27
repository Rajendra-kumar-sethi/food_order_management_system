package jsp.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.spring.dao.MenuItemDao;
import jsp.spring.dao.ResturentDao;
import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.MenuItem;
import jsp.spring.entity.Resturent;
import jsp.spring.exception.IdNotFoundException;
import jsp.spring.repository.MenuItemRepository;

@Service
public class MenuItemService {
	
	@Autowired
	private MenuItemRepository menuItemRepository;
	
	@Autowired
	private MenuItemDao menuItemDao;
	
	@Autowired
	private ResturentDao resturentDao;
	
	//1.Add MenuItem
	public ResponseEntity<ResponseStructure<MenuItem>> addMenuItem(MenuItem item){
		ResponseStructure<MenuItem> res=new ResponseStructure<MenuItem>();
		
		//1.1->Price Logic
//		if(item.getPrice() == null){
//		    res.setStatusCode(400);
//		    res.setMessage("Price is required");
//		    return new ResponseEntity<>(res,HttpStatus.BAD_REQUEST);
//		}
//		Wrapper classes (Double) null ho sakte hain
//		primitive (double) null nahi hota
//		null pe comparison karoge → crash
		if(item.getPrice()<0) {
			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
			res.setMessage("price can not be lessthen 0 Or negetive");
			return new ResponseEntity<ResponseStructure<MenuItem>>(res,HttpStatus.BAD_REQUEST);
		}
		
		if(item.getRestaurant() == null || item.getRestaurant().getResturentId() == null){
		    res.setStatusCode(400);
		    res.setMessage("Restaurant is required");
		    return new ResponseEntity<>(res,HttpStatus.BAD_REQUEST);
		}
		
		//1.2->If restaurant is present then save ?
		Integer resid=item.getRestaurant().getResturentId();
		Optional<Resturent> opt=resturentDao.getById(resid);
		if(opt.isEmpty()) {
			res.setStatusCode(HttpStatus.BAD_REQUEST.value());
			res.setMessage("resturent not found");
			return new ResponseEntity<ResponseStructure<MenuItem>>(res,HttpStatus.BAD_REQUEST);
		}
		//1.3-> save data
		item.setRestaurant(opt.get());
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("data inserted");
		res.setData(menuItemDao.addMenuItem(item));
		return new ResponseEntity<ResponseStructure<MenuItem>>(res,HttpStatus.OK);
	}
	
	//2.get All MenuItem data
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getAllMenuItem(){
		ResponseStructure<List<MenuItem>> res=new ResponseStructure<List<MenuItem>>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("all data fetched");
		res.setData(menuItemDao.getAllMenuItem());
		
		return new ResponseEntity<ResponseStructure<List<MenuItem>>>(res,HttpStatus.OK);
	}
	
	//3. get MenuItem ByID
	public ResponseEntity<ResponseStructure<Optional<MenuItem>>> getMenuItemById(Integer itemId){
		ResponseStructure<Optional<MenuItem>> res=new ResponseStructure<Optional<MenuItem>>();
		Optional<MenuItem> opt=menuItemDao.getMenuItemById(itemId);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("data fetched by ID");
			res.setData(opt);
			return new ResponseEntity<ResponseStructure<Optional<MenuItem>>>(res,HttpStatus.OK);
		}else
			throw new IdNotFoundException("id is not exist");
	}
	
	//4.update Price
	public ResponseEntity<ResponseStructure<String>> updateItem(MenuItem menuItem){
		ResponseStructure<String> res =new ResponseStructure<String>();
		if(menuItem.getItemId()==null) {
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
			res.setMessage("id is not exist");
			res.setData("failure");
			return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.NOT_FOUND);
		}
		
		Optional<MenuItem> opt=menuItemDao.getMenuItemById(menuItem.getItemId());
		if(opt.isPresent()) {
			menuItemDao.addMenuItem(menuItem);
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("data updated");
			res.setData("data update success");
			return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("Data update unsuccess");
		}
	}
	
	//delete MenuItem
	public ResponseEntity<ResponseStructure<String>> deleteMenuItem(Integer itemId){
		ResponseStructure<String> res=new ResponseStructure<String>();
		Optional<MenuItem> opt=menuItemDao.getMenuItemById(itemId);
		if(opt.isPresent()) {
			menuItemRepository.delete(opt.get());
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("deleted successfully completed");
			res.setData("success");
			return new ResponseEntity<ResponseStructure<String>>(res,HttpStatus.OK);
		}else
			throw new IdNotFoundException("deleted not completed id is not found");
	}
	
	//find By ItemName
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getByName(String itemName){
		ResponseStructure<List<MenuItem>> res=new ResponseStructure<List<MenuItem>>();
		List<MenuItem> menuItems=menuItemDao.getByName(itemName);
		if(!menuItems.isEmpty()) {
			res.setStatusCode(HttpStatus.FOUND.value());
			res.setMessage("data fetched by itemName");
			res.setData(menuItems);
			return new ResponseEntity<ResponseStructure<List<MenuItem>>>(res,HttpStatus.FOUND);
		}else
			throw new IdNotFoundException("name is not exist");
	}
	
	//get Item graterThen value
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getGraterValue(double price){
		ResponseStructure<MenuItem> res=new ResponseStructure<MenuItem>();
		return null;
	}
	
	
	
	
	
	
}
