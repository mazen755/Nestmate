package com.example.Nestmate.service.impl;

import com.example.Nestmate.entity.Landlord;
import com.example.Nestmate.repository.LandlordRepository;
import com.example.Nestmate.service.LandlordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LandlordServiceImpl implements LandlordService {

    private final LandlordRepository landlordRepository;

    @Override
    public Landlord createLandlord(Landlord landlord) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Landlord getLandlordById(Long landlordId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Landlord getLandlordByEmail(String email) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<Landlord> getAllLandlords() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public Landlord updateLandlord(Long landlordId, Landlord landlord) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void deleteLandlord(Long landlordId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
