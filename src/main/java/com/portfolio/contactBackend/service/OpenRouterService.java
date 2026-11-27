
package com.portfolio.contactBackend.service;

import com.openai.client.OpenAIClient;
import com.openai.models.ChatModel;
import com.openai.models.chat.completions.ChatCompletion;
import com.openai.models.chat.completions.ChatCompletionCreateParams;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class OpenRouterService {

    private final OpenAIClient client;

    @Value("${openrouter.model}")
    private String model;

    public OpenRouterService(OpenAIClient client) {
        this.client = client;
    }

    public String ask(String message) {

        ChatCompletionCreateParams params =
                ChatCompletionCreateParams.builder()
                    .model(ChatModel.of(model))
                    .addUserMessage(message)
                    .build();

        ChatCompletion response =
                client.chat().completions().create(params);

        return response.choices()
                .get(0)
                .message()
                .content()
                .orElse("No response generated.");
    }
}
