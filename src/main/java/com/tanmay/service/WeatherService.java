package com.tanmay.service;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.tanmay.config.ApiConfig;
import com.tanmay.model.WeatherResponse;

public class WeatherService {

    public WeatherResponse getWeather(String city) {

        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city
                + "&appid="
                + ApiConfig.API_KEY
                + "&units=metric";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        try {

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            String json = response.body();

            Gson gson = new Gson();

            JsonObject object = gson.fromJson(json, JsonObject.class);

            if (object.has("cod") && object.get("cod").getAsInt() != 200) {
                return null;
            }

            JsonObject main = object.getAsJsonObject("main");

            double temperature = main.get("temp").getAsDouble();
            int humidity = main.get("humidity").getAsInt();

            JsonObject wind = object.getAsJsonObject("wind");
            double speed = wind.get("speed").getAsDouble();

            String weather = object.getAsJsonArray("weather")
                    .get(0)
                    .getAsJsonObject()
                    .get("description")
                    .getAsString();

            return new WeatherResponse(
                    city,
                    temperature,
                    humidity,
                    speed,
                    weather
            );

        } catch (IOException e) {

            System.out.println("Unable to connect to the server.");
            return null;

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            return null;
        }
    }
}