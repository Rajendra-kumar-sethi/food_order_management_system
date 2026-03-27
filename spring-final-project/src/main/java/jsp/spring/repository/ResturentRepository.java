package jsp.spring.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.spring.entity.Resturent;

public interface ResturentRepository extends JpaRepository<Resturent, Integer>{
		//get restaurant byLoc
	List<Resturent> findBylocation(String location);
	
	//get By Restaurant name
	List<Resturent> findByresturentName(String resturentName);
}
