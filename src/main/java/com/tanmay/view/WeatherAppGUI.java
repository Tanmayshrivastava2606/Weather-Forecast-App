package com.tanmay.view;

import com.tanmay.model.WeatherResponse;
import com.tanmay.service.WeatherService;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class WeatherAppGUI extends Application {

    @Override
    public void start(Stage stage) {

        // Title
        
        Label title = new Label("🌦 Weather Forecast App");
        title.setStyle("-fx-text-fill:#1565C0;");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 24));
      

        // City Label
        Label cityLabel = new Label("Enter City");

        // Text Field
        TextField cityField = new TextField();
        cityField.setPromptText("Enter City Name");
        cityField.setMaxWidth(250);
        cityField.setPrefHeight(35);

        // Search Button
        Button searchButton = new Button("Search");
        searchButton.setDefaultButton(true);
        searchButton.setPrefWidth(120);
        searchButton.setPrefHeight(35);

    Label cityResult = new Label("📍 City : ");
    cityResult.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
    Label temperatureLabel = new Label("🌡 Temperature : ");
    Label humidityLabel = new Label("💧 Humidity : ");
    Label windLabel = new Label("💨 Wind Speed : ");
    Label conditionLabel = new Label("☁ Condition : ");

    //Weather Card
    VBox weatherCard = new VBox(10);
     weatherCard.setPrefWidth(320);
     weatherCard.setPadding(new Insets(20));

    
    //Font Size
    cityResult.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
    temperatureLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));
    humidityLabel.setFont(Font.font("Segoe UI", 15));
    windLabel.setFont(Font.font("Segoe UI", 15));

    searchButton.setOnAction(e -> {

        weatherCard.setAlignment(Pos.CENTER);
        weatherCard.getChildren().addAll(
        cityResult,
        temperatureLabel,
        humidityLabel,
        windLabel,
        conditionLabel
);
    String city = cityField.getText().trim();

    if (city.isEmpty()) {
        cityResult.setText("❌ Please enter a city name.");
        return;
    }

    WeatherService weatherService = new WeatherService();

    WeatherResponse response = weatherService.getWeather(city);

    if (response == null) {

        cityResult.setText("❌ City not found!");
        temperatureLabel.setText("🌡 Temperature : ");
        humidityLabel.setText("💧 Humidity : ");
        windLabel.setText("💨 Wind Speed : ");
        conditionLabel.setText("☁ Condition : ");

        return;
    }

    cityResult.setText("📍 City : " + response.getCity());
    temperatureLabel.setText("🌡 Temperature : " + response.getTemperature() + " °C");
    humidityLabel.setText("💧 Humidity : " + response.getHumidity() + " %");
    windLabel.setText("💨 Wind Speed : " + response.getWindSpeed() + " m/s");
    conditionLabel.setText("☁ Condition : " + response.getWeatherCondition());

});
        // Layout
        VBox root = new VBox(18);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        // Add Components to Layout
      root.getChildren().addAll(

    title,
    cityLabel,
    cityField,
    searchButton,

    weatherCard
);
        // Scene
       Scene scene = new Scene(root, 550, 500);
       scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        // Stage
        stage.setTitle("Weather Forecast App");
        stage.setScene(scene);
        stage.show();
    }
}