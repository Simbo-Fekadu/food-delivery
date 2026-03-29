package et.edu.aau.fooddeliverysystem.repository;

import et.edu.aau.fooddeliverysystem.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
	Optional<Customer> findByEmail(String email);
}
