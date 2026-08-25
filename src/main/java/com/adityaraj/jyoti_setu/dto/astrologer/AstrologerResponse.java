package com.adityaraj.jyoti_setu.dto.astrologer;


import com.adityaraj.jyoti_setu.entity.enums.Language;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Set;

@Data

public class AstrologerResponse {
    private Long id;
    private Long userId;
    private String displayName;
    private String bio;
    private Integer experienceYears;
    private BigDecimal consultationFee;
    private String profileImageUrl;
    private Set<Language> languages;
    private Set<String> specializations;
    private Boolean active;
    private Boolean verified;
}
