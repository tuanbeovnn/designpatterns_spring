package com.designpatterns.mock;

import com.designpatterns.mock.services.WeatherService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class MockApplication {

    public static void main(String[] args) {
        SpringApplication.run(MockApplication.class, args);
    }

    @Bean
    CommandLineRunner run(WeatherService weatherService) {
        return args -> {
            String weather = weatherService.getWeather();
            System.out.println("Final result: " + weather);
        };
    }

}
