package jsp.spring.repository;

import jsp.spring.entity.MenuItem;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer>{
		//find price grater then
	List<MenuItem> findByprice(double price);
	
	//find by name
	List<MenuItem> findByItemName(String itemName);
}
