package com.thiet.portfolio.dto.response;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProfileResponseDTO {
    @NotNull
    private String profileFullName;

    @NotNull
    private String profileJobTitle;

    @NotNull
    private String profileAvatar;

    @NotNull
    private String profileEmail;

    @NotNull
    private String profilePhoneNumber;

    @NotNull
    private String profileAddress;

    @NotNull
    private String profileAboutMe;

    @NotNull
    private Date profileBirth;

    @NotNull
    private Set<ToolResponseDTO> toolResponses;

    @NotNull
    private Set<SkillResponseDTO> skillResponses;

    @NotNull
    private List<ProjectResponseDTO> projectResponses;
}
