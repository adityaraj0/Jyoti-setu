package com.adityaraj.jyoti_setu.entity;


import com.adityaraj.jyoti_setu.entity.enums.Language;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name ="pandit")
public class Pandit {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private String displayName;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(nullable = false)
    private Integer experienceYears;

    private String profileImageUrl;

    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    @CollectionTable(
            name = "pandit_languages",
            joinColumns = @JoinColumn(name = "pandit_id")
    )
    @Column(name = "language")
    private Set<Language> languages;

    @ElementCollection(fetch=FetchType.EAGER)
    @CollectionTable(
            name = "pandit_specializations",
            joinColumns = @JoinColumn(name = "pandit_id")
    )
    @Column(name = "specialization")
    private Set<String> specializations;

    @Column(nullable = false)
    private Boolean active=true;

    @Column(nullable = false)
    private Boolean verified=false;
}
