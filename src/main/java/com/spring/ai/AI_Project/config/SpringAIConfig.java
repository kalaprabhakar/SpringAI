package com.spring.ai.AI_Project.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SpringAIConfig {
    @Bean
    ChatClient ollamaConfiguratrion(OllamaChatModel ollamaChatModel , ChatMemory chatMemory){
        MessageChatMemoryAdvisor messageChatMemoryAdvisor =  MessageChatMemoryAdvisor.builder(chatMemory).build();
        return ChatClient
                .builder(ollamaChatModel)
                .defaultAdvisors(messageChatMemoryAdvisor,new SimpleLoggerAdvisor(),new SafeGuardAdvisor(List.of("games")))
                .build();
    }
}
