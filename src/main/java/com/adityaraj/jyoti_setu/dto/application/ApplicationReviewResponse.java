package com.adityaraj.jyoti_setu.dto.application;

import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import com.adityaraj.jyoti_setu.entity.enums.ApplicationType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ApplicationReviewResponse {
    private Long id;
    private Long applicationId;
    private ApplicationType applicationType;
    private Long reviewedBy;
    private String reviewedByName;
    private ApplicationStatus status;
    private String comment;
    private String remarks;
    private LocalDateTime reviewedAt;
}
