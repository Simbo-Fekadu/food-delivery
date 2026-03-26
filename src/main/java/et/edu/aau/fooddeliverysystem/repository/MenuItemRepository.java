package et.edu.aau.fooddeliverysystem.repository;

import et.edu.aau.fooddeliverysystem.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuItemRepository extends JpaRepository<MenuItem,Long> {
}
