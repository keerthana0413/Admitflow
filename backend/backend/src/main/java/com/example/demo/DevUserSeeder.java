package com.example.demo;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
@ConditionalOnProperty(
    name = "admitflow.seed.enabled",
    havingValue = "true"
)
public class DevUserSeeder {

    @Bean
    public ApplicationRunner seedTestUsers(
            UserRepository userRepository,
            InstitutionRepository institutionRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            Institution institution = institutionRepository
                    .findByCode("DECCAN001")
                    .orElseThrow();

            createUser(
                    userRepository,
                    passwordEncoder,
                    institution.getId(),
                    System.getenv("ADMITFLOW_TEST_EMAIL"),
                    System.getenv("ADMITFLOW_TEST_PASSWORD"),
                    "ADMIN"
            );

            createUser(
                    userRepository,
                    passwordEncoder,
                    institution.getId(),
                    System.getenv("ADMITFLOW_STAFF_EMAIL"),
                    System.getenv("ADMITFLOW_STAFF_PASSWORD"),
                    "STAFF"
            );
        };
    }

    private void createUser(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            Long institutionId,
            String email,
            String password,
            String role) {

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {

            throw new IllegalStateException(
                    "Test user credentials are required"
            );
        }

        String normalizedEmail = email.trim().toLowerCase();

        if (userRepository.findByInstitutionIdAndEmail(
                institutionId, normalizedEmail).isEmpty()) {

            User user = new User();

            user.setInstitutionId(institutionId);
            user.setEmail(normalizedEmail);
            user.setPasswordHash(passwordEncoder.encode(password));
            user.setRole(role);
            user.setActive(true);
            user.setCreatedAt(LocalDateTime.now());

            userRepository.save(user);
        }
    }
}