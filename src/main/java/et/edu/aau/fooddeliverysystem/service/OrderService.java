package et.edu.aau.fooddeliverysystem.service;

import et.edu.aau.fooddeliverysystem.repository.CustomerRepository;
import et.edu.aau.fooddeliverysystem.repository.MenuItemRepository;
import et.edu.aau.fooddeliverysystem.repository.OrderRepository;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final MenuItemRepository menuItemRepository;


    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.menuItemRepository = menuItemRepository;
    }
}
