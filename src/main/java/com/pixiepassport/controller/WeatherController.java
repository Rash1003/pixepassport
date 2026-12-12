
package com.pixiepassport.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pixiepassport.service.WeatherService;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5500"
})
@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private final WeatherService weatherService;

    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }

    @GetMapping
public Map<String, Object> getWeather(
        @RequestParam double latitude,
        @RequestParam double longitude) {

    if (latitude < -90 || latitude > 90) {
        throw new IllegalArgumentException(
                "Latitude must be between -90 and 90");
    }

    if (longitude < -180 || longitude > 180) {
        throw new IllegalArgumentException(
                "Longitude must be between -180 and 180");
    }

    return weatherService.getWeather(latitude, longitude);
}
}
