package com.adityaraj.jyoti_setu.repository;


import com.adityaraj.jyoti_setu.entity.PanditApplication;
import com.adityaraj.jyoti_setu.entity.User;
import com.adityaraj.jyoti_setu.entity.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PanditAppRepo extends JpaRepository <PanditApplication, Long> {
    Optional<PanditApplication> findByUser(User user);
    List<PanditApplication> findByStatus(ApplicationStatus status);
}
