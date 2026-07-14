package com.tanmay.model;

public class WeatherResponse {

    private String city;
    private double temperature;
    private int humidity;
    private double windSpeed;
    private String weatherCondition;

    // Constructor
    public WeatherResponse(String city,
                           double temperature,
                           int humidity,
                           double windSpeed,
                           String weatherCondition) {

        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
        this.weatherCondition = weatherCondition;
    }

    // Getters

    public String getCity() {
        return city;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    public String getWeatherCondition() {
        return weatherCondition;
    }
}