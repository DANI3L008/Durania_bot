package com.duran.ia.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.duran.ia.llm.LlmClient;

@Configuration
public class OpenAiConfig {

    @Value("${openai.api.key}")
    private String apiKey;

    @Bean
    public LlmClient llmClient() {
        return new LlmClient(apiKey);
    }
}
