package com.example;

import java.util.Map;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Flux;

@RestController
public class AIController {
    @Autowired
private ChatClient chatClient;

@GetMapping("/chat")
 public String chat(@RequestParam String prompt){
    return chatClient.prompt(prompt).call().content();
 }
 //find top 5 sports personalities
 @GetMapping("/sports")
 public  String sportsPersonities(@RequestParam String sport){
    //Text Block - for multi line strings introduced in java 15
    String s="""
           List five personalites from   {sports}
           list their achievments and awards 
           famous tournament list 
           in proper format 
            """;
  PromptTemplate template=new PromptTemplate(s);
  Prompt prompt=template.create(Map.of("sports", sport));
  chatClient.prompt()
    return chatClient.prompt(prompt).call().content();
 }
 @GetMapping("/sportsinfo")
 public  Flux<String> onlySportsPersonities(@RequestParam String sport){
    //Text Block - for multi line strings introduced in java 15
    String s="""
            Role : You are a specialized sports information assistance
            Context : You are specially designed answer related only sports, players achivement, tournaments 
            Task : Understand the user question and  
                     List five personalites from   {sports}
                     list their achievments and awards 
                     famous tournament list 
            Constraints : Answer only sports related questions, if anyone asked apart from sports
                         reply them as "Sorry i m a Sports information assistance, answer only sports related info"
            output format : Proper bullets or numbering  in HTML format with proper heading
            """;
  PromptTemplate template=new PromptTemplate(s);
  Prompt prompt=template.create(Map.of("sports", sport));
    return chatClient.prompt(prompt).stream().content();
 }
}
