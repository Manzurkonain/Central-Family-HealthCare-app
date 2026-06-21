package com.manzur.service.impl;

import com.manzur.entity.User;
import com.manzur.repository.UserRepository;
import com.manzur.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User getProfile(UUID userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
    }

    @Override
    public User updateProfile(UUID userId, User userDetails) {
        User user = getProfile(userId);
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        if (userDetails.getPassword() != null && !userDetails.getPassword().isBlank()) {
            user.setPassword(userDetails.getPassword());
        }
        return userRepository.save(user);
    }

    @Override
    public User uploadProfilePicture(UUID userId, String imageUrl) {
        User user = getProfile(userId);
        user.setProfileImageUrl(imageUrl);
        return userRepository.save(user);
    }

    @Override
    public User deleteProfilePicture(UUID userId) {
        User user = getProfile(userId);
        user.setProfileImageUrl(null);
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(UUID userId) {
        User user = getProfile(userId);
        userRepository.delete(user);
    }
}
