package com.spms.user.service;

import com.spms.user.dto.UpdateUserRequest;
import com.spms.user.dto.UserLoginRequest;
import com.spms.user.dto.UserRegistrationRequest;
import com.spms.user.dto.UserResponse;
import com.spms.user.entity.User;
import com.spms.user.exception.BadRequestException;
import com.spms.user.exception.ConflictException;
import com.spms.user.exception.ResourceNotFoundException;
import com.spms.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final org.springframework.web.client.RestTemplate restTemplate; // Added for Service-to-Service communication

    @Override
    public UserResponse registerUser(UserRegistrationRequest request) {
        log.info("Registering new user with email: {}", request.getEmail());
        
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email is already in use");
        }

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(request.getPassword()) // In a real app, this should be encoded/hashed
                .phone(request.getPhone())
                .role(request.getRole())
                .build();

        User savedUser = userRepository.save(user);
        log.info("User registered successfully with ID: {}", savedUser.getId());
        
        return mapToResponse(savedUser);
    }

    @Override
    public UserResponse loginUser(UserLoginRequest request) {
        log.info("User login attempt for email: {}", request.getEmail());
        
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new BadRequestException("Invalid email or password");
        }

        log.info("User logged in successfully: {}", user.getId());
        return mapToResponse(user);
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return mapToResponse(user);
    }

    @Override
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        user.setName(request.getName());
        user.setPhone(request.getPhone());
        
        User updatedUser = userRepository.save(user);
        log.info("User updated successfully: {}", id);
        return mapToResponse(updatedUser);
    }

    @Override
    public List<Object> getUserBookings(Long id) {
        // Validate user exists
        userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        
        // Demonstrating Service-to-Service communication via Eureka
        try {
            // This calls the Parking Service dynamically using its Eureka name "parking-service"
            // Object[] bookings = restTemplate.getForObject("http://parking-service/api/parking/user/" + id, Object[].class);
            // return List.of(bookings);
        } catch (Exception e) {
            log.error("Failed to fetch bookings from parking-service", e);
        }

        return new ArrayList<>();
    }

    @Override
    public List<Object> getUserLogs(Long id) {
        // Validate user exists
        userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
                
        // In-memory dummy logs
        List<Object> logs = new ArrayList<>();
        logs.add("User profile created");
        return logs;
    }

    private UserResponse mapToResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }
}
