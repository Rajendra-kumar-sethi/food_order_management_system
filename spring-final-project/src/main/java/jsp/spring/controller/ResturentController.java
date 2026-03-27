package jsp.spring.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.MenuItem;
import jsp.spring.entity.Resturent;
import jsp.spring.service.ResturentService;

@RestController
public class ResturentController {
		@Autowired
		private ResturentService resturentService;
		
		//Add restaurant
		@PostMapping("/resturent")
		public ResponseEntity<ResponseStructure<Resturent>> addRes(@RequestBody Resturent resturent){
			return resturentService.addRes(resturent);
		}
		
		//Get all restaurant
		@GetMapping("/resturent")
		public ResponseEntity<ResponseStructure<List<Resturent>>> getAll(){
			return resturentService.getAll();
		}
		
		//get Restaurant byId
		@GetMapping("/resturent/{resturentId}")
		public ResponseEntity<ResponseStructure<Resturent>> getById(@PathVariable Integer resturentId)
		{
			return resturentService.getById(resturentId);
		}
		
		//get Restaurant byLocation
		@GetMapping("/resturent/location/{location}")
		public ResponseEntity<ResponseStructure<List<Resturent>>> getByLoc(@PathVariable String location){
			return resturentService.getByLoc(location);
		}
		
		//get restaurant by name
		@GetMapping("/resturent/name/{resturentName}")
		public ResponseEntity<ResponseStructure<List<Resturent>>> getByResturentName(@PathVariable String resturentName){
			return resturentService.getByResturentName(resturentName);
		}
		
		//get menuItem by restaurant
		@GetMapping("/resturent/menuitem/{resturentId}")
		public ResponseEntity<ResponseStructure<List<MenuItem>>> getMenu(@PathVariable Integer resturentId){
			return resturentService.getMenuItems(resturentId);
		}
		
		
}
