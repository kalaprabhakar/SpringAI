package com.spring.ai.AI_Project.springaiservice;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.MimeType;
import reactor.core.publisher.Flux;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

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

    @Override
    public String getDataUsingPromptTemplating(String query) {
        PromptTemplate promptTemplate =  PromptTemplate.builder().template("My name is {name} i'm a {tech} developer give me so improvement on my tech stack.").build();
        String data=  promptTemplate.render(Map.of("name" , "K prabhakar","tech","Java"));
        return chatClient.prompt(data).call().content();
    }

    public String getDataUsingSystemAndUserPromptTemplating(String query){
        var syspromptTemplate = SystemPromptTemplate.builder().template("You are a Tech master").build();
        var systemMessage =  syspromptTemplate.createMessage();

        PromptTemplate promptTemplate =  PromptTemplate.builder().template("My name is {name} i'm a {tech} developer give me so improvement on my tech stack.").build();
        String data=  promptTemplate.render(Map.of("name" , "K prabhakar","tech","Java"));

        return chatClient.prompt().messages(systemMessage).user(data).call().content();
    }

    public String pdfExtraction(String query)throws Exception{
        // PDF path from local storage
        Path path = Path.of("C:/Users/ASUS/Downloads/SEKO Invoicw.pdf");


        // Read bytes
        byte[] pdfBytes = Files.readAllBytes(path);
        ByteArrayResource resource = new ByteArrayResource(pdfBytes);

        String prompt = """
            Extract invoice details from this PDF.

            Return JSON only:
            """;

        return chatClient.prompt()
                .user(u -> u
                        .text(prompt)
                        .media(
                                MimeType.valueOf("application/pdf"),
                                resource
                        )
                )
                .call()
                .content();
    }


    public Flux<String> getDataUsingChatMemory(String query){
        var syspromptTemplate = SystemPromptTemplate.builder().template("You are a Tech master").build();
        var systemMessage =  syspromptTemplate.createMessage();

        PromptTemplate promptTemplate =  PromptTemplate.builder().template(query).build();
        String data=  promptTemplate.render();

        return chatClient.prompt().messages(systemMessage).user(data).stream().content();
    }
}

