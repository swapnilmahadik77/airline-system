package com.airlines.repository;

import com.airline.payload.response.AirportResponse;
import com.airlines.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AirportRepository extends JpaRepository<Airport, Long> {

    Optional<Airport> findByIataCode(String iataCode);
    List<Airport> findByCityId(String cityId);
}
