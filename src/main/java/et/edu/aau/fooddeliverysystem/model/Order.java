package et.edu.aau.fooddeliverysystem.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="orders")
public class Order {
    @Id
    @GeneratedValue
    private Long id;
    private String status;
    @ManyToMany
    private List<MenuItem> items;

    @ManyToOne
    private Customer customer;
    private double TotalPrice;


}
