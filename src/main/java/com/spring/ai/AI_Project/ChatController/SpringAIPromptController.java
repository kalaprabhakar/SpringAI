package com.spring.ai.AI_Project.ChatController;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class SpringAIPromptController {

    private ChatClient chatClient;
    SpringAIPromptController(ChatClient.Builder builder){
        this.chatClient =  builder.build();
    }
    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q",required = true )String q){
        var res =  chatClient.prompt(q).call().content();
        return  ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

}
