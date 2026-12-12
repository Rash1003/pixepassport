
package com.pixiepassport.controller;

import java.util.List;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import com.pixiepassport.model.Destination;
import com.pixiepassport.service.WishlistService;

@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5500"
})
@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Destination saveDestination(
            @Valid @RequestBody Destination destination) {

        return wishlistService.saveDestination(destination);
    }

    // READ ALL
    @GetMapping
    public List<Destination> getAllDestinations() {
        return wishlistService.getAllDestinations();
    }

    // READ ONE
    @GetMapping("/{id}")
    public Destination getDestinationById(
            @PathVariable Long id) {

        return wishlistService.getDestinationById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Destination updateDestination(
            @PathVariable Long id,
            @Valid @RequestBody Destination destination) {

        return wishlistService.updateDestination(id, destination);
    }

    // DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDestination(@PathVariable Long id) {

        wishlistService.deleteDestination(id);
    }
    @PostMapping("/search")
@ResponseStatus(HttpStatus.CREATED)
public Destination searchAndSaveDestination(
        @RequestParam String city) {

    if (city == null || city.trim().isEmpty()) {
        throw new IllegalArgumentException(
                "City name cannot be empty");
    }

    return wishlistService.searchAndSaveDestination(city.trim());
}
}
