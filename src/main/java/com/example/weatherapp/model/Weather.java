package com.example.weatherapp.model;

public class Weather {

    private String city;
    private double temperature;
    private String imageUrl;

    public Weather() {
    }

    public Weather(String city, double temperature, String imageUrl) {
        this.city = city;
        this.temperature = temperature;
        this.imageUrl = imageUrl;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public double getTemperature() {
        return temperature;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
