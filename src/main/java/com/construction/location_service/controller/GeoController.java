package com.construction.location_service.controller;

import com.construction.location_service.service.GeoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/geo")
@CrossOrigin(origins = "http://localhost:8100")
public class GeoController {

    private final GeoService geoService;

    @GetMapping("/search")
    public ResponseEntity<?> searchLocations(
            @RequestParam String query) {
        return ResponseEntity.ok(geoService.searchLocations(query));
    }

    @GetMapping("/nearby")
    public ResponseEntity<?> findNearbyLocations(
            @RequestParam double latitude,
            @RequestParam double longitude,
            @RequestParam(defaultValue = "5000") double radius) {
        return ResponseEntity.ok(
                geoService.findNearbyLocations(latitude, longitude, radius)
        );
    }

    @GetMapping("/reverse")
    public ResponseEntity<?> reverseGeocode(
            @RequestParam double latitude,
            @RequestParam double longitude) {
        return ResponseEntity.ok(
                geoService.reverseGeocode(latitude, longitude)
        );
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok(
                "BuildSphere Location Service is running"
        );
    }
}