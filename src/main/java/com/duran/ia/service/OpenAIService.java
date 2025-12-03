package com.duran.ia.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class OpenAIService {

    private final String apiKey;
    private final WebClient client;

    public OpenAIService() {
        this.apiKey = System.getenv("OPENAI_API_KEY");
        this.client = WebClient.builder()
                .baseUrl("https://api.openai.com/v1")
                .build();
    }

    public boolean available() {
        return apiKey != null && !apiKey.isBlank();
    }

    // Ejemplo simple: llama completions/chat completions si configuras la dependencia.
    // Aquí dejamos un stub para integrarlo luego.
    public String generate(String prompt) {
        if (!available()) {
            return "No hay servicio de LLM configurado. (modo local)";
        }
        // Si quieres implementar, haz una llamada POST a /v1/chat/completions con rol/mensajes.
        return "Respuesta generada por LLM (no implementado en este stub).";
    }
}
