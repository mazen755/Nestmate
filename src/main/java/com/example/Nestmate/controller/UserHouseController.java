package com.example.Nestmate.controller;

import com.example.Nestmate.entity.UserHouse;
import com.example.Nestmate.service.UserHouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user-house")
@RequiredArgsConstructor
public class UserHouseController {

    private final UserHouseService userHouseService;

    @PostMapping("/assign")
    public ResponseEntity<UserHouse> assignUserToHouse(
            @RequestParam Long userId,
            @RequestParam Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserHouse>> getHousesByUser(@PathVariable Long userId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @GetMapping("/house/{houseId}")
    public ResponseEntity<List<UserHouse>> getUsersByHouse(@PathVariable Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeUserFromHouse(
            @RequestParam Long userId,
            @RequestParam Long houseId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
