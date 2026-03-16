package com.example.demo;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GptService {
    private final RestTemplate restTemplate;
    private final GptProperties gptProperties;

    public String ask(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(gptProperties.getApiKey());

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gpt-4.1");
        body.put("input", prompt);

        HttpEntity<Map<String, Object>> requestEntity = new HttpEntity<>(body, headers);

        ResponseEntity<JsonNode> response = restTemplate.exchange(
                gptProperties.getUrl(),
                HttpMethod.POST,
                requestEntity,
                JsonNode.class
        );

        JsonNode root = response.getBody();
        if (root == null) {
            return "응답이 비어 있습니다.";
        }

        JsonNode output = root.path("output");
        if (!output.isArray()) {
            return "output 형식이 예상과 다릅니다.";
        }

        for (JsonNode item : output) {
            JsonNode content = item.path("content");
            if (!content.isArray()) {
                continue;
            }

            for (JsonNode c : content) {
                if ("output_text".equals(c.path("type").asText())) {
                    return c.path("text").asText();
                }
            }
        }

        return "텍스트 응답을 찾지 못했습니다.";
    }
}