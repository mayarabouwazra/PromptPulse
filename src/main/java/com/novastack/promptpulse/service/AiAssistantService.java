package com.novastack.promptpulse.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;

    public AiAssistantService(ChatClient.Builder chatClientBuilder) {

        this.chatClient = chatClientBuilder
                .defaultSystem("""
                    You are the PromptPulse AI assistant.
                    You help users understand AI model usage,
                    engineers, and token consumption.

                    Never invent database usage figures.
                    If you do not have access to the required
                    information, clearly say so.
                    """)
                .build();
    }

    public String ask(String question) {

        return chatClient
                .prompt()
                .user(question)
                .call()
                .content();
    }
}