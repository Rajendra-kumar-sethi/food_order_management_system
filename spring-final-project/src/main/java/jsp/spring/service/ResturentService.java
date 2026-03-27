package jsp.spring.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import jsp.spring.dao.ResturentDao;
import jsp.spring.dto.ResponseStructure;
import jsp.spring.entity.MenuItem;
import jsp.spring.entity.Resturent;
import jsp.spring.exception.IdNotFoundException;

@Service
public class ResturentService {
	@Autowired
	private ResturentDao resturentDao;
	
	//add restaurant
	public ResponseEntity<ResponseStructure<Resturent>> addRes(Resturent resturent){
		ResponseStructure<Resturent> res=new ResponseStructure<Resturent>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("data inserted");
		res.setData(resturentDao.addRes(resturent));
		return new ResponseEntity<ResponseStructure<Resturent>>(res,HttpStatus.OK);
	}
	
	//Get all Restaurant
	public ResponseEntity<ResponseStructure<List<Resturent>>> getAll(){
		ResponseStructure<List<Resturent>> res=new ResponseStructure<List<Resturent>>();
		res.setStatusCode(HttpStatus.FOUND.value());
		res.setMessage("all data fetched");
		res.setData(resturentDao.getAll());
		return new ResponseEntity<ResponseStructure<List<Resturent>>>(res,HttpStatus.OK);
	}
	
	//get restaurant byId
	public ResponseEntity<ResponseStructure<Resturent>> getById(Integer id){
		ResponseStructure<Resturent> res=new ResponseStructure<Resturent>();
		Optional<Resturent> opt=resturentDao.getById(id);
		if(opt.isPresent()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("dtaa fetched byID");
			res.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Resturent>>(res,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("id not found or not exist");
		}
	}
	
//	//Update Restaurant
//	public ResponseEntity<ResponseStructure<Resturent>> updateRes(Resturent resturent){
//		ResponseStructure<Resturent> res=new ResponseStructure<Resturent>();
//		Optional<Resturent> opt=resturentDao.getById(null)
//	}
	
	//delete 
	
	
	
	//get by Location
	public ResponseEntity<ResponseStructure<List<Resturent>>> getByLoc(String location){
		ResponseStructure<List<Resturent>> res=new ResponseStructure<List<Resturent>>();
		List<Resturent> resturents=resturentDao.getByLoc(location);
		if(!resturents.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("location found");
			res.setData(resturents);
			return new ResponseEntity<ResponseStructure<List<Resturent>>>(res,HttpStatus.OK);
		}else {
			throw new IdNotFoundException("location not found");
		}
	}
	
	//get ByResturentName
	public ResponseEntity<ResponseStructure<List<Resturent>>> getByResturentName(String resturentName){
		ResponseStructure<List<Resturent>> res=new ResponseStructure<List<Resturent>>();
		List<Resturent> resturent=resturentDao.getByResturentName(resturentName);
		if(!resturent.isEmpty()) {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("resturent fetched by name");
			res.setData(resturent);
			return new ResponseEntity<ResponseStructure<List<Resturent>>>(res,HttpStatus.OK);
			}else {
				throw new IdNotFoundException("resturent name doesnot exist");
			}
	}
	
	//get menuItem of restaurant
	public ResponseEntity<ResponseStructure<List<MenuItem>>> getMenuItems(Integer resturentId){
	    ResponseStructure<List<MenuItem>> res = new ResponseStructure<>();
	    Optional<Resturent> opt = resturentDao.getResturentById(resturentId);
	    if(opt.isPresent()){
	        List<MenuItem> items = opt.get().getMenuItems();
	        res.setStatusCode(HttpStatus.OK.value());
	        res.setMessage("Menu items fetched");
	        res.setData(items);
	        return new ResponseEntity<>(res,HttpStatus.OK);
	    }else
	    res.setStatusCode(HttpStatus.NOT_FOUND.value());
	    res.setMessage("Restaurant not found");
	    res.setData(null);
	    return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
	}
	
	
	
}
