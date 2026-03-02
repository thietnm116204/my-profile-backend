package com.thiet.portfolio.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "project_imgs")
public class ProjectImg {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "project_img_id",updatable = false, nullable = false)
    private String projectImgId;

    @Column(name = "project_img_url", updatable = false, nullable = false)
    private String projectImgUrl;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id")
    private Project project;
}
