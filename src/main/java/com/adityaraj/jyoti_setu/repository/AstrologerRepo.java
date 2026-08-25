package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.Astrologer;
import com.adityaraj.jyoti_setu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AstrologerRepo extends JpaRepository<Astrologer, Long> {

    List<Astrologer> findByUser(User user);

    List<Astrologer> findByActiveTrue();
}
