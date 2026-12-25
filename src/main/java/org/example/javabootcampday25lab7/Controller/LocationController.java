package org.example.javabootcampday25lab7.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.javabootcampday25lab7.ApiResponse.ApiResponse;
import org.example.javabootcampday25lab7.Model.Location;
import org.example.javabootcampday25lab7.Service.LocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/location")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @GetMapping("/get")
    public ResponseEntity<?> getLocations() {
        ArrayList<Location> locations = locationService.getLocations();
        if (!locations.isEmpty()) {
            return ResponseEntity.status(200).body(locations);
        }
        return ResponseEntity.status(400).body(new ApiResponse("Location list is empty"));
    }

    @PostMapping("/add")
    public ResponseEntity<?> addLocation(@Valid @RequestBody Location location, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        locationService.addLocation(location);
        return ResponseEntity.status(200).body(new ApiResponse("Location added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateLocation(@PathVariable String id, @Valid @RequestBody Location location, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        boolean isUpdated = locationService.updateLocation(id, location);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Location updated successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Location not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteLocation(@PathVariable String id) {
        boolean isDeleted = locationService.deleteLocation(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Location deleted successfully"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Location not found"));
    }

    @GetMapping("/region/{region}")
    public ResponseEntity<?> getLocationsByRegion(@PathVariable String region) {
        ArrayList<Location> result = locationService.getLocationsByRegion(region);
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No locations found in this region"));
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<?> getLocationsByCity(@PathVariable String city) {
        ArrayList<Location> result = locationService.getLocationsByCity(city);
        if (!result.isEmpty()) {
            return ResponseEntity.status(200).body(result);
        }
        return ResponseEntity.status(400).body(new ApiResponse("No locations found in this city"));
    }
}
