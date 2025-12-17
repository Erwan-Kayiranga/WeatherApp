package com.example.weatherapp.controller;

import com.example.weatherapp.service.WeatherService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping("/weather")
    public String showWeather(Model model) {
        model.addAttribute("weatherList",
                weatherService.getRandomWeather(5));
        return "weather";
    }
}
