package com.example.Nestmate.service.impl;

import com.example.Nestmate.entity.House;
import com.example.Nestmate.repository.HouseRepository;
import com.example.Nestmate.service.HouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HouseServiceImpl implements HouseService {

    private final HouseRepository houseRepository;

    @Override
    public House createHouse(House house) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public House getHouseById(Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<House> getAllHouses() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<House> getHousesByLandlord(Long landlordId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<House> getHousesByLocation(Long locationId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public House updateHouse(Long houseId, House house) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void deleteHouse(Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
