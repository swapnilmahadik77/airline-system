package com.airlines.service;

import com.airline.payload.request.AirportRequest;
import com.airline.payload.response.AirportResponse;

import java.util.List;

public interface AirportService {

    AirportResponse createAirport(AirportRequest airportRequest);
    AirportResponse getAirportById(Long id);
    List<AirportResponse> getAllAirports();

    AirportResponse updateAirport(Long id, AirportRequest airportRequest);
    void deleteAirport(Long id);
    List<AirportResponse> getAirportsByCityId(String cityId);
}
