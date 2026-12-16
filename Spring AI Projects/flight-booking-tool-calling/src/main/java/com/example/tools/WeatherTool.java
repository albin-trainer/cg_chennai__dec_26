package com.example.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class WeatherTool {
    @Tool(description = "Get the weather by city")
 public String getWeather(String city){
    if (city.toLowerCase().equals("chennai")){
        return "Temp is 25 deg, Cloudy ";
    }
    else  if (city.toLowerCase().equals("bangalore")){
        return "Temp is 20 deg, Mist and Fog ";
    }
    else  if (city.toLowerCase().equals("mumbai")){
        return "Temp is 27 deg, Cyclone Heavy Rain ";
    }
    else {
        return "Cant find the City";
    }
 }
}
