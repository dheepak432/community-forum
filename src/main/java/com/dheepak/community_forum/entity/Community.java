package com.dheepak.community_forum.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table (name = "communities")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter

public class Community
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    @NotBlank(message = "Community must have its name")
    private String name;

    @Column(nullable = false)
    @NotBlank(message = "Please describe about community")
    private String description;

    @ManyToOne
    @JoinColumn(name = "created_by",nullable = false)
    private User createdBy;

    @Column(updatable = false)
    @CreationTimestamp
    private LocalDateTime createdAt;
}
