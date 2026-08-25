package com.adityaraj.jyoti_setu.dto.pandit;


import com.adityaraj.jyoti_setu.entity.enums.Language;
import lombok.Data;

import java.util.Set;
@Data
public class PanditRequest {
    private String displayName;
    private String bio;
    private Integer experienceYears;
    private String profileImageUrl;
    private Set<Language> languages;
    private Set<String>  specializations;
}
