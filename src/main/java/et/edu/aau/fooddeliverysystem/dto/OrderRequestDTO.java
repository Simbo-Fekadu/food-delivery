package et.edu.aau.fooddeliverysystem.dto;

import java.util.List;

public class OrderRequestDTO {

    private Long customerId;
    private List<Long> menuItemIds;

    // Getter for customerId
    public Long getCustomerId() {
        return customerId;
    }

    // Setter for customerId
    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    // Getter for menuItemIds
    public List<Long> getMenuItemIds() {
        return menuItemIds;
    }

    // Setter for menuItemIds
    public void setMenuItemIds(List<Long> menuItemIds) {
        this.menuItemIds = menuItemIds;
    }
}