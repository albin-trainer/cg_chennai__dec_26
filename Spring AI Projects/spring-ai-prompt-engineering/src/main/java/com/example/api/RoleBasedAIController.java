package com.example.api;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.dto.UserRequest;


@RestController
public class RoleBasedAIController {
    @Autowired
    private ChatClient chatClient;
    @PostMapping("/review")
    public String anayzeReview(@RequestBody  UserRequest userRequest){
        String s="""
                 Role : you are a experienced {role}
                Task :  Analyze the following customer review based on your professional role.
                Review:   {review}
                Give your response in simple language.
                """;
            PromptTemplate template=new PromptTemplate(s);
             Prompt prompt= template.create(Map.of("role", userRequest.role(),"review",userRequest.review()));
        return chatClient.prompt(prompt).call().content();
    }
}
