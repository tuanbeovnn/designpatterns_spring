package com.designpatterns.mock.services.impl;

import com.designpatterns.mock.services.WeatherService;
import org.springframework.stereotype.Service;

@Service
public class WeatherServiceImpl implements WeatherService {
    private int attempt = 0;

    @Override
    public String getWeather() {
        attempt++;
        if (attempt < 5) {
            throw new RuntimeException("Weather service is unavailable");
        }
        return "Sunny";
    }
}
