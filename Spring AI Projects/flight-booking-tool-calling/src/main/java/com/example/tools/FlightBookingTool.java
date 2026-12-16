package com.example.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class FlightBookingTool {
    @Tool(description = "This method is only for Book flight tickets not for checking the availability")
    public String bookFlight(String from, String to) {
        return "Booking confirmed  from "+from+" to "+to;
    }
}
