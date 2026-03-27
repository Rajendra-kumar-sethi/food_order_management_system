package jsp.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.spring.entity.MenuItem;
import jsp.spring.repository.MenuItemRepository;

@Repository
public class MenuItemDao {
	@Autowired
	private MenuItemRepository menuItemRepository;
	
	//Add MenuItem
	public MenuItem addMenuItem(MenuItem menuitem) {
		return menuItemRepository.save(menuitem);
	}
	
	//get All restaurant
	public List<MenuItem> getAllMenuItem(){
		return menuItemRepository.findAll();
	}
	
	//get restaurant by ID
	public Optional<MenuItem> getMenuItemById(Integer itemId) {
		return menuItemRepository.findById(itemId);
	}
	
	//update restaurant
	public MenuItem updateMenuItem(MenuItem menuitem) {
		return menuItemRepository.save(menuitem);
	}
	
	//delete MenuItem
//	public void deleteMenuItem(Integer itemId) {
//		return menuItemRepository.delete(itemId);
//	}
	
	//Get item by Name
	public List<MenuItem> getByName(String itemName){
		return menuItemRepository.findByItemName(itemName);
	}
	
	//get item graterThen Value
	public List<MenuItem> getGraterValue(double price){	
		return menuItemRepository.findByprice(price);
	}
	
}
