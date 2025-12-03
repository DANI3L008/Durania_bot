package com.duran.ia.controller;

import com.duran.ia.orchestrator.ChatOrchestrator;
import com.duran.ia.sender.WhatsAppMessageSender;
import com.duran.ia.util.JsonUtils;
import com.duran.ia.util.MetaSignatureVerifier;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.util.Map;

@RestController
@RequestMapping("/webhook/meta")
public class MetaWebhookController {

    // para pruebas directas - cambia por @Value si quieres enlazar properties
    private final String verifyToken = "unipoli-verify-token";
    private final String appSecret = "";

    private final ChatOrchestrator orchestrator;
    private final WhatsAppMessageSender sender;

    public MetaWebhookController(ChatOrchestrator orchestrator,
                                 WhatsAppMessageSender sender) {
        this.orchestrator = orchestrator;
        this.sender = sender;
    }

    @GetMapping
    public ResponseEntity<String> verifyWebhook(
            @RequestParam(name = "hub.mode", required = false) String mode,
            @RequestParam(name = "hub.challenge", required = false) String challenge,
            @RequestParam(name = "hub.verify_token", required = false) String token
    ) {
        if ("subscribe".equals(mode) && verifyToken.equals(token)) {
            return ResponseEntity.ok(challenge);
        }
        return ResponseEntity.status(403).body("Verification token mismatch");
    }

    @PostMapping
    public ResponseEntity<String> receive(HttpServletRequest request) throws Exception {
        String payload = StreamUtils.copyToString(request.getInputStream(), StandardCharsets.UTF_8);
        String headerSig = request.getHeader("X-Hub-Signature-256");

        // Modo prueba: saltar verificación si no tienes appSecret aún
        boolean skip = appSecret == null || appSecret.isBlank();
        if (!skip) {
            boolean valid = MetaSignatureVerifier.verify(appSecret, payload, headerSig);
            if (!valid) {
                System.out.println("⛔ Firma inválida");
                return ResponseEntity.status(403).body("Invalid signature");
            }
        } else {
            System.out.println("⚠️ SKIPPING SIGNATURE CHECK (TEST MODE)");
        }

        System.out.println("[WEBHOOK RECEIVED] " + payload);

        Map<String, Object> map = JsonUtils.toMap(payload);
        var entry = ((java.util.List<Map<String, Object>>) map.get("entry")).get(0);
        var changes = ((java.util.List<Map<String, Object>>) entry.get("changes")).get(0);
        Map<String, Object> value = (Map<String, Object>) changes.get("value");

        String phoneNumberId = (String) ((Map<String, Object>) value.get("metadata")).get("phone_number_id");

        if (value.containsKey("messages")) {
            var messageObj = ((java.util.List<Map<String, Object>>) value.get("messages")).get(0);
            String from = (String) messageObj.get("from");
            String text = null;
            if (messageObj.containsKey("text")) {
                text = (String) ((Map<String, Object>) messageObj.get("text")).get("body");
            }
            System.out.println("[INCOMING] From=" + from + " | Text=" + text);

            // responde via orchestrator (que a su vez puede usar sender)
            orchestrator.handleMessage(phoneNumberId, from, text);
        }

        return ResponseEntity.ok("EVENT_RECEIVED");
    }
}
