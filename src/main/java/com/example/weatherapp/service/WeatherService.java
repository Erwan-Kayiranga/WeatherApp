package com.example.weatherapp.service;

import com.example.weatherapp.model.Weather;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

@Service
public class WeatherService {

    private static final List<Weather> ALL_WEATHER = List.of(
            new Weather("Paris", 18.5, "https://openweathermap.org/img/wn/01d.png"),
            new Weather("Berlin", 15.2, "https://openweathermap.org/img/wn/02d.png"),
            new Weather("London", 13.9, "https://openweathermap.org/img/wn/03d.png"),
            new Weather("Madrid", 22.4, "https://openweathermap.org/img/wn/01d.png"),
            new Weather("Rome", 20.1, "https://openweathermap.org/img/wn/04d.png"),
            new Weather("Warsaw", 14.3, "https://openweathermap.org/img/wn/10d.png"),
            new Weather("Prague", 16.0, "https://openweathermap.org/img/wn/09d.png"),
            new Weather("Vienna", 17.8, "https://openweathermap.org/img/wn/02d.png")
    );

    public List<Weather> getRandomWeather(int count) {
        List<Weather> copy = new ArrayList<>(ALL_WEATHER);
        Collections.shuffle(copy, new Random());
        return copy.subList(0, count);
    }
}
