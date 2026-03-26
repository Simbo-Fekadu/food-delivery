package et.edu.aau.fooddeliverysystem.repository;

import et.edu.aau.fooddeliverysystem.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
