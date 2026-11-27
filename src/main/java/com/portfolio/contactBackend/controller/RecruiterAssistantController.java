
package com.portfolio.contactBackend.controller;

import com.portfolio.contactBackend.service.OpenRouterService;
import com.portfolio.contactBackend.dto.ChatRequest;
import com.portfolio.contactBackend.dto.ChatResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "https://site--portfolio-backend--hsftvgxq27sq.code.run")
public class RecruiterAssistantController {

    @Autowired
    private OpenRouterService openRouterService;

    @PostMapping("/recruiter-assistant")
    public ResponseEntity<?> ask(@RequestBody ChatRequest request) {
        try {
            String response =
                    openRouterService.ask(request.getMessage());
            return ResponseEntity.ok(
                    new ChatResponse(response)
            );
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                        "error", "Failed to generate response"
                    ));
        }
    }
}
