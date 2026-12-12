
package com.pixiepassport.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pixiepassport.service.GeocodingService;

@RestController
@RequestMapping("/api/destinations")
public class DestinationController {

    private final GeocodingService geocodingService;

    public DestinationController(GeocodingService geocodingService) {
        this.geocodingService = geocodingService;
    }

    @GetMapping("/search")
    public Map<String, Object> searchDestination(
            @RequestParam String city) {

        return geocodingService.searchCity(city);
    }
}
