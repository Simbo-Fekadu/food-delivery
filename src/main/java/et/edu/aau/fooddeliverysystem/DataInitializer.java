package et.edu.aau.fooddeliverysystem;
import et.edu.aau.fooddeliverysystem.model.*;
import et.edu.aau.fooddeliverysystem.repository.CustomerRepository;
import et.edu.aau.fooddeliverysystem.repository.OrderRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;

    public DataInitializer(CustomerRepository customerRepository,OrderRepository orderRepository){
        this.customerRepository=customerRepository;
        this.orderRepository=orderRepository;
    }
    @PostConstruct
    public void init() {
        Customer customer = new Customer();
        customer.setName("Test User");
        customer.setEmail("test@email.com");
        customer.setPassword("1234");
        customer = customerRepository.save(customer);

        Order order= new Order();
        order.setCustomer(customer);
        order.setStatus("PENDING");
        order.setTotalPrice(100.56);
        orderRepository.save(order);
    }}