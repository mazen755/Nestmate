package com.example.Nestmate.service;

import com.example.Nestmate.entity.Landlord;

import java.util.List;

public interface LandlordService {

    Landlord createLandlord(Landlord landlord);

    Landlord getLandlordById(Long landlordId);

    Landlord getLandlordByEmail(String email);

    List<Landlord> getAllLandlords();

    Landlord updateLandlord(Long landlordId, Landlord landlord);

    void deleteLandlord(Long landlordId);
}
