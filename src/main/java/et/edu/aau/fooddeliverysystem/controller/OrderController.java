package et.edu.aau.fooddeliverysystem.controller;

import et.edu.aau.fooddeliverysystem.dto.OrderRequestDTO;
import et.edu.aau.fooddeliverysystem.dto.OrderResponseDTO;
import et.edu.aau.fooddeliverysystem.service.OrderService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.security.Principal;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;



    // CREATE ORDER
    @PostMapping
    public OrderResponseDTO placeOrder(@RequestBody @Valid OrderRequestDTO dto, Principal principal) {
        return orderService.createOrder(dto, principal != null ? principal.getName() : null);
    }




    // GET ALL ORDERS
    @GetMapping
    public List<OrderResponseDTO> getAllOrders() {
        return orderService.getAllOrders();
    }



    // TRACK ORDER BY ID
    @GetMapping("/{id}")
    public OrderResponseDTO trackOrder(@PathVariable Long id) {
        return orderService.trackOrder(id);
    }
}