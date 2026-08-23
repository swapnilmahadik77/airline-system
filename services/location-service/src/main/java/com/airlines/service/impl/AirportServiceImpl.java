package com.airlines.service.impl;

import com.airline.payload.request.AirportRequest;
import com.airline.payload.response.AirportResponse;
import com.airlines.mapper.AirportMapper;
import com.airlines.model.Airport;
import com.airlines.model.City;
import com.airlines.repository.AirportRepository;
import com.airlines.repository.CityRepository;
import com.airlines.service.AirportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AirportServiceImpl implements AirportService {

    private final AirportRepository airportRepository;
    private final CityRepository cityRepository;
    @Override
    public AirportResponse createAirport(AirportRequest airportRequest) {
        if (airportRepository.findByIataCode(airportRequest.getIataCode()).isPresent()) {
            throw new RuntimeException("Airport with IATA code " + airportRequest.getIataCode() + " already exists.");
        }
        City city = cityRepository.findById(airportRequest.getCityId()).orElseThrow(
                () -> new RuntimeException("City with id " + airportRequest.getCityId() + " not found."));

        Airport airport = AirportMapper.toEntity(airportRequest);
        airport.setCity(city);
        Airport result = airportRepository.save(airport);
        return AirportMapper.toResponse(result);
    }

    @Override
    public AirportResponse getAirportById(Long id) {
        Airport airport = airportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Airport with id " + id + " not found."));

        return AirportMapper.toResponse(airport);
    }

    @Override
    public List<AirportResponse> getAllAirports() {
        return airportRepository.findAll()
                .stream()
                .map(AirportMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public AirportResponse updateAirport(Long id, AirportRequest airportRequest) {
        Airport airport = airportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Airport with id " + id + " not found."));

        if (airportRepository.findByIataCode(airportRequest.getIataCode()).isPresent()) {
            throw new RuntimeException("Airport with IATA code " + airportRequest.getIataCode() + " already exists.");
        }

        City city = cityRepository.findById(airportRequest.getCityId()).orElseThrow(
                () -> new RuntimeException("City with id " + airportRequest.getCityId() + " not found."));

        AirportMapper.updateEntity(airportRequest, airport);
        airport.setCity(city);
        Airport result = airportRepository.save(airport);
        return AirportMapper.toResponse(result);
    }

    @Override
    public void deleteAirport(Long id) {

    }

    @Override
    public List<AirportResponse> getAirportsByCityId(String cityId) {
        return null;
    }
}
