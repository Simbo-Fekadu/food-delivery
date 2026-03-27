package et.edu.aau.fooddeliverysystem.service;

import et.edu.aau.fooddeliverysystem.dto.OrderRequestDTO;
import et.edu.aau.fooddeliverysystem.model.Customer;
import et.edu.aau.fooddeliverysystem.model.MenuItem;
import et.edu.aau.fooddeliverysystem.model.Order;
import et.edu.aau.fooddeliverysystem.repository.CustomerRepository;
import et.edu.aau.fooddeliverysystem.repository.MenuItemRepository;
import et.edu.aau.fooddeliverysystem.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final MenuItemRepository menuItemRepository;

    // Constructor Injection
    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        MenuItemRepository menuItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.menuItemRepository = menuItemRepository;
    }

    // ✅ PLACE ORDER
    public Order placeOrder(OrderRequestDTO dto) {

        // 1. Fetch Customer
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

//        // 2. Validate Address
//        if (customer.getAddress() == null) {
//            throw new RuntimeException("Customer must have an address");
//        }


        // 3. Fetch Menu Items
        List<MenuItem> items = menuItemRepository.findAllById(dto.getMenuItemIds());


        // 4. Validate Items
        if (items.isEmpty()) {
            throw new RuntimeException("Order must contain items");
        }


        // 5. Calculate Total Price
        double totalPrice = items.stream()
                .mapToDouble(MenuItem::getPrice)
                .sum();

        // 6. Create Order
        Order order = new Order();
        order.setCustomer(customer);
        order.setItems(items);
        order.setTotalPrice(totalPrice);
        order.setStatus("PENDING");

        // 7. Save Order
        return orderRepository.save(order);
    }

    // ✅ TRACK ORDER (Basic version)
    public String trackOrder(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return order.getStatus();
    }
}