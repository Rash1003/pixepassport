
package com.pixiepassport.controller;

import java.util.Map;
import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pixiepassport.service.DestinationService;
import com.pixiepassport.service.GeocodingService;

@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5500"
})
@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final GeocodingService geocodingService;
    private final DestinationService destinationService;

    public DestinationController(
            GeocodingService geocodingService,
            DestinationService destinationService) {

        this.geocodingService = geocodingService;
        this.destinationService = destinationService;
    }

    // Existing endpoint: Search city
    @GetMapping("/search")
public Map<String, Object> searchCity(@RequestParam String city) {

    if (city == null || city.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "City name cannot be empty");
    }

    return geocodingService.searchCity(city.trim());
}

    // New endpoint: Get complete destination information
    @GetMapping("/{city}")
    public Map<String, Object> getDestination(
            @PathVariable String city) {

        return destinationService.getDestinationOverview(city);
    }
}
