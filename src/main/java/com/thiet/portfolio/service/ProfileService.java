package com.thiet.portfolio.service;

import com.thiet.portfolio.dto.response.ProfileResponseDTO;

import java.util.UUID;

public interface ProfileService {
    ProfileResponseDTO getProfileById(UUID profileId);

    // Dành cho portfolio cá nhân thường chỉ có 1 profile chính
    ProfileResponseDTO getMainProfile();
}
