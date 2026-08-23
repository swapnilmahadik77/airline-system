package com.airlines.controller;

import com.airline.payload.request.AirportRequest;
import com.airline.payload.response.AirportResponse;
import com.airline.payload.response.ApiResponse;
import com.airlines.service.AirportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    @PostMapping
    public ResponseEntity<AirportResponse> createAirport(
            @Valid @RequestBody AirportRequest airportRequest
    ) {
        AirportResponse airportResponse = airportService.createAirport(airportRequest);
        return ResponseEntity.ok(airportResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AirportResponse> getAirportById(@PathVariable Long id) throws Exception {
        AirportResponse airportResponse = airportService.getAirportById(id);
        return ResponseEntity.ok(airportResponse);
    }

    @GetMapping
    public ResponseEntity<List<AirportResponse>> getAllAirports() {
        List<AirportResponse> airportResponses = airportService.getAllAirports();
        return ResponseEntity.ok(airportResponses);
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<AirportResponse>> getAirportsByCityId(@PathVariable String cityId) {
        List<AirportResponse> airportResponses = airportService.getAirportsByCityId(cityId);
        return ResponseEntity.ok(airportResponses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AirportResponse> updateAirport(
            @PathVariable Long id,
            @Valid @RequestBody AirportRequest airportRequest
    ) {
        AirportResponse airportResponse = airportService.updateAirport(id, airportRequest);
        return ResponseEntity.ok(airportResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteAirport(@PathVariable Long id) {
        airportService.deleteAirport(id);
        return ResponseEntity.ok(new ApiResponse("Airport deleted successfully"));
    }
}
