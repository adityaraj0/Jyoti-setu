package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.Pooja;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PoojaRepo  extends JpaRepository<Pooja, Long> {
    List<Pooja> findByActiveTrue();
}
