package com.example.Nestmate.service.impl;

import com.example.Nestmate.entity.UserHouse;
import com.example.Nestmate.repository.UserHouseRepository;
import com.example.Nestmate.service.UserHouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserHouseServiceImpl implements UserHouseService {

    private final UserHouseRepository userHouseRepository;

    @Override
    public UserHouse assignUserToHouse(Long userId, Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<UserHouse> getHousesByUser(Long userId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<UserHouse> getUsersByHouse(Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void removeUserFromHouse(Long userId, Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
