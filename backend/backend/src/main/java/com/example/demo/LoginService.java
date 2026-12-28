package com.example.demo;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    private final UserRepository userRepository;
    private final InstitutionRepository institutionRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginService(
            UserRepository userRepository,
            InstitutionRepository institutionRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.institutionRepository = institutionRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        Institution institution = institutionRepository
                .findByCode(request.institutionCode())
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid login credentials"));

        User user = userRepository
                .findByInstitutionIdAndEmail(
                        institution.getId(),
                        request.email().trim().toLowerCase()
                )
                .orElseThrow(() ->
                        new BadCredentialsException("Invalid login credentials"));

        if (!user.isActive()) {
            throw new BadCredentialsException("Invalid login credentials");
        }

        if (!passwordEncoder.matches(
                request.password(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid login credentials");
        }

        String token = jwtService.generateToken(
                user.getId(),
                institution.getId(),
                user.getEmail(),
                user.getRole()
        );

        return new LoginResponse(
                "Login successful",
                user.getId(),
                institution.getId(),
                institution.getName(),
                user.getEmail(),
                user.getRole(),
                token,
                "Bearer"
        );
    }
}