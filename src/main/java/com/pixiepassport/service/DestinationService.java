
package com.pixiepassport.service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

@Service
public class DestinationService {

    private final GeocodingService geocodingService;
    private final WeatherService weatherService;

    public DestinationService(
            GeocodingService geocodingService,
            WeatherService weatherService) {

        this.geocodingService = geocodingService;
        this.weatherService = weatherService;
    }

    public Map<String, Object> getDestinationOverview(String city) {

        // Step 1: Search for the city
        Map<String, Object> geoResponse =
                geocodingService.searchCity(city);

        // Step 2: Get the search results
        Object resultsObject = geoResponse.get("results");

        if (!(resultsObject instanceof List<?> results)
                || results.isEmpty()) {

            return Map.of(
                    "message",
                    "No destination found for: " + city
            );
        }

        // Step 3: Get the first matching city
        Map<?, ?> cityData = (Map<?, ?>) results.get(0);

        // Step 4: Extract latitude and longitude
        double latitude =
                ((Number) cityData.get("latitude")).doubleValue();

        double longitude =
                ((Number) cityData.get("longitude")).doubleValue();

        // Step 5: Fetch weather using coordinates
        Map<String, Object> weatherData =
                weatherService.getWeather(latitude, longitude);

        // Step 6: Combine both responses
        Map<String, Object> finalResponse = new LinkedHashMap<>();

        finalResponse.put("destination", cityData);
        finalResponse.put("weather", weatherData);

        return finalResponse;
    }
}
