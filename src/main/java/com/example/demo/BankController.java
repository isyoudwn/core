package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/bank")
public class BankController {
    private final GptService gptService;

    @GetMapping
    public String getAiInfo(@RequestParam String prompt) {
        return gptService.ask(prompt);
    }
}
