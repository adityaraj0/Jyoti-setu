package com.adityaraj.jyoti_setu.repository;

import com.adityaraj.jyoti_setu.entity.PoojaBooking;
import com.adityaraj.jyoti_setu.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PoojaBookingRepo extends JpaRepository<PoojaBooking, Long> {
    List<PoojaBooking> findByUser(User user);
}
