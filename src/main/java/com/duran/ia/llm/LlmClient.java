package com.duran.ia.llm;

import okhttp3.*;
import org.springframework.stereotype.Component;

@Component
public class LlmClient {

    private final OkHttpClient client = new OkHttpClient();
    private final String apiKey;

    public LlmClient(String apiKey) {
        this.apiKey = apiKey;
    }

    public String chat(String message) {
        try {
            String json = """
            {
              "model": "gpt-4.1-mini",
              "messages": [
                {"role":"user", "content":"%s"}
              ]
            }
            """.formatted(message);

            Request request = new Request.Builder()
                    .url("https://api.openai.com/v1/chat/completions")
                    .post(RequestBody.create(json, MediaType.parse("application/json")))
                    .addHeader("Authorization", "Bearer " + apiKey)
                    .addHeader("Content-Type", "application/json")
                    .build();

            Response response = client.newCall(request).execute();
            return response.body().string();

        } catch (Exception e) {
            return "ERROR en LlmClient: " + e.getMessage();
        }
    }
}
