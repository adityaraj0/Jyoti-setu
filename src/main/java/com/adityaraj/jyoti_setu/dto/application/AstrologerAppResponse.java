package com.adityaraj.jyoti_setu.dto.application;

import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import lombok.Data;

import java.time.LocalDateTime;
@Data
public class AstrologerAppResponse {

    private Long id;
    private Long userId;
    private String displayName;
    private String bio;
    private Integer experienceYears;
    private ApplicationStatus status;
    private String documentUrl;
    private LocalDateTime createdAt;
}
