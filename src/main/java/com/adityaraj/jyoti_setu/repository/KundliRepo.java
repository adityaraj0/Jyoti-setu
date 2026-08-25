package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.Kundli;
import com.adityaraj.jyoti_setu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KundliRepo extends JpaRepository<Kundli, Long> {
    List<Kundli> findByUser(User user);
}
