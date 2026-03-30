package et.edu.aau.fooddeliverysystem;
import et.edu.aau.fooddeliverysystem.model.*;
import et.edu.aau.fooddeliverysystem.repository.CustomerRepository;
import et.edu.aau.fooddeliverysystem.repository.MenuItemRepository;
import et.edu.aau.fooddeliverysystem.repository.OrderRepository;
import et.edu.aau.fooddeliverysystem.repository.RestaurantRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final CustomerRepository customerRepository;
    private final OrderRepository orderRepository;
    private final MenuItemRepository menuItemRepository;
    private final RestaurantRepository restaurantRepository;

    public DataInitializer(CustomerRepository customerRepository, OrderRepository orderRepository, MenuItemRepository menuItemRepository,RestaurantRepository restaurantRepository){
        this.customerRepository=customerRepository;
        this.orderRepository=orderRepository;
        this.menuItemRepository = menuItemRepository;
        this.restaurantRepository=restaurantRepository;
    }
    @PostConstruct
    public void init() {
        // Address
        Address address=new Address();
        address.setCity("Addis Ababa");
        address.setSubCity("Bole");
        address.setStreet("Airport road");
        address.setPhoneNumber("0911672112");

        // Customer -- create demo user only if not present
        if (customerRepository.findByEmail("john@email.com").isEmpty()) {
            Customer newCustomer = new Customer();
            newCustomer.setName("John Doe");
            newCustomer.setEmail("john@email.com");
            // encode demo password using BCrypt for the sample user
            newCustomer.setPassword(new org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder().encode("123456"));
            customerRepository.save(newCustomer);
        }

        // fetch the customer we just ensured exists
        Customer customer = customerRepository.findByEmail("john@email.com").orElseThrow();

        //Restaurant (create before orders so seeded orders reference it)
        Restaurant restaurant=new Restaurant();
        restaurant.setName("Kaldis Coffee");
        restaurant.setAddress(address);
        restaurant.setDescription("Best coffee you'd ever get");
        restaurantRepository.save(restaurant);

        // Order (assign restaurant to seeded order)
        Order order= new Order();
        order.setCustomer(customer);
        order.setRestaurant(restaurant);
        order.setStatus("PENDING");
        order.setTotalPrice(100.56);
        orderRepository.save(order);

        // Menu Items
        MenuItem item1=new MenuItem();
        item1.setName("Black coffee");
        item1.setPrice(50.5);
        item1.setRestaurant(restaurant);
        menuItemRepository.save(item1);

        MenuItem item2 = new MenuItem();
        item2.setName("Fries");
        item2.setPrice(2.0);
        item2.setRestaurant(restaurant);
        menuItemRepository.save(item2);
    }}