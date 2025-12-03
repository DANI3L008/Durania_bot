package com.duran.ia.rag;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class RagService {

    private final Map<String, String> guides = new HashMap<>();

    public RagService() {
        guides.put("desmayo", "1. Verifica respiración.\n2. Eleva piernas.\n3. Afloja ropa.");
        guides.put("medico_general", "1. Valora signos vitales.\n2. Llama a emergencias.\n3. Mantén a la persona estable.");
        guides.put("sismo", "1. Protégete bajo un mueble.\n2. Mantente lejos de ventanas.\n3. Tras el temblor, verifica daños.");
        guides.put("incendio", "1. Evacúa inmediatamente.\n2. No uses ascensor.\n3. Llama a bomberos.");
        guides.put("choque", "1. Asegura la zona.\n2. Revisa respiración y circulación.\n3. No muevas lesionados gravemente.");
        guides.put("default", "1. Mantén la calma.\n2. Llama a los servicios de emergencia locales.\n3. Proporciona información clara sobre la ubicación.");
    }

    public String getGuide(String key) {
        return guides.getOrDefault(key, guides.get("default"));
    }
}
