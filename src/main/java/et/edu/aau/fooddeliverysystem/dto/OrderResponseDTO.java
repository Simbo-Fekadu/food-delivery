package et.edu.aau.fooddeliverysystem.dto;

import java.util.List;

public class OrderResponseDTO {
    public Long id;
    public String status;
    public double totalPrice;

    public Long customerId;
    public Long restaurantId;
    public List<Long> itemIds;
    public String trackingUrl;
}
