package et.edu.aau.fooddeliverysystem.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

@Component
public class DeliveryTrackingClient {

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final String baseUrl;

    public DeliveryTrackingClient(@Value("${delivery.tracking.base-url}") String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /**
     * Call external tracking service to obtain a tracking URL. Fallback to a predictable URL on error.
     */
    public String getTrackingUrl(Long orderId) {
        try {
            String uri = baseUrl + "/orders/" + orderId + "/track";
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(uri))
                    .GET()
                    .header("Accept", "application/json")
                    .build();

            HttpResponse<String> resp = httpClient.send(req, HttpResponse.BodyHandlers.ofString());
            if (resp.statusCode() >= 200 && resp.statusCode() < 300) {
                String body = resp.body();
                // naive JSON extract: look for "url":"..."
                int idx = body.indexOf("\"url\"");
                if (idx != -1) {
                    int colon = body.indexOf(':', idx);
                    int firstQuote = body.indexOf('"', colon + 1);
                    int secondQuote = body.indexOf('"', firstQuote + 1);
                    if (firstQuote != -1 && secondQuote != -1) {
                        return body.substring(firstQuote + 1, secondQuote);
                    }
                }
                // fallback to direct URL
                return baseUrl + "/orders/" + orderId;
            }
        } catch (Exception ignored) {
        }
        return baseUrl + "/orders/" + orderId;
    }
}
