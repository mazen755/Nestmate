package com.example.Nestmate.service.impl;

import com.example.Nestmate.entity.Location;
import com.example.Nestmate.repository.LocationRepository;
import com.example.Nestmate.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {

    private final LocationRepository locationRepository;

    @Override
    public Location createLocation(Location location) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Location getLocationById(Long locationId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<Location> getAllLocations() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<Location> getLocationsByCity(String city) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Location updateLocation(Long locationId, Location location) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void deleteLocation(Long locationId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
