package com.designpatterns.mock.services.impl;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.designpatterns.mock.services.WeatherService;

@Service
@Qualifier("weatherService")
public class WeatherServiceImpl implements WeatherService {
    @Override
    public String getWeather(String city) {
        // Simulate slow API call
        try {
            Thread.sleep(3000); // simulate latency
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Weather in " + city + ": Sunny 25°C";
    }
}
