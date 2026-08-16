package com.spms.user.controller;

import com.spms.user.dto.UpdateUserRequest;
import com.spms.user.dto.UserLoginRequest;
import com.spms.user.dto.UserRegistrationRequest;
import com.spms.user.dto.UserResponse;
import com.spms.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(@Valid @RequestBody UserRegistrationRequest request) {
        return new ResponseEntity<>(userService.registerUser(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> loginUser(@Valid @RequestBody UserLoginRequest request) {
        return ResponseEntity.ok(userService.loginUser(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest request) {
        return ResponseEntity.ok(userService.updateUser(id, request));
    }

    @GetMapping("/{id}/bookings")
    public ResponseEntity<List<Object>> getUserBookings(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserBookings(id));
    }

    @GetMapping("/{id}/logs")
    public ResponseEntity<List<Object>> getUserLogs(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserLogs(id));
    }
}
