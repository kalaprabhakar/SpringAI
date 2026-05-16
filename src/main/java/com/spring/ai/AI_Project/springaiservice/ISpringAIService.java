package com.spring.ai.AI_Project.springaiservice;

public interface ISpringAIService {
    public String getPromptResult(String query);

    public String getPromptResultWithSystem(String query);

    public String getDataUsingPromptTemplating(String query);
}
