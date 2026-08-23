package com.airlines.service.impl;

import com.airline.payload.request.CityRequest;
import com.airline.payload.response.CityResponse;
import com.airlines.mapper.CityMapper;
import com.airlines.model.City;
import com.airlines.repository.CityRepository;
import com.airlines.service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CityServiceImpl implements CityService {

    private final CityRepository cityRepository;

    @Override
    public CityResponse createCity(CityRequest cityRequest) {
        if(cityRepository.existsByCityCode(cityRequest.getCityCode())) {
            throw new RuntimeException("City with code " + cityRequest.getCityCode() + " already exists.");
        }
        City city = CityMapper.toEntity(cityRequest);
        City result = cityRepository.save(city);
        return CityMapper.toResponse(result);
    }

    @Override
    public CityResponse getCityById(Long id) {
        City city = cityRepository.findById(id).orElseThrow(
                () -> new RuntimeException("City with id " + id + " not found."));
        return CityMapper.toResponse(city);
    }

    @Override
    public CityResponse updateCity(Long id, CityRequest cityRequest) {

        City city = cityRepository.findById(id).orElseThrow(
                () -> new RuntimeException("City with id " + id + " not found."));

        if (cityRepository.existsByCityCode(cityRequest.getCityCode())) {
            throw new RuntimeException("City with code " + cityRequest.getCityCode() + " already exists.");
        }
        City updatedCity = cityRepository.save(CityMapper.updateCity(city, cityRequest));
//        City updatedCity = CityMapper.updateCity(city, cityRequest);
//        City result = cityRepository.save(updatedCity);
        return CityMapper.toResponse(updatedCity);
    }

    @Override
    public void deleteCity(Long id) {

    }

    @Override
    public Page<CityResponse> getAllCities(Pageable pageable) {
        return null;
    }

    @Override
    public Page<CityResponse> searchCities(String keyword, Pageable pageable) {
        return null;
    }

    @Override
    public Page<CityResponse> getCitiesByCountryCode(String countryCode, Pageable pageable) {
        return cityRepository.findByCountryCodeAndIgnoreCase(countryCode, pageable)
                .map(CityMapper::toResponse);
    }

    @Override
    public boolean cityExists(String cityCode) {
        return cityRepository.existsByCityCode(cityCode);
    }
}
