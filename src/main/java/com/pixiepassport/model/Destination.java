
package com.pixiepassport.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "destinations")
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "City cannot be empty")
private String city;

@NotBlank(message = "Country cannot be empty")
private String country;

@DecimalMin(value = "-90.0", message = "Latitude must be at least -90")
@DecimalMax(value = "90.0", message = "Latitude must not exceed 90")
private double latitude;

@DecimalMin(value = "-180.0", message = "Longitude must be at least -180")
@DecimalMax(value = "180.0", message = "Longitude must not exceed 180")
private double longitude;

    private String notes;

    // Default constructor
    public Destination() {
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
