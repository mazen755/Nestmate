package com.example.Nestmate.service;

import com.example.Nestmate.entity.Location;

import java.util.List;

public interface LocationService {

    Location createLocation(Location location);

    Location getLocationById(Long locationId);

    List<Location> getAllLocations();

    List<Location> getLocationsByCity(String city);

    Location updateLocation(Long locationId, Location location);

    void deleteLocation(Long locationId);
}
