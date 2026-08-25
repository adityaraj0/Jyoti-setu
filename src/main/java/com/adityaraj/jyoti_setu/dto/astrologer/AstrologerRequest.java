package com.adityaraj.jyoti_setu.dto.astrologer;

import com.adityaraj.jyoti_setu.entity.enums.Language;
import lombok.Data;

import java.util.Set;

@Data
public class AstrologerRequest {

    private String displayName;
    private String bio;
    private Integer experienceYears;
    private String profileImageUrl;
    private Set<Language> languages;
    private Set<String> specializations;
}
