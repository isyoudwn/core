package com.example.demo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GptProperties {

    @Value("${gpt.api-key}")
    private String apiKey;

    @Value("${gpt.url}")
    private String url;

    public String getApiKey() {
        return apiKey;
    }

    public String getUrl() {
        return url;
    }
}
