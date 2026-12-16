package com.example.api;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.annotation.PostConstruct;
@RestController
public class RagApiController {
 private ChatClient chatClient;
    VectorStore vectorStore;
    public RagApiController(ChatClient.Builder builder,
                               VectorStore vectorStore) {
    	this.vectorStore=vectorStore;
    	/*this.chatClient = builder
    	        .defaultAdvisors(
    	                QuestionAnswerAdvisor.builder(vectorStore)
    	                        .build()).build();*/
        
        this.chatClient = builder
        .defaultAdvisors(
                QuestionAnswerAdvisor.builder(vectorStore)
                        .searchRequest(
                                SearchRequest.builder()
                                        .topK(10)
                                        .similarityThreshold(0.5)
                                        .build()
                        )
                        .build()
        )
        .build();                         
    }
@GetMapping("/hr")
    public String hrQandA(@RequestParam(value = "message",
    defaultValue = "What is the features of the hr policy")
                              String message) {
            return chatClient
                    .prompt()
                    .user(message)
                    .call()
                    .content();
    }

}
