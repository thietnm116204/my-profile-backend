package com.thiet.portfolio.mapper;

import com.thiet.portfolio.dto.response.ProfileResponseDTO;
import com.thiet.portfolio.entity.Profile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProfileMapper {
    @Mapping(source = "profileTools", target = "toolResponses")
    @Mapping(source = "profileSkills", target = "skillResponses")
    @Mapping(source = "projects", target = "projectResponses")
    ProfileResponseDTO toProfileResponseDTO(Profile profile);
}