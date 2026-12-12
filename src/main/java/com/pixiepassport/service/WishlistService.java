
package com.pixiepassport.service;

import java.util.List;
import java.util.Map;
import com.pixiepassport.service.GeocodingService;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.pixiepassport.model.Destination;
import com.pixiepassport.repository.DestinationRepository;

@Service
public class WishlistService {

    private final DestinationRepository repository;
    private final GeocodingService geocodingService;

    public WishlistService(DestinationRepository repository,
                       GeocodingService geocodingService) {

    this.repository = repository;
    this.geocodingService = geocodingService;
}
    

    // CREATE
    public Destination saveDestination(Destination destination) {
        return repository.save(destination);
    }

    // READ ALL
    public List<Destination> getAllDestinations() {
        return repository.findAll();
    }

    // READ ONE
    public Destination getDestinationById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Destination not found"));
    }

    // UPDATE
    public Destination updateDestination(
            Long id, Destination updatedDestination) {

        Destination existing = getDestinationById(id);

        existing.setCity(updatedDestination.getCity());
        existing.setCountry(updatedDestination.getCountry());
        existing.setLatitude(updatedDestination.getLatitude());
        existing.setLongitude(updatedDestination.getLongitude());
        existing.setNotes(updatedDestination.getNotes());

        return repository.save(existing);
    }

    // DELETE
    public void deleteDestination(Long id) {
        Destination existing = getDestinationById(id);
        repository.delete(existing);
    }
    

    public Destination searchAndSaveDestination(String city) {

    // Step 1: Check whether the city already exists
    Optional<Destination> existingDestination =
            repository.findFirstByCityIgnoreCase(city);

    // Step 2: If it exists, return the existing record
    if (existingDestination.isPresent()) {
        return existingDestination.get();
    }

    // Step 3: Search using Geocoding API
    Map<String, Object> response =
            geocodingService.searchCity(city);

    Object resultsObject = response.get("results");

    if (!(resultsObject instanceof java.util.List<?> results)
            || results.isEmpty()) {
        throw new RuntimeException("City not found: " + city);
    }

    // Step 4: Get the first matching city
    Map<?, ?> firstResult = (Map<?, ?>) results.get(0);

    // Step 5: Create destination object
    Destination destination = new Destination();

    destination.setCity((String) firstResult.get("name"));
    destination.setCountry((String) firstResult.get("country"));
    destination.setLatitude(
            ((Number) firstResult.get("latitude")).doubleValue());
    destination.setLongitude(
            ((Number) firstResult.get("longitude")).doubleValue());

    // Step 6: Save in MySQL
    return repository.save(destination);
}
}

