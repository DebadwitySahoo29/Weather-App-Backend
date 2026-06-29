package com.example.jpa.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.jpa.dto.Root;
import com.example.jpa.dto.WeatherResponse;

@Service
public class WeatherService {


    @Value("${weather.api.key}")
    private String apiKey;
    @Value("${weather.api.url}")
    private String apiUrl;

    private RestTemplate template = new RestTemplate();
    public String test(){
        return "good";
    }

    public WeatherResponse getData(String city){
        String url = apiUrl+"?key="+apiKey+"&q="+city;
        Root response = template.getForObject(url,Root.class);
        WeatherResponse weatherResponse = new WeatherResponse();
        weatherResponse.setCity(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        weatherResponse.setCondition(response.getCurrent().getCondition().getText());
        weatherResponse.setTemprature(response.getCurrent().getTemp_c());
        return weatherResponse;
    }
}
