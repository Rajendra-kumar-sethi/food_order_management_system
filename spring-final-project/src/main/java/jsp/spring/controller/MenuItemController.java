package jsp.spring.controller;

import java.util.List;
import java.util.Optional;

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
import jsp.spring.entity.MenuItem;
import jsp.spring.service.MenuItemService;

@RestController
public class MenuItemController {

	@Autowired
	private MenuItemService menuItemService;
	
	//add MenuItem
	@PostMapping("/menu")
	public ResponseEntity<ResponseStructure<MenuItem>> addMenuItem(@RequestBody MenuItem item){
		return menuItemService.addMenuItem(item);
			 /*{
  "itemName": "Burger",
  "price": 150,
  "avaliable": true,
  "restaurant": {
    "resturentId": 1
  } */
	}
	
	//get all by MenuItem
	@GetMapping("/menuitem")
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getAll(){
		return menuItemService.getAllMenuItem();
	}
	
	//get data by MenuItem ID
	@GetMapping("/menuitem/{itemId}")
	public ResponseEntity<ResponseStructure<Optional<MenuItem>>> getById(@PathVariable Integer itemId){
		return menuItemService.getMenuItemById(itemId);
	}
	
	//update restaurant price
	@PutMapping("/menuitem")
	public ResponseEntity<ResponseStructure<String>> updateItem(@RequestBody MenuItem menuItem){
		return menuItemService.updateItem(menuItem);
	}
	
	//delete Menu
	@DeleteMapping("/menuitem/{itemId}")
	public ResponseEntity<ResponseStructure<String>> deleteMenuItem(@PathVariable Integer itemId){
		return menuItemService.deleteMenuItem(itemId);
	}
	
	//find by ItemName
	@GetMapping("/manuitem/name/{itemName}")
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getByName(@PathVariable String itemName){
		return menuItemService.getByName(itemName);
	}
	
	
	
	
	
}
