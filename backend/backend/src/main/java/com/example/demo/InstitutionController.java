package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/institutions")
public class InstitutionController {

    private final InstitutionRepository institutionRepository;

    public InstitutionController(InstitutionRepository institutionRepository) {
        this.institutionRepository = institutionRepository;
    }

    @GetMapping("/{institutionId}")
    public Institution getInstitution(
            @PathVariable Long institutionId,
            Authentication authentication) {

        // Check authentication
        if (authentication == null
                || !(authentication.getPrincipal()
                instanceof JwtAuthenticationFilter.AuthenticatedUser user)) {

            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED
            );
        }

        // Institution isolation check
        if (!user.institutionId().equals(institutionId)) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND
            );
        }

        // Fetch only the logged-in user's institution
        return institutionRepository.findById(institutionId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND
                        )
                );
    }
}