package com.adityaraj.jyoti_setu.entity;

import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "astrologer_application")
public class AstrologerApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    private String displayName;

    @Column(columnDefinition = "Text")
    private String bio;

    private Integer experienceYears;

    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    private String documentUrl;

    @CreationTimestamp
    private LocalDateTime createdAt;

}
