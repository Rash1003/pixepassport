
package com.pixiepassport.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pixiepassport.service.DestinationService;
import com.pixiepassport.service.GeocodingService;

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
    public Map<String, Object> searchDestination(
            @RequestParam String city) {

        return geocodingService.searchCity(city);
    }

    // New endpoint: Get complete destination information
    @GetMapping("/{city}")
    public Map<String, Object> getDestination(
            @PathVariable String city) {

        return destinationService.getDestinationOverview(city);
    }
}
