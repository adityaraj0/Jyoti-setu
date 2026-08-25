package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.ApplicationReview;
import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import com.adityaraj.jyoti_setu.entity.enums.ApplicationType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationReviewRepo extends JpaRepository<ApplicationReview, Long> {

    List<ApplicationReview> findByApplicationId(Long applicationId);

    List<ApplicationReview> findByApplicationIdAndApplicationType(
            Long applicationId,
            ApplicationType applicationType
    );

    List<ApplicationReview> findByStatus(ApplicationStatus status);
}
