package com.example.Nestmate.service.impl;

import com.example.Nestmate.entity.User;
import com.example.Nestmate.repository.UserRepository;
import com.example.Nestmate.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public User getUserById(Long userId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public User getUserByEmail(String email) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public List<User> getAllUsers() {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public User updateUser(Long userId, User user) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public void deleteUser(Long userId) {
        // TODO: implement
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
