package et.edu.aau.fooddeliverysystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class MenuItemDTO {
    @NotBlank
    public String name;

    @PositiveOrZero
    public double price;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
