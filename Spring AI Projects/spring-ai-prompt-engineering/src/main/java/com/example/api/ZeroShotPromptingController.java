package com.example.api;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.dto.UserRequest;

public class ZeroShotPromptingController {
  @Autowired
    private ChatClient chatClient;
    @PostMapping("/test")
    public String analyzeTransaction (String userInput){
        String myprompt ="""
            Role : ............
            Context: ..........
            Task : ___________
            constraints :_____________
            output format :_____________

           Example  user input   {userInp}
           output : Normal / Suspicious transaction
                """;
         PromptTemplate template=new PromptTemplate(myprompt);
        Prompt prompt= template.create(Map.of("userInp",userInput));
        return chatClient.prompt(prompt).call().content();
    }






    public String anayzeReview(@RequestBody  UserRequest userRequest){
        /*
            classify the Review as possive or negative or moderate
            response must be in json format
            {"feedback" :"possitive",
            "review":""}
        */
      return  null;
    }
}
