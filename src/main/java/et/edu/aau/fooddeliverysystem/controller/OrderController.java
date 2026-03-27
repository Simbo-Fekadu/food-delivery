package et.edu.aau.fooddeliverysystem.controller;


import et.edu.aau.fooddeliverysystem.dto.OrderRequestDTO;
import et.edu.aau.fooddeliverysystem.model.*;
import et.edu.aau.fooddeliverysystem.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }

    @PostMapping
    public Order placeOrder(@RequestBody OrderRequestDTO dto){
        return orderService.placeOrder(dto);
    }

    @GetMapping("/{id}")
    public String trackOrder(@PathVariable Long id){
        return orderService.trackOrder(id);
    }
}
