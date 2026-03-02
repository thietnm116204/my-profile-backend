package com.thiet.portfolio.service.impl;

import com.thiet.portfolio.dto.response.ProfileResponseDTO;
import com.thiet.portfolio.entity.Profile;
import com.thiet.portfolio.mapper.ProfileMapper;
import com.thiet.portfolio.repository.ProfileRepository;
import com.thiet.portfolio.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileServiceImpl implements ProfileService {

    private final ProfileRepository profileRepository;
    private final ProfileMapper profileMapper;

    @Override
    @Transactional(readOnly = true)
    public ProfileResponseDTO getProfileById(UUID profileId) {
        Profile profile = profileRepository.findById(profileId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy Profile với ID: " + profileId));

        return profileMapper.toProfileResponseDTO(profile);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfileResponseDTO getMainProfile() {
        Profile profile = profileRepository.findAll().stream().findFirst()
                .orElseThrow(() -> new RuntimeException("Chưa có dữ liệu Profile nào trong hệ thống"));

        return profileMapper.toProfileResponseDTO(profile);
    }
}