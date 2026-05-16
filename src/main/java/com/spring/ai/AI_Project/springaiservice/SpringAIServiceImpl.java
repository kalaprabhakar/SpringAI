package com.spring.ai.AI_Project.springaiservice;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SpringAIServiceImpl implements  ISpringAIService{

    @Autowired
    private ChatClient chatClient;
    @Override
    public String getPromptResult(String query) {
        return chatClient.prompt(query).call().content();
    }

    @Override
    public String getPromptResultWithSystem(String query) {
        return  chatClient.prompt().system("You are a senior Spring Boot developer").user(query).call().content();
    }


}

