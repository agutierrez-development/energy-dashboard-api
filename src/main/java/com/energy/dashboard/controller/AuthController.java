package com.energy.dashboard.controller;

import com.energy.dashboard.data.DataProvider;
import com.energy.dashboard.model.LoginRequest;
import com.energy.dashboard.model.LoginResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final DataProvider dataProvider;

    public AuthController(DataProvider dataProvider) {
        this.dataProvider = dataProvider;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        if (dataProvider.authenticate(request.getUsername(), request.getPassword())) {
            return new LoginResponse(true, "Login successful", dataProvider.getAdminDisplayName());
        }
        return new LoginResponse(false, "Invalid credentials", null);
    }
}
