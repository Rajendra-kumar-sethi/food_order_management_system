package jsp.spring.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import jsp.spring.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer>{
	Optional<Customer> findByEmail(String email);

    Optional<Customer> findByContact(long contact);
}
