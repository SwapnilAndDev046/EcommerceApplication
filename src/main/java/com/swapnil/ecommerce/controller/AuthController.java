package com.swapnil.ecommerce.controller;

import com.swapnil.ecommerce.dto.*;
import com.swapnil.ecommerce.Entity.*;
import com.swapnil.ecommerce.security.JwtUtil;
import com.swapnil.ecommerce.security.CustomUserDetailsService;
import com.swapnil.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest signupRequest) {
        if (signupRequest.getEmail() == null || signupRequest.getPassword() == null) {
            return ResponseEntity.badRequest().body(Map.of("msg", "Email and password are required."));
        }

        if (userService.existsByEmail(signupRequest.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("msg", "Email already registered."));
        }

        if (!isValidPassword(signupRequest.getPassword())) {
            return ResponseEntity.badRequest().body(Map.of("msg",
                    "Password must be at least 8 characters long and include at least one uppercase letter, one lowercase letter, one digit, and one special character."));
        }

        User user = new User();
        user.setName(signupRequest.getName());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(signupRequest.getPassword());
        user.setAddress(signupRequest.getAddress());

        User newUser = userService.registerUser(user);

        return ResponseEntity.status(201).body(Map.of("msg", "User created successfully.", "user_id", newUser.getId()));
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signin(@RequestBody SigninRequest signinRequest) throws Exception {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(signinRequest.getEmail(), signinRequest.getPassword()));
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(401).body(Map.of("msg", "Invalid credentials."));
        }

        final UserDetails userDetails = userDetailsService.loadUserByUsername(signinRequest.getEmail());
        final String jwt = jwtUtil.generateToken(userDetails);

        return ResponseEntity.ok(new AuthResponse(jwt));
    }

    private boolean isValidPassword(String password) {
        if (password.length() < 8)
            return false;
        if (!Pattern.compile("[A-Z]").matcher(password).find())
            return false;
        if (!Pattern.compile("[a-z]").matcher(password).find())
            return false;
        if (!Pattern.compile("[0-9]").matcher(password).find())
            return false;
        if (!Pattern.compile("[!@#$%^&*(),.?\":{}|<>]").matcher(password).find())
            return false;
        return true;
    }
}
