package et.edu.aau.fooddeliverysystem.controller;

import et.edu.aau.fooddeliverysystem.dto.MenuItemDTO;
import et.edu.aau.fooddeliverysystem.dto.RestaurantRequestDTO;
import et.edu.aau.fooddeliverysystem.model.MenuItem;
import et.edu.aau.fooddeliverysystem.model.Restaurant;
import et.edu.aau.fooddeliverysystem.repository.MenuItemRepository;
import et.edu.aau.fooddeliverysystem.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.net.URI;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @PostMapping
    public ResponseEntity<?> createRestaurant(@RequestBody @Valid RestaurantRequestDTO dto) {
        Restaurant r = new Restaurant();
        r.setName(dto.getName());
        r.setDescription(dto.getDescription());

        // map address
        et.edu.aau.fooddeliverysystem.model.Address a = new et.edu.aau.fooddeliverysystem.model.Address();
        a.setCity(dto.address.city);
        a.setStreet(dto.address.street);
        a.setSubCity(dto.address.subCity);
        a.setPhoneNumber(dto.address.phoneNumber);
        r.setAddress(a);

        Restaurant saved = restaurantRepository.save(r);

        return ResponseEntity.created(URI.create("/restaurants/" + saved.getId()))
                .body(java.util.Map.of("id", saved.getId()));
    }

    @PostMapping("/{id}/menu-items")
    public ResponseEntity<?> addMenuItem(@PathVariable Long id, @RequestBody @Valid MenuItemDTO dto) {
        Restaurant restaurant = restaurantRepository.findById(id).orElseThrow(() -> new et.edu.aau.fooddeliverysystem.exception.ResourceNotFoundException("Restaurant not found"));

        MenuItem m = new MenuItem();
        m.setName(dto.getName());
        m.setPrice(dto.getPrice());
        m.setRestaurant(restaurant);

        MenuItem saved = menuItemRepository.save(m);

        return ResponseEntity.status(201).body(java.util.Map.of("id", saved.getId()));
    }
}
