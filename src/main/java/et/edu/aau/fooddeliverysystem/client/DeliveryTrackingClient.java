package et.edu.aau.fooddeliverysystem.client;

import org.springframework.stereotype.Component;

@Component
public class DeliveryTrackingClient {
    /**
     * Return a tracking URL for the given order id. This is a placeholder implementation
     * showing how to call an external delivery tracking API. Replace with real API call.
     */
    public String getTrackingUrl(Long orderId) {
        // Placeholder: in a real implementation call the external API and parse response
        return "https://tracking.example.com/orders/" + orderId;
    }
}
