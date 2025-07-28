package com.designpatterns.mock.services.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.designpatterns.mock.services.WeatherService;

@Component
@Qualifier("weatherProxy")
public class WeatherServiceProxy implements WeatherService {

    private final WeatherServiceImpl realService;
    private final Map<String, String> cache = new HashMap<>();

    @Autowired
    public WeatherServiceProxy(@Qualifier("weatherService") WeatherServiceImpl realService) {
        this.realService = realService;
    }

    @Override
    public String getWeather(String city) {
        if (cache.containsKey(city)) {
            System.out.println("Returning cached data for: " + city);
            return cache.get(city);
        }
        String weather = realService.getWeather(city);
        cache.put(city, weather);
        return weather;
    }
}
