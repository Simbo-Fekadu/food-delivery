package et.edu.aau.fooddeliverysystem.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressDTO {
    @NotBlank(message = "street is required")
    public String street;

    @NotBlank(message = "city is required")
    public String city;

    @NotBlank(message = "subCity is required")
    public String subCity;

    @NotBlank(message = "phoneNumber is required")
    public String phoneNumber;

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getSubCity() { return subCity; }
    public void setSubCity(String subCity) { this.subCity = subCity; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
}
