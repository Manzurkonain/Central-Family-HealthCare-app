package com.manzur.service.impl;

import com.manzur.entity.User;
import com.manzur.repository.UserRepository;
import com.manzur.service.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthenticationServiceImpl implements AuthenticationService {

    private final UserRepository userRepository;

    @Override
    public User registerUser(User user) {
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new IllegalArgumentException("User with this email already exists");
        }
        // In a real application, password encoding would happen here.
        user.setEnabled(true);
        return userRepository.save(user);
    }

    @Override
    public String loginUser(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid email or password"));
        
        // In a real application, password matching and JWT generation would happen here.
        if (!password.equals(user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password");
        }
        return "mock-jwt-token-for-" + user.getId();
    }

    @Override
    public void logoutUser() {
        // No-op for stateless JWT auth, or token revocation logic
    }

    @Override
    public String refreshToken(String token) {
        return "refreshed-mock-jwt-token";
    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {
        User currentUser = getCurrentUser();
        if (!currentUser.getPassword().equals(oldPassword)) {
            throw new IllegalArgumentException("Incorrect old password");
        }
        currentUser.setPassword(newPassword);
        userRepository.save(currentUser);
    }

    @Override
    public void forgotPassword(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        // logic to send password reset email
    }

    @Override
    public void resetPassword(String token, String newPassword) {
        // In a real application, validate token and find the user
        User user = userRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        user.setPassword(newPassword);
        userRepository.save(user);
    }

    @Override
    public User getCurrentUser() {
        // Mocking the current authenticated user by fetching the first user in the database or returning a dummy
        return userRepository.findAll().stream().findFirst()
                .orElseGet(() -> {
                    User dummy = User.builder()
                            .id(UUID.randomUUID())
                            .name("Demo User")
                            .email("demo@example.com")
                            .password("password")
                            .enabled(true)
                            .build();
                    return userRepository.save(dummy);
                });
    }
}
