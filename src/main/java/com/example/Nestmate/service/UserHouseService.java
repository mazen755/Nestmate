package com.example.Nestmate.service;

import com.example.Nestmate.entity.UserHouse;

import java.util.List;

public interface UserHouseService {

    UserHouse assignUserToHouse(Long userId, Long houseId);

    List<UserHouse> getHousesByUser(Long userId);

    List<UserHouse> getUsersByHouse(Long houseId);

    void removeUserFromHouse(Long userId, Long houseId);
}
