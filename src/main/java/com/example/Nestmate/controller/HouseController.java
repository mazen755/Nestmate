package com.example.Nestmate.controller;

import com.example.Nestmate.entity.House;
import com.example.Nestmate.service.HouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/houses")
@RequiredArgsConstructor
public class HouseController {

    private final HouseService houseService;

    @PostMapping
    public ResponseEntity<House> createHouse(@RequestBody House house) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/{id}")
    public ResponseEntity<House> getHouseById(@PathVariable Long id) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping
    public ResponseEntity<List<House>> getAllHouses() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/landlord/{landlordId}")
    public ResponseEntity<List<House>> getHousesByLandlord(@PathVariable Long landlordId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @PutMapping("/{id}")
    public ResponseEntity<House> updateHouse(@PathVariable Long id, @RequestBody House house) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHouse(@PathVariable Long id) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
