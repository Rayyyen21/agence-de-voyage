
package com.travelmanager.travelmanager.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelmanager.travelmanager.entity.Client;
import com.travelmanager.travelmanager.entity.LoginRequest;
import com.travelmanager.travelmanager.entity.LoginResponse;
import com.travelmanager.travelmanager.service.ClientService;
import com.travelmanager.travelmanager.service.JwtService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final ClientService clientService;
    private final JwtService jwtService;

    public AuthController(
            ClientService clientService,
            JwtService jwtService) {
        this.clientService = clientService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        Client client = clientService.login(
                request.getEmail(),
                request.getMotDePasse()
        );

        String token = jwtService.generateToken(client);

        return new LoginResponse(client, token);
    }
}
