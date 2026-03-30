package et.edu.aau.fooddeliverysystem.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.util.List;

public class OrderRequestDTO {
    // allow omitting customerId when the user is authenticated; service will use principal email
    public Long customerId;

    @NotNull(message = "restaurantId is required")
    public Long restaurantId;

    @NotEmpty(message = "Order must contain at least one menu item")
    public List<Long> menuItemIds;

    @PositiveOrZero(message = "totalPrice must be zero or positive")
    public double totalPrice;

    public String status;

    public Long getCustomerId() {
        return this.customerId;
    }

    public Long getRestaurantId() {
        return this.restaurantId;
    }

    public List<Long> getMenuItemIds() {
        return this.menuItemIds;
    }

    public double getTotalPrice() {
        return this.totalPrice;
    }

    public String getStatus() {
        return this.status;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setRestaurantId(Long restaurantId) {
        this.restaurantId = restaurantId;
    }

    public void setMenuItemIds(List<Long> menuItemIds) {
        this.menuItemIds = menuItemIds;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}