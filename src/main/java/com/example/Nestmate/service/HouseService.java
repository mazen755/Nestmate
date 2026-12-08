package com.example.Nestmate.service;

import com.example.Nestmate.entity.House;

import java.util.List;

public interface HouseService {

    House createHouse(House house);

    House getHouseById(Long houseId);

    List<House> getAllHouses();

    List<House> getHousesByLandlord(Long landlordId);

    List<House> getHousesByLocation(Long locationId);

    House updateHouse(Long houseId, House house);

    void deleteHouse(Long houseId);
}
