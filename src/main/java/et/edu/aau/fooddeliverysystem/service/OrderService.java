package et.edu.aau.fooddeliverysystem.service;

import et.edu.aau.fooddeliverysystem.model.*;
import et.edu.aau.fooddeliverysystem.repository.*;
import et.edu.aau.fooddeliverysystem.dto.OrderRequestDTO;
import et.edu.aau.fooddeliverysystem.dto.OrderResponseDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired(required = false)
    private et.edu.aau.fooddeliverysystem.client.DeliveryTrackingClient deliveryTrackingClient;

    // =========================
    // CREATE ORDER
    // =========================
    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO dto, String principalEmail) {

        // 1. Get Customer (prefer DTO id, fallback to authenticated principal email)
        Customer customer;
        if (dto.customerId != null) {
            customer = customerRepository.findById(dto.customerId)
                    .orElseThrow(() -> new et.edu.aau.fooddeliverysystem.exception.ResourceNotFoundException("Customer not found"));
        } else if (principalEmail != null) {
            customer = customerRepository.findByEmail(principalEmail)
                    .orElseThrow(() -> new et.edu.aau.fooddeliverysystem.exception.ResourceNotFoundException("Customer not found for authenticated user"));
        } else {
            throw new et.edu.aau.fooddeliverysystem.exception.BadRequestException("Customer must be specified or authenticated");
        }

        // 2. Get Restaurant
        Restaurant restaurant = restaurantRepository.findById(dto.restaurantId)
                .orElseThrow(() -> new et.edu.aau.fooddeliverysystem.exception.ResourceNotFoundException("Restaurant not found"));

        // 3. Get Menu Items
        List<MenuItem> items = menuItemRepository.findAllById(dto.menuItemIds);

        if (items.isEmpty()) {
            throw new et.edu.aau.fooddeliverysystem.exception.BadRequestException("Order must contain at least one item");
        }

        // 4. Create Order
        Order order = new Order();
        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.setItems(items);
        order.setStatus(dto.status != null ? dto.status : "PENDING");
        order.setTotalPrice(dto.totalPrice);

        // 5. Save
        Order savedOrder = orderRepository.save(order);

        // 6. Return DTO
        return mapToDTO(savedOrder);
    }

    // =========================
    // GET ALL ORDERS
    // =========================
    public List<OrderResponseDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .toList();
    }

    // =========================
    // TRACK ORDER BY ID
    // =========================
    public OrderResponseDTO trackOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new et.edu.aau.fooddeliverysystem.exception.ResourceNotFoundException("Order not found"));

        OrderResponseDTO dto = mapToDTO(order);
        // Call external delivery tracking API (best-effort)
        try {
            String trackingUrl = deliveryTrackingClient.getTrackingUrl(id);
            dto.trackingUrl = trackingUrl;
        } catch (Exception ex) {
            // don't break tracking; just omit trackingUrl
        }

        return dto;
    }

    // =========================
    // MAP ENTITY → DTO
    // =========================
    private OrderResponseDTO mapToDTO(Order order) {

        OrderResponseDTO dto = new OrderResponseDTO();

        dto.id = order.getId();
        dto.status = order.getStatus();
        dto.totalPrice = order.getTotalPrice();

        dto.customerId = order.getCustomer() != null ? order.getCustomer().getId() : null;
        dto.restaurantId = order.getRestaurant() != null ? order.getRestaurant().getId() : null;

        dto.itemIds = order.getItems()
                .stream()
                .map(MenuItem::getId)
                .toList();

        dto.trackingUrl = null;

        return dto;
    }
}