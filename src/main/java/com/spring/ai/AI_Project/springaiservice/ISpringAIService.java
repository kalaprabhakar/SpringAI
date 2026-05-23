package com.spring.ai.AI_Project.springaiservice;

import reactor.core.publisher.Flux;

public interface ISpringAIService {
    public String getPromptResult(String query);

    public String getPromptResultWithSystem(String query);

    public String getDataUsingPromptTemplating(String query);
    public String getDataUsingSystemAndUserPromptTemplating(String query);

    public String pdfExtraction(String query)throws Exception;

    public Flux<String> getDataUsingChatMemory(String query);
}
