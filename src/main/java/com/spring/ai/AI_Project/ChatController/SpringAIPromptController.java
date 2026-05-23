package com.spring.ai.AI_Project.ChatController;

import com.spring.ai.AI_Project.springaiservice.ISpringAIService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/")
public class SpringAIPromptController {

    @Autowired
    private ISpringAIService iSpringAIService;
    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q",required = true )String q){
        return  ResponseEntity.status(HttpStatus.CREATED).body(iSpringAIService.getPromptResult(q));
    }
    @GetMapping("/chat-system")
    public ResponseEntity<String> chatWithSystemAdd(@RequestParam(value = "q" , required = true) String q){
        return  ResponseEntity.status(HttpStatus.CREATED).body(iSpringAIService.getPromptResultWithSystem(q));
    }

    @GetMapping("/in-memory-chat")
    public ResponseEntity<Flux<String>> chatWithInMemory(@RequestParam (value = "q") String query){
        return ResponseEntity.status(HttpStatus.CREATED).body(iSpringAIService.getDataUsingChatMemory(query));
    }

}
