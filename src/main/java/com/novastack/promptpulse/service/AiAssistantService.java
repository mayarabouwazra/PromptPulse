package com.novastack.promptpulse.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import org.springframework.ai.session.SessionService;

import reactor.core.publisher.Flux;

import org.springframework.ai.tool.ToolCallbackProvider;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;
    private final ToolCallbackProvider mcpTools;

    public AiAssistantService(ChatClient.Builder chatClientBuilder,SessionService sessionService,ToolCallbackProvider mcpTools) {
    	this.mcpTools = mcpTools;
        this.chatClient = chatClientBuilder
                .defaultSystem("""
                    You are the PromptPulse AI assistant.
                    You help users understand AI model usage,
                    engineers, and token consumption.

                    Never invent database usage figures.
                    If you do not have access to the required
                    information, clearly say so.
                    """)
                .defaultAdvisors(
                        SessionAdvisors.builder(sessionService).build()
                    )
                .defaultTools(mcpTools)
                .build();
    }

    public String ask(String question, String conversationId) {

        return chatClient
                .prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .call()
                .content();
    }

    public Flux<String> stream(
            String question,
            String conversationId) {

        return chatClient.prompt()
                .user(question)
                .advisors(SessionAdvisors.session(conversationId))
                .stream()
                .content();
    }
}