package com.duran.ia.sender;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import java.util.HashMap;
import java.util.Map;

@Service
public class WhatsAppMessageSender {

    private final WebClient client;
    private final String token;

    public WhatsAppMessageSender(@Value("${meta.whatsapp.access-token:}") String token) {
        this.client = WebClient.builder()
                .baseUrl("https://graph.facebook.com/v22.0")
                .build();
        this.token = token;
    }

    public boolean sendText(String phoneNumberId, String to, String message) {
        if (token == null || token.isBlank()) {
            System.out.println("[WA-SENDER] No token configured, skipping send.");
            return false;
        }

        Map<String, Object> text = new HashMap<>();
        text.put("body", message);

        Map<String, Object> payload = new HashMap<>();
        payload.put("messaging_product", "whatsapp");
        payload.put("to", to);
        payload.put("type", "text");
        payload.put("text", text);

        String endpoint = "/" + phoneNumberId + "/messages";

        try {
            System.out.println("[WA-SENDER] Enviando a " + to);
            System.out.println("[WA-SENDER] Endpoint: " + endpoint);
            System.out.println("[WA-SENDER] Payload: " + payload);

            String response = client.post()
                    .uri(endpoint)
                    .header("Authorization", "Bearer " + token)
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(payload)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            System.out.println("[WA-SENDER OK] " + response);
            return true;
        } catch (WebClientResponseException ex) {
            System.out.println("[WA-SENDER ERROR] STATUS=" + ex.getStatusCode());
            System.out.println("[WA-SENDER ERROR BODY] " + ex.getResponseBodyAsString());
            return false;
        } catch (Exception e) {
            System.out.println("[WA-SENDER UNKNOWN ERROR]");
            e.printStackTrace();
            return false;
        }
    }
}
