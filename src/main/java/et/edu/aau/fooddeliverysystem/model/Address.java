package et.edu.aau.fooddeliverysystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String subCity;
    private String street;
    private String phoneNumber;

    public Long getId() {
        return this.id;
    }

    public String getCity() {
        return this.city;
    }

    public String getSubCity() {
        return this.subCity;
    }

    public String getStreet() {
        return this.street;
    }

    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setSubCity(String subCity) {
        this.subCity = subCity;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
