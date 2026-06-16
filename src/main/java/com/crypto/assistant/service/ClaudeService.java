package com.crypto.assistant.service;

import com.crypto.assistant.binance.BinanceTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class ClaudeService {

    @Value("classpath:prompts/system-prompt.st")
    private Resource systemPromptResource;

    private static final String DEFAULT_CONVERSATION_ID = "default-session";

    private final ChatClient chatClient;

    public ClaudeService(ChatClient.Builder builder, BinanceTools binanceTools) {
        this.chatClient = builder
                .defaultAdvisors(
                        MessageChatMemoryAdvisor.builder(
                                MessageWindowChatMemory.builder()
                                        .maxMessages(10)
                                        .build()
                        ).build(),
                        new SimpleLoggerAdvisor())
                .defaultTools(binanceTools)
                .build();
    }

    public String ask(String message) {
        Prompt prompt = buildPrompt(message);

        return chatClient.prompt(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, DEFAULT_CONVERSATION_ID))
                .call()
                .content();
    }

    public Flux<String> stream(String message) {
        Prompt prompt = buildPrompt(message);

        return chatClient.prompt(prompt)
                .advisors(a -> a.param(ChatMemory.CONVERSATION_ID, DEFAULT_CONVERSATION_ID))
                .stream()
                .content();
    }

    private Prompt buildPrompt(String userMessage) {
        try {
            String systemPrompt = systemPromptResource.getContentAsString(StandardCharsets.UTF_8);
            return new Prompt(List.of(
                    new SystemMessage(systemPrompt),
                    new UserMessage(userMessage)
            ));
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to load system prompt", e);
        }
    }
}
