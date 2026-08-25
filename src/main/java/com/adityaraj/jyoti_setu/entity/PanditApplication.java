package com.adityaraj.jyoti_setu.entity;

import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "pandit_application")
public class PanditApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String displayName;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private Integer experienceYears;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String documentUrl;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
