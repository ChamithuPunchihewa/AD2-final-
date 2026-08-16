package com.spms.user.service;

import com.spms.user.dto.UpdateUserRequest;
import com.spms.user.dto.UserLoginRequest;
import com.spms.user.dto.UserRegistrationRequest;
import com.spms.user.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse registerUser(UserRegistrationRequest request);
    UserResponse loginUser(UserLoginRequest request);
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UpdateUserRequest request);
    List<Object> getUserBookings(Long id);
    List<Object> getUserLogs(Long id);
}
