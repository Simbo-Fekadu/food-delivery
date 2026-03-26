package et.edu.aau.fooddeliverysystem.repository;

import et.edu.aau.fooddeliverysystem.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
}
