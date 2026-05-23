package com.spring.ai.AI_Project;

import com.spring.ai.AI_Project.springaiservice.ISpringAIService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AiProjectApplicationTests {

	@Autowired
	private ISpringAIService iSpringAIService;

	@Test
	void contextLoads() {
	}

	@Test
	void testAIPrompt()throws Exception{
		System.out.println(iSpringAIService.pdfExtraction("data"));
	}

}
