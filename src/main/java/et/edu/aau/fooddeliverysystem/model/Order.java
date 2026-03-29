package et.edu.aau.fooddeliverysystem.model;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "orders") // avoid SQL keyword conflict
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String status;

    // Many Orders → One Customer
    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    // Many Orders -> One Restaurant
    @ManyToOne
    @JoinColumn(name="restaurant_id")
    private Restaurant restaurant;
    // Many-to-Many: Orders ↔ MenuItems
    @ManyToMany
    @JoinTable(
            name = "order_items",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "menu_item_id")
    )
    private List<MenuItem> items;

    private double totalPrice;

    // ===== GETTERS =====

    public Long getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    // ===== SETTERS =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

}