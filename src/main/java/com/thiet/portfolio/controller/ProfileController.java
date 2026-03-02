package com.thiet.portfolio.controller;

import com.thiet.portfolio.dto.response.ProfileResponseDTO;
import com.thiet.portfolio.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/profiles")
@RequiredArgsConstructor
public class ProfileController {
    private final ProfileService profileService;

    @GetMapping("/{id}")
    public ResponseEntity<ProfileResponseDTO> getProfileById(@PathVariable UUID id) {
        ProfileResponseDTO response = profileService.getProfileById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/main")
    public ResponseEntity<ProfileResponseDTO> getMainProfile() {
        ProfileResponseDTO response = profileService.getMainProfile();
        return ResponseEntity.ok(response);
    }
}
