package com.thiet.portfolio.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "tools")
public class Tool {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "tool_id", nullable = false, updatable = false)
    private UUID toolId;

    @Column(name = "tool_name", nullable = false, unique = true, length = 50)
    private String toolName;

    @Column(name = "tool_img", nullable = false)
    private String toolImg;

    @ManyToMany(mappedBy = "profileTools")
    private Set<Profile> profiles = new HashSet<>();

}
