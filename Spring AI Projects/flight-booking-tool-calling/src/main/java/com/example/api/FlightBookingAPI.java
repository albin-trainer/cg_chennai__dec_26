package com.example.api;
import  com.example.tools.*;

import com.example.dto.UserRequest;
import com.example.service.FlightBookingService;
import com.example.tools.FlightBookingTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/flights")
public class FlightBookingAPI {

    private final ChatClient chatClient;
    private final FlightBookingTool flightBookingTool;
    private final WeatherTool weatherTool;
    public FlightBookingAPI(ChatClient chatClient, FlightBookingTool flightBookingTool,WeatherTool weatherTool) {
        this.chatClient = chatClient;
        this.flightBookingTool = flightBookingTool;
        this.weatherTool=weatherTool;
    }

    @PostMapping("/assistance")
    @ResponseStatus(HttpStatus.OK)
    public String assistance(@RequestBody UserRequest request) {
        return chatClient.prompt(request.userReq())
                 .tools(flightBookingTool,weatherTool)
                .call()
                .content();
    }
}
