package com.adityaraj.jyoti_setu.dto.application;

import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import lombok.Data;

@Data
public class ApplicationReviewRequest {

    private ApplicationStatus status;

    private String comment;

    private String remarks;
}
