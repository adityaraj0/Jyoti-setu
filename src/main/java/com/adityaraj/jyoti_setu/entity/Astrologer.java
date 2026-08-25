package com.adityaraj.jyoti_setu.entity;

import com.adityaraj.jyoti_setu.entity.enums.Language;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "astrologers")
public class Astrologer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name="user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private String displayName;

    @Column(columnDefinition = "TEXT")
    private String bio;

    private Integer experienceYears;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal consultationFee;

    private String profileImageUrl;

    @ElementCollection(fetch =FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "astrologer_languages",
            joinColumns = @JoinColumn(name = "astrologer_id")
    )
    @Column(name = "languages")
    private Set<Language> languages;

    @ElementCollection(fetch=FetchType.EAGER)
    @CollectionTable(
            name = "pandit_specializations",
            joinColumns = @JoinColumn(name = "pandit_id")
    )
    @Column(name = "specialization")
    private Set<String> specializations;

    @Column(nullable = false)
    private Boolean active;

    @Column(nullable = false)
    private Boolean verified;
}
