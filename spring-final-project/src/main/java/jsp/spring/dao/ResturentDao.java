package jsp.spring.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import jsp.spring.entity.Resturent;
import jsp.spring.repository.ResturentRepository;

@Repository
public class ResturentDao {
	@Autowired
	private ResturentRepository resturentRepository;
	
	//add restaurant
	public Resturent addRes(Resturent res) {
		return resturentRepository.save(res);
	}
	
	//get all restaurant
	public List<Resturent> getAll(){
		return resturentRepository.findAll();
	}
	
	//get restaurant byId
	public Optional<Resturent> getById(Integer id) {
		return resturentRepository.findById(id);
	}
	
//	//Update
//	public Resturent updateRes(Resturent resturent){
//		return resturentRepository.save(resturent);
//	}
	
	//delete
	
	
	//getBy restaurant byLocation
	public List<Resturent> getByLoc(String location){
		return resturentRepository.findBylocation(location);
	}
	
	//get By resturentName
	public List<Resturent> getByResturentName(String resturentName){
		return resturentRepository.findByresturentName(resturentName);
	}
	
	//get menuItem of restaurant
	public Optional<Resturent> getResturentById(Integer resturentId){
		return resturentRepository.findById(resturentId);
	}
}
