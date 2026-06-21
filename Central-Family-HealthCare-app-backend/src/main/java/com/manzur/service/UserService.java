package com.manzur.service;

import com.manzur.entity.User;
import java.util.UUID;

public interface UserService {
    User getProfile(UUID userId);
    User updateProfile(UUID userId, User userDetails);
    User uploadProfilePicture(UUID userId, String imageUrl);
    User deleteProfilePicture(UUID userId);
    void deleteUser(UUID userId);
}
