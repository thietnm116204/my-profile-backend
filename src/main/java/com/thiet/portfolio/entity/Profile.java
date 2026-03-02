package com.thiet.portfolio.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.sql.Date;
import java.util.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "profiles")
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "profile_id", updatable = false, nullable = false)
    private UUID profileId;

    @Column(name = "profile_full_name", nullable = false, length = 100)
    private String profileFullName;

    @Column(name = "profile_job_title", nullable = false, length = 100)
    private String profileJobTitle;

    @Column(name = "profile_avatar")
    private String profileAvatar;

    @Column(name = "profile_email", nullable = false, unique = true, length = 100)
    private String profileEmail;

    @Column(name = "profile_phone_number", nullable = false, unique = true, length = 20)
    private String profilePhoneNumber;

    @Column(name = "profile_address", nullable = false)
    private String profileAddress;

    @Column(name = "profile_about_me", nullable = false)
    private String profileAboutMe;

    @Column(name = "profile_birth", nullable = false)
    private Date profileBirth;

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "profile_tool",
            joinColumns = @JoinColumn(name = "profile_id"),
            inverseJoinColumns = @JoinColumn(name = "tool_id")
    )
    private Set<Tool> profileTools = new HashSet<>();

    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "profile_skill",
            joinColumns = @JoinColumn(name = "profile_id"),
            inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skill> profileSkills = new HashSet<>();

    @OneToMany(mappedBy = "profiles",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Project> projects = new ArrayList<>();


    @Column(name = "profile_created_at", updatable = false)
    private LocalDateTime profileCreatedAt;

    @Column(name = "profile_updated_at")
    private LocalDateTime profileUpdatedAt;

    @PrePersist
    protected void onCreate() {
        profileCreatedAt = LocalDateTime.now();
        profileUpdatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        profileUpdatedAt = LocalDateTime.now();
    }
}