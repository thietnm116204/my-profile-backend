package com.thiet.portfolio.dto.response;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectResponseDTO {
    @NotNull
    private String projectName;

    @NotNull
    private String projectDescription;

    @NotNull
    private List<ProjectImgResponseDTO> projectImgs;
}
