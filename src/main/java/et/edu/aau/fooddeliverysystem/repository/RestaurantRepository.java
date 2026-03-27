package et.edu.aau.fooddeliverysystem.repository;

import et.edu.aau.fooddeliverysystem.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepository extends JpaRepository<Restaurant,Long> {
}
