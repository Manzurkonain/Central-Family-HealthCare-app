package com.manzur.service;

import com.manzur.entity.User;

public interface AuthenticationService {
    User registerUser(User user);
    String loginUser(String email, String password);
    void logoutUser();
    String refreshToken(String token);
    void changePassword(String oldPassword, String newPassword);
    void forgotPassword(String email);
    void resetPassword(String token, String newPassword);
    User getCurrentUser();
}
