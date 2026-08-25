package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.Pandit;
import com.adityaraj.jyoti_setu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PanditRepo extends JpaRepository<Pandit, Long> {
    List<Pandit> findByUser(User user);
    List<Pandit> findByActiveTrue();
}
