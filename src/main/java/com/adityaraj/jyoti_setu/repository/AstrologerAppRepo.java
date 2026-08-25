package com.adityaraj.jyoti_setu.repository;


import com.adityaraj.jyoti_setu.entity.AstrologerApplication;
import com.adityaraj.jyoti_setu.entity.User;
import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AstrologerAppRepo extends JpaRepository<AstrologerApplication, Long> {
    Optional<AstrologerApplication> findByUser(User user);
    List<AstrologerApplication> findByStatus(ApplicationStatus status);
}
